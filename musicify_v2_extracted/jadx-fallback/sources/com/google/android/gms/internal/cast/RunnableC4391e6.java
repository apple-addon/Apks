package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4391e6 extends com.google.android.gms.internal.cast.J5 implements java.lang.Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Runnable f53121j;

    public RunnableC4391e6(java.lang.Runnable r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f53121j = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final java.lang.String q() {
            r3 = this;
            java.lang.Runnable r3 = r3.f53121j
            java.lang.String r3 = r3.toString()
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 7
            r1.<init>(r0)
            java.lang.String r0 = "task=["
            java.lang.String r2 = "]"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Runnable r0 = r4.f53121j     // Catch: java.lang.Throwable -> L6
            r0.run()     // Catch: java.lang.Throwable -> L6
            return
        L6:
            r0 = move-exception
            com.google.android.gms.internal.cast.H5 r1 = new com.google.android.gms.internal.cast.H5
            r1.<init>(r0)
            com.google.android.gms.internal.cast.L5 r2 = com.google.android.gms.internal.cast.T5.f52995h
            r3 = 0
            boolean r1 = r2.g(r4, r3, r1)
            if (r1 == 0) goto L18
            com.google.android.gms.internal.cast.K5.s(r4)
        L18:
            throw r0
    }
}
