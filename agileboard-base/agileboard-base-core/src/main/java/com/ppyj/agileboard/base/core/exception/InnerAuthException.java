package com.ppyj.agileboard.base.core.exception;

/**
 * 内部认证异常
 * 
 * @author ppyj
 */
public class InnerAuthException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    public InnerAuthException(String message)
    {
        super(message);
    }
}
