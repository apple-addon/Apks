package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i extends java.io.IOException {
    static final long serialVersionUID = 123;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.fasterxml.jackson.core.g f52474a;

    public i(java.lang.String r1, java.lang.Throwable r2) {
            r0 = this;
            r0.<init>(r1)
            if (r2 == 0) goto L8
            r0.initCause(r2)
        L8:
            r1 = 0
            r0.f52474a = r1
            return
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = super.getMessage()
            return r0
    }

    public java.lang.Object b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
            r3 = this;
            java.lang.String r0 = super.getMessage()
            if (r0 != 0) goto L8
            java.lang.String r0 = "N/A"
        L8:
            com.fasterxml.jackson.core.g r3 = r3.f52474a
            if (r3 != 0) goto Ld
            return r0
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 100
            r1.<init>(r2)
            r1.append(r0)
            if (r3 == 0) goto L25
            java.lang.String r0 = "\n at "
            r1.append(r0)
            java.lang.String r3 = r3.toString()
            r1.append(r3)
        L25:
            java.lang.String r3 = r1.toString()
            return r3
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r2 = r2.getMessage()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
