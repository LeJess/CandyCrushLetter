package com.stringprocessor;

import java.util.Stack;

public class ReplaceWithPreviousCharacterStrategy implements StringProcessorStrategy {    
    @Override
    public String process(String input) {
        if(input == null) {
            return null;
        }
        Stack<Character> res = new Stack<>();
        res.push('^');
        Stack<Integer> count = new Stack<>();
        count.push(1);
        for(char c: (input+'$').toCharArray()) {
            while(c != res.lastElement() && count.lastElement() >= 3) {
                    count.pop();
                    char c_ = (char)(res.pop() - 1);
                    if(!Character.isAlphabetic(c_)) {
                        c_ = 'z';
                    }
                    if(c_ == res.lastElement()) {
                        count.push(count.pop() + 1);
                    }else {
                        res.push(c_);
                        count.push(1);
                    }
            }
            if(c == res.lastElement()) {
                count.push(count.pop() + 1);
            }else {
                res.push(c);
                count.push(1);
            }            
        }
        StringBuilder ret = new StringBuilder();
        for(int i=1;i<res.size()-1;i++) {
            int j = count.get(i);
            while(j-- > 0) {
                ret.append(res.get(i));
            }
        }
        return ret.toString();
    }
}