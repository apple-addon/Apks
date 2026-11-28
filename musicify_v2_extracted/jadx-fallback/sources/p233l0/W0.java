package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63123b;

    public /* synthetic */ W0(int r1, java.util.ArrayList r2) {
            r0 = this;
            r1 = 2
            r0.f63122a = r1
            r0.<init>()
            r0.f63123b = r2
            return
    }

    public /* synthetic */ W0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f63122a = r2
            r0.f63123b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f63122a
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r9 = 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r7 = r7.f63123b
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            p439vc.k.a(r7, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1b:
            i1.x r8 = (p173i1.x) r8
            U0.c r9 = (U0.c) r9
            r8.a()
            long r8 = r9.f21743a
            java.lang.Object r7 = r7.f63123b
            kotlin.jvm.internal.E r7 = (kotlin.jvm.internal.E) r7
            r7.f62968a = r8
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2d:
            p1.j0 r8 = (p312p1.C5665j0) r8
            p1.k0 r9 = (p312p1.C5667k0) r9
            java.lang.Object r7 = r7.f63123b
            l0.b1 r7 = (p233l0.b1) r7
            r7.v2()
            m0.q r9 = r7.f63155U
            r9.d()
            android.content.ClipData r9 = r8.f67942a
            int r9 = r9.getItemCount()
            r0 = 0
            r1 = r0
            r2 = r1
        L46:
            r3 = 1
            android.content.ClipData r4 = r8.f67942a
            if (r1 >= r9) goto L5e
            if (r2 != 0) goto L5a
            android.content.ClipData$Item r2 = r4.getItemAt(r1)
            java.lang.CharSequence r2 = r2.getText()
            if (r2 == 0) goto L58
            goto L5a
        L58:
            r2 = r0
            goto L5b
        L5a:
            r2 = r3
        L5b:
            int r1 = r1 + 1
            goto L46
        L5e:
            r8 = 0
            if (r2 == 0) goto L90
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            int r1 = r4.getItemCount()
            r2 = r0
            r5 = r2
        L6c:
            if (r2 >= r1) goto L86
            android.content.ClipData$Item r6 = r4.getItemAt(r2)
            java.lang.CharSequence r6 = r6.getText()
            if (r6 == 0) goto L83
            if (r5 == 0) goto L7f
            java.lang.String r5 = "\n"
            r9.append(r5)
        L7f:
            r9.append(r6)
            r5 = r3
        L83:
            int r2 = r2 + 1
            goto L6c
        L86:
            java.lang.String r9 = r9.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            goto L91
        L90:
            r9 = r8
        L91:
            M.a r1 = M.c.a(r7)
            if (r1 != 0) goto La3
            if (r9 == 0) goto La0
            l0.m1 r7 = r7.f63153Q
            r1 = 14
            p233l0.m1.h(r7, r9, r8, r0, r1)
        La0:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        La3:
            r1.a()
            throw r8
    }
}
