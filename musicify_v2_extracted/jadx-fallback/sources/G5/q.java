package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements G5.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K5.a f5058b;

    public q() {
            r8 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L9
            K5.b r0 = K5.b.f10688a
            goto Lb
        L9:
            K5.c r0 = K5.c.f10689a
        Lb:
            r8.<init>()
            r8.f5058b = r0
            r8 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r8 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            r8 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r8 = 8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r8 = 16
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            r8 = 32
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r8 = 64
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            r8 = 128(0x80, float:1.8E-43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.Integer[] r8 = new java.lang.Integer[]{r0, r1, r2, r3, r4, r5, r6, r7}
            p042bi.o.p(r8)
            return
    }

    @Override // G5.p
    public final G5.o a(android.content.Context r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L9
            K5.f r0 = K5.f.f10691a
            goto Lb
        L9:
            K5.e r0 = K5.e.f10690a
        Lb:
            K5.a r2 = r2.f5058b
            G5.o r2 = r0.a(r3, r2)
            return r2
    }
}
