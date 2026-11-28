package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i extends IOException {
    static final long serialVersionUID = 123;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f52474a;

    public i(String str, Throwable th2) {
        super(str);
        if (th2 != null) {
            initCause(th2);
        }
        this.f52474a = null;
    }

    public final String a() {
        return super.getMessage();
    }

    public Object b() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        g gVar = this.f52474a;
        if (gVar == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(message);
        if (gVar != null) {
            sb2.append("\n at ");
            sb2.append(gVar.toString());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
