package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C16305i extends IOException {
    static final long serialVersionUID = 123;

    /* JADX INFO: renamed from: a */
    public C16303g f53890a;

    public C16305i(String str, Throwable th2) {
        super(str);
        if (th2 != null) {
            initCause(th2);
        }
        this.f53890a = null;
    }

    /* JADX INFO: renamed from: a */
    public final String m20144a() {
        return super.getMessage();
    }

    /* JADX INFO: renamed from: b */
    public Object mo20135b() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        C16303g c16303g = this.f53890a;
        if (c16303g == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(message);
        if (c16303g != null) {
            sb2.append("\n at ");
            sb2.append(c16303g.toString());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
