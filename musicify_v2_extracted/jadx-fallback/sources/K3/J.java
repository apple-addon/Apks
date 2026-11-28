package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f10184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Boolean f10185b;

    public J(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L7
            r1 = 0
            goto Lb
        L7:
            android.content.Context r1 = r1.getApplicationContext()
        Lb:
            r0.f10184a = r1
            return
    }

    public final K3.C1604g a(p509z3.r r7, p509z3.C7043f r8) {
            r6 = this;
            r7.getClass()
            r8.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = -1
            int r2 = r7.f86886H
            if (r2 != r1) goto L10
            K3.g r6 = K3.C1604g.f10342d
            return r6
        L10:
            java.lang.Boolean r1 = r6.f10185b
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1b
            boolean r6 = r1.booleanValue()
            goto L47
        L1b:
            android.content.Context r1 = r6.f10184a
            if (r1 == 0) goto L3d
            android.media.AudioManager r1 = A3.j.a(r1)
            java.lang.String r5 = "offloadVariableRateSupported"
            java.lang.String r1 = r1.getParameters(r5)
            if (r1 == 0) goto L35
            java.lang.String r5 = "offloadVariableRateSupported=1"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L35
            r1 = r3
            goto L36
        L35:
            r1 = r4
        L36:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r6.f10185b = r1
            goto L41
        L3d:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.f10185b = r1
        L41:
            java.lang.Boolean r6 = r6.f10185b
            boolean r6 = r6.booleanValue()
        L47:
            java.lang.String r1 = r7.f86915o
            r1.getClass()
            java.lang.String r5 = r7.f86912k
            int r1 = p509z3.A.c(r1, r5)
            if (r1 == 0) goto Leb
            int r5 = C3.d0.q(r1)
            if (r0 >= r5) goto L5c
            goto Leb
        L5c:
            int r7 = r7.f86885G
            int r7 = C3.d0.r(r7)
            if (r7 != 0) goto L67
            K3.g r6 = K3.C1604g.f10342d
            return r6
        L67:
            android.media.AudioFormat$Builder r5 = new android.media.AudioFormat$Builder     // Catch: java.lang.IllegalArgumentException -> Le8
            r5.<init>()     // Catch: java.lang.IllegalArgumentException -> Le8
            android.media.AudioFormat$Builder r2 = r5.setSampleRate(r2)     // Catch: java.lang.IllegalArgumentException -> Le8
            android.media.AudioFormat$Builder r7 = r2.setChannelMask(r7)     // Catch: java.lang.IllegalArgumentException -> Le8
            android.media.AudioFormat$Builder r7 = r7.setEncoding(r1)     // Catch: java.lang.IllegalArgumentException -> Le8
            android.media.AudioFormat r7 = r7.build()     // Catch: java.lang.IllegalArgumentException -> Le8
            r1 = 33
            if (r0 < r1) goto La4
            android.media.AudioAttributes r8 = r8.c()
            int r7 = K3.H.a(r7, r8)
            r8 = r7 & 1
            if (r8 != 0) goto L8f
            K3.g r6 = K3.C1604g.f10342d
            return r6
        L8f:
            r8 = 3
            r7 = r7 & r8
            if (r7 != r8) goto L94
            r4 = r3
        L94:
            K3.g$a r7 = new K3.g$a
            r7.<init>()
            r7.f10346a = r3
            r7.f10347b = r4
            r7.f10348c = r6
            K3.g r6 = r7.a()
            return r6
        La4:
            r1 = 31
            if (r0 < r1) goto Lcd
            android.media.AudioAttributes r8 = r8.c()
            int r7 = K3.I.a(r7, r8)
            if (r7 != 0) goto Lb5
            K3.g r6 = K3.C1604g.f10342d
            return r6
        Lb5:
            K3.g$a r8 = new K3.g$a
            r8.<init>()
            r1 = 32
            if (r0 <= r1) goto Lc2
            r0 = 2
            if (r7 != r0) goto Lc2
            r4 = r3
        Lc2:
            r8.f10346a = r3
            r8.f10347b = r4
            r8.f10348c = r6
            K3.g r6 = r8.a()
            return r6
        Lcd:
            android.media.AudioAttributes r8 = r8.c()
            boolean r7 = android.media.AudioManager.isOffloadedPlaybackSupported(r7, r8)
            if (r7 != 0) goto Lda
            K3.g r6 = K3.C1604g.f10342d
            return r6
        Lda:
            K3.g$a r7 = new K3.g$a
            r7.<init>()
            r7.f10346a = r3
            r7.f10348c = r6
            K3.g r6 = r7.a()
            return r6
        Le8:
            K3.g r6 = K3.C1604g.f10342d
            return r6
        Leb:
            K3.g r6 = K3.C1604g.f10342d
            return r6
    }
}
