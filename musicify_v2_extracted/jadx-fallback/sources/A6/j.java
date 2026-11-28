package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Dh.g, C3.C1004w.a, p468x2.InterfaceC6773q, Dh.e, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f343a;

    public /* synthetic */ j(java.lang.Object r1) {
            r0 = this;
            r0.f343a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r0 = r0.f343a
            com.apple.android.music.library.fragments.X r0 = (com.apple.android.music.library.fragments.X) r0
            com.apple.android.music.library.fragments.Y r0 = r0.f43964a
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f43967L
            if (r0 == 0) goto L10
            r1 = 0
            r0.setRefreshing(r1)
        L10:
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            java.lang.Object r2 = r2.f343a
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            r2.getClass()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r0 != r1) goto L23
            zh.m r0 = r2.k0()
            Mh.k r3 = p522zh.m.g(r3)
            A6.k r1 = new A6.k
            r1.<init>(r2)
            zh.m r2 = p522zh.m.m(r0, r3, r1)
            return r2
        L23:
            Mh.k r2 = p522zh.m.g(r3)
            return r2
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r6, p468x2.V r7) {
            r5 = this;
            int r0 = com.apple.android.music.common.MainActivity.f40503n1
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r6, r0)
            x2.V$k r0 = r7.f82818a
            r1 = 1
            n2.b r1 = r0.g(r1)
            java.lang.String r2 = "getInsets(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 2
            n2.b r2 = r0.h(r2)
            java.lang.String r3 = "getInsetsIgnoringVisibility(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            android.content.Context r3 = r6.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166213(0x7f070405, float:1.7946665E38)
            int r3 = r3.getDimensionPixelSize(r4)
            int r2 = r2.f65673d
            int r2 = java.lang.Math.max(r2, r3)
            java.lang.Object r5 = r5.f343a
            com.apple.android.music.common.MainActivity r5 = (com.apple.android.music.common.MainActivity) r5
            com.apple.android.music.common.MainActivityViewModel r3 = r5.i1()
            androidx.lifecycle.MutableLiveData r3 = r3.getLiveNavBarHeight()
            java.lang.Object r3 = r3.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 != 0) goto L47
            goto L4d
        L47:
            int r3 = r3.intValue()
            if (r2 == r3) goto L5c
        L4d:
            com.apple.android.music.common.MainActivityViewModel r3 = r5.i1()
            androidx.lifecycle.MutableLiveData r3 = r3.getLiveNavBarHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.utils.ExtensionsKt.x(r3, r2)
        L5c:
            x2.e r0 = r0.f()
            int r1 = r1.f65671b
            if (r0 == 0) goto L6e
            android.view.DisplayCutout r0 = r0.f82863a
            int r0 = r0.getSafeInsetTop()
            int r1 = java.lang.Math.max(r1, r0)
        L6e:
            com.apple.android.music.common.MainActivityViewModel r0 = r5.i1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveStatusBarHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L7f
            goto L85
        L7f:
            int r0 = r0.intValue()
            if (r1 == r0) goto L94
        L85:
            com.apple.android.music.common.MainActivityViewModel r5 = r5.i1()
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveStatusBarHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r5, r0)
        L94:
            p468x2.E.g(r6, r7)
            return r7
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.l r1 = (com.apple.android.music.C3615l) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f343a
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
            com.apple.android.music.profiles.ArtistEpoxyController.K(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f343a
            J4.o1$c r0 = (J4.C1441o1.c) r0
            z3.F$a r0 = r0.f8865c
            r1.onAvailableCommandsChanged(r0)
            return
    }
}
