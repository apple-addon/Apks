package p033b9;

/* JADX INFO: renamed from: b9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3095i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35530c;

    public /* synthetic */ C3095i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35528a = r2
            r0.f35529b = r1
            r0.f35530c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            java.lang.Object r1 = r5.f35529b
            java.lang.Object r2 = r5.f35530c
            int r5 = r5.f35528a
            switch(r5) {
                case 0: goto Lb0;
                case 1: goto L66;
                case 2: goto L5c;
                case 3: goto L44;
                case 4: goto L32;
                case 5: goto L1b;
                default: goto La;
            }
        La:
            y7.H$b r5 = new y7.H$b
            D7.p$c r2 = (D7.p.c) r2
            java.util.List<D7.s> r0 = r2.f2736b
            r5.<init>(r0)
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L1b:
            m0.q r1 = (p251m0.q) r1
            boolean r5 = r1.f64743d
            if (r5 != 0) goto L2f
            l0.b1 r2 = (p233l0.b1) r2
            K.l0 r5 = r2.f63163c0
            boolean r0 = r5.f14366H
            if (r0 == 0) goto L2f
            r0 = 7
            T0.I r5 = r5.f9735X
            r5.v(r0)
        L2f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L32:
            k7.g r1 = (p220k7.g) r1
            r5 = 1
            r1.f61889c = r5
            z0.C0 r5 = r1.f61888b
            r5.setValue(r0)
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L44:
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            java.lang.Object r5 = r2.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            O1.c r1 = (O1.c) r1
            float r5 = r1.q1(r5)
            O1.f r0 = new O1.f
            r0.<init>(r5)
            return r0
        L5c:
            oi.l r1 = (p308oi.l) r1
            com.apple.android.music.common.y r2 = (com.apple.android.music.common.C3569y) r2
            r1.invoke(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L66:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            T r5 = r1.f62969a
            q8.R1 r5 = (p338q8.R1) r5
            r3 = 0
            if (r5 == 0) goto L78
            com.apple.android.music.common.views.CustomTextView r5 = r5.f70978Y
            if (r5 == 0) goto L78
            r5.setVisibility(r3)
        L78:
            T r5 = r1.f62969a
            q8.R1 r5 = (p338q8.R1) r5
            if (r5 == 0) goto L87
            com.apple.android.music.common.views.CustomSearchView r5 = r5.f70981b0
            if (r5 == 0) goto L87
            r4 = 8
            r5.setVisibility(r4)
        L87:
            T r5 = r1.f62969a
            if (r5 == 0) goto Lad
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5 = r2.f38940g
            java.lang.String r1 = "playlistPageController"
            if (r5 == 0) goto La9
            r5.setInSearchMode(r3)
            m7.f r5 = r2.z1()
            r2.w1(r5)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5 = r2.f38940g
            if (r5 == 0) goto La5
            r5.requestModelBuild()
            goto Lad
        La5:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        La9:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        Lad:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lb0:
            int r5 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r5 = r2.getValue()
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment) r1
            r1.z1(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
