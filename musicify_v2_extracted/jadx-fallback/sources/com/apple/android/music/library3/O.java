package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44491b;

    public /* synthetic */ O(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f44490a = r2
            r0.f44491b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ O(p268mh.F r2) {
            r1 = this;
            r0 = 2
            r1.f44490a = r0
            r1.<init>()
            r1.f44491b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f44490a
            switch(r0) {
                case 0: goto L87;
                case 1: goto L71;
                default: goto L5;
            }
        L5:
            X0.e r8 = (X0.e) r8
            Y0.e r9 = (Y0.e) r9
            java.lang.String r0 = "$this$createAndDrawScaledContentLayer"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "layer"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.Object r7 = r7.f44491b
            mh.F r7 = (p268mh.F) r7
            mh.k r0 = r7.f65481a
            mh.q$a r1 = r0.f65582i0
            r2 = 0
            r3 = 0
            mh.k r4 = r7.f65481a
            if (r1 == 0) goto L4d
            int r7 = android.os.Build.VERSION.SDK_INT
            float r5 = r0.f65581h0
            r6 = 33
            if (r7 < r6) goto L39
            r7 = 767(0x2ff, float:1.075E-42)
            V0.b0 r7 = p268mh.C5516m.c(r0, r2, r3, r1, r7)
            r9.j(r7)
            r9.h(r5)
            Y0.g.a(r8, r9)
            goto L6e
        L39:
            V0.v r7 = p268mh.C5509f.a(r1)
            r0 = 895(0x37f, float:1.254E-42)
            V0.b0 r7 = p268mh.C5516m.c(r4, r2, r7, r3, r0)
            r9.j(r7)
            r9.h(r5)
            Y0.g.a(r8, r9)
            goto L6e
        L4d:
            V0.b0 r1 = r7.f65482b
            if (r1 == 0) goto L59
            int r1 = r0.f65566Q
            r5 = 382707(0x5d6f3, float:5.36287E-40)
            r1 = r1 & r5
            if (r1 == 0) goto L61
        L59:
            r1 = 1023(0x3ff, float:1.434E-42)
            V0.b0 r0 = p268mh.C5516m.c(r0, r2, r3, r3, r1)
            r7.f65482b = r0
        L61:
            V0.b0 r7 = r7.f65482b
            r9.j(r7)
            float r7 = r4.f65581h0
            r9.h(r7)
            Y0.g.a(r8, r9)
        L6e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L71:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r9 = 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r7 = r7.f44491b
            la.k2 r7 = (p242la.k2) r7
            p242la.f2.e(r7, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L87:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r9 = 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r7 = r7.f44491b
            O0.i r7 = (O0.i) r7
            com.apple.android.music.library3.C3716v0.a(r7, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
