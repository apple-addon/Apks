package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f8234c;

    public /* synthetic */ Q1(java.lang.Object r1, java.io.Serializable r2, int r3) {
            r0 = this;
            r0.f8232a = r3
            r0.f8233b = r1
            r0.f8234c = r2
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r18 = this;
            r0 = r18
            r1 = 1
            r2 = 0
            java.io.Serializable r3 = r0.f8234c
            java.lang.Object r4 = r0.f8233b
            int r0 = r0.f8232a
            switch(r0) {
                case 0: goto L24;
                default: goto Ld;
            }
        Ld:
            int r0 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
            com.apple.android.music.search.fragments.viewpager.b r4 = (com.apple.android.music.search.fragments.viewpager.C4063b) r4
            android.content.Context r5 = r4.getContext()
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r8 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.input
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7
            r9 = 0
            java.lang.String r6 = "Search"
            r10 = 0
            java.lang.String r11 = "keyboard"
            com.apple.android.music.metrics.b.J(r5, r6, r7, r8, r9, r10, r11)
            return
        L24:
            J4.R1$a r4 = (J4.R1.a) r4
            r4.getClass()
            r0 = r2
        L2a:
            r5 = r3
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r6 = r5.size()
            if (r0 >= r6) goto Lae
            java.lang.Object r5 = r5.get(r0)
            J4.R1$b r5 = (J4.R1.b) r5
            android.os.Bundle r6 = r5.f8251d
            K4.i r7 = r5.f8252e
            r8 = 2147483647(0x7fffffff, float:NaN)
            J4.R1 r9 = r4.f8247d
            if (r6 == 0) goto L62
            J4.b2 r10 = r9.f8243x     // Catch: android.os.BadParcelableException -> L5d
            android.content.Context r10 = r10.f8082f     // Catch: android.os.BadParcelableException -> L5d
            java.lang.ClassLoader r10 = r10.getClassLoader()     // Catch: android.os.BadParcelableException -> L5d
            r6.setClassLoader(r10)     // Catch: android.os.BadParcelableException -> L5d
            java.lang.String r10 = "android.media.browse.extra.PAGE"
            r11 = -1
            int r10 = r6.getInt(r10, r11)     // Catch: android.os.BadParcelableException -> L5d
            java.lang.String r12 = "android.media.browse.extra.PAGE_SIZE"
            int r11 = r6.getInt(r12, r11)     // Catch: android.os.BadParcelableException -> L5d
            goto L64
        L5d:
            r0 = 0
            r7.f(r0)
            goto Lae
        L62:
            r10 = r2
            r11 = r8
        L64:
            if (r10 < 0) goto L6c
            if (r11 >= r1) goto L69
            goto L6c
        L69:
            r16 = r11
            goto L6e
        L6c:
            r16 = r8
        L6e:
            J4.b2 r8 = r9.f8243x
            android.content.Context r8 = r8.f8082f
            J4.A1$a r17 = J4.C1463t.h(r8, r6)
            J4.q2$e r6 = r5.f8248a
            J4.b2 r8 = r9.f8243x
            J4.q2$e r14 = r8.z(r6)
            J4.A1$b$b r12 = r8.f8440H
            J4.A1$b r13 = r8.f8439G
            java.lang.String r15 = r5.f8250c
            Zf.q r5 = r12.l(r13, r14, r15, r16, r17)
            r11 = r16
            J4.a2 r10 = new J4.a2
            r10.<init>(r8, r5, r6, r11)
            J4.U1 r6 = new J4.U1
            r6.<init>(r8)
            r5.o(r10, r6)
            I3.v r6 = new I3.v
            r8 = 2
            r6.<init>(r9, r8)
            Zf.v r5 = C3.d0.d0(r5, r6)
            J4.P1 r6 = new J4.P1
            r6.<init>(r5, r2, r7)
            Zf.h r7 = Zf.h.INSTANCE
            r5.o(r6, r7)
            int r0 = r0 + r1
            goto L2a
        Lae:
            return
    }
}
