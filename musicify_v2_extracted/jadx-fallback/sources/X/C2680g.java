package X;

/* JADX INFO: renamed from: X.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2680g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25303c;

    public /* synthetic */ C2680g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25301a = r2
            r0.f25302b = r1
            r0.f25303c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            r0 = 0
            java.lang.Object r1 = r14.f25303c
            java.lang.Object r2 = r14.f25302b
            int r14 = r14.f25301a
            switch(r14) {
                case 0: goto Lb6;
                case 1: goto L86;
                case 2: goto L44;
                case 3: goto L2c;
                default: goto La;
            }
        La:
            w0.n4 r2 = (p446w0.C6461n4) r2
            x0.v<w0.o4> r14 = r2.f79432d
            oi.l<T, java.lang.Boolean> r14 = r14.f82712d
            w0.o4 r3 = p446w0.EnumC6468o4.PartiallyExpanded
            java.lang.Object r14 = r14.invoke(r3)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L29
            w0.K2 r14 = new w0.K2
            r14.<init>(r2, r0)
            r2 = 3
            Nj.G r1 = (Nj.G) r1
            Nj.C1699g.c(r1, r0, r0, r14, r2)
        L29:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            return r14
        L2c:
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r14 = r1.invoke()
            m1.A r14 = (p252m1.A) r14
            i0.h r2 = (p172i0.h) r2
            long r0 = r2.N(r14)
            long r0 = E1.M.s(r0)
            O1.j r14 = new O1.j
            r14.<init>(r0)
            return r14
        L44:
            int r14 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r14 = r1.getValue()
            Q7.e r14 = (Q7.e) r14
            if (r14 == 0) goto L57
            oi.a<kotlin.Unit> r14 = r14.f15704g
            if (r14 == 0) goto L57
            r14.invoke()
        L57:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            java.lang.Object r14 = r1.getValue()
            Q7.e r14 = (Q7.e) r14
            if (r14 == 0) goto L67
            java.lang.String r14 = r14.f15706i
            r6 = r14
            goto L68
        L67:
            r6 = r0
        L68:
            java.lang.Object r14 = r1.getValue()
            Q7.e r14 = (Q7.e) r14
            if (r14 == 0) goto L72
            java.lang.String r0 = r14.f15708k
        L72:
            r11 = r0
            r3 = r2
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            r3.getClass()
            r10 = 0
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r13 = 512(0x200, float:7.17E-43)
            com.apple.android.music.metrics.c.h(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L86:
            java.util.HashMap<java.lang.String, java.lang.String> r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            android.content.res.Resources r14 = r2.getResources()
            r0 = 2131427466(0x7f0b008a, float:1.847655E38)
            int r14 = r14.getInteger(r0)
            Ta.s r0 = Ta.C2393s.f21386a
            long r3 = (long) r14
            r0.getClass()
            Nj.G r1 = (Nj.G) r1
            Ta.C2393s.g(r1, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r14 = r2.A1()
            android.content.Context r0 = r2.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r14.goToEditCoverFragment(r0)
            r2.D1()
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        Lb6:
            z0.M r2 = (p506z0.M) r2
            java.lang.Object r14 = r2.getValue()
            X.C r14 = (X.C) r14
            W.z0 r0 = new W.z0
            X.d r1 = (X.C2677d) r1
            X.M r2 = r1.f25235d
            W.a0 r2 = r2.f25205f
            java.lang.Object r2 = r2.getValue()
            ui.f r2 = (p425ui.f) r2
            r0.<init>(r2, r14)
            X.F r2 = new X.F
            r2.<init>(r1, r14, r0)
            return r2
    }
}
