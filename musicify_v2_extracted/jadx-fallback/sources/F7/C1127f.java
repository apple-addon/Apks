package F7;

/* JADX INFO: renamed from: F7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1127f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3997b;

    public /* synthetic */ C1127f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3996a = r2
            r0.f3997b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 0
            java.lang.Object r1 = r9.f3997b
            int r9 = r9.f3996a
            switch(r9) {
                case 0: goto Le7;
                case 1: goto Le0;
                case 2: goto Ld1;
                case 3: goto Lca;
                case 4: goto Lbe;
                case 5: goto L9f;
                case 6: goto L97;
                case 7: goto L83;
                case 8: goto L79;
                case 9: goto L68;
                case 10: goto L47;
                case 11: goto L40;
                case 12: goto L21;
                case 13: goto L16;
                default: goto L8;
            }
        L8:
            int r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r1 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r1
            com.apple.android.music.replayinapp.ReplayInAppViewModel r9 = r1.t1()
            r9.reload()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L16:
            lb.b r1 = (p243lb.b) r1
            ai.t r9 = r1.f64300g
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r9 = (com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface) r9
            return r9
        L21:
            l0.b1 r1 = (p233l0.b1) r1
            boolean r9 = r1.w2()
            if (r9 != 0) goto L36
            K.l0 r9 = r1.f63163c0
            boolean r0 = r9.f14366H
            if (r0 == 0) goto L3d
            r0 = 7
            T0.I r9 = r9.f9735X
            r9.v(r0)
            goto L3d
        L36:
            p1.a1 r9 = r1.x2()
            r9.a()
        L3d:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L40:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r1
            androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.viewmodel.SocialBadgingViewModel.a(r1)
            return r9
        L47:
            int r9 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            z0.C0 r2 = r1.f50069c
            r2.setValue(r9)
            androidx.fragment.app.t r3 = r1.requireActivity()
            java.lang.String r4 = "subscriptionoffers"
            java.lang.String r5 = "offers"
            r6 = 0
            java.lang.String r7 = "socialUpsell"
            r8 = 0
            android.content.Intent r9 = com.apple.android.music.utils.J0.e(r3, r4, r5, r6, r7, r8)
            r1.startActivityOrFragment(r9, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L68:
            int r9 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            ic.a r9 = new ic.a
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r1
            androidx.fragment.app.t r0 = r1.getActivity()
            r1.getParentFragment()
            r9.<init>(r0)
            return r9
        L79:
            int r9 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r1 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r1
            r1.finish()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L83:
            U.L r1 = (U.L) r1
            int r9 = r1.h()
            if (r9 > 0) goto L91
            int r9 = r1.i()
            if (r9 <= 0) goto L92
        L91:
            r0 = 1
        L92:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        L97:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L9f:
            dk.c$a r9 = dk.c.a.f56950a
            dk.e[] r0 = new p088dk.e[r0]
            I.E0 r2 = new I.E0
            bk.f r1 = (p044bk.f) r1
            r3 = 2
            r2.<init>(r1, r3)
            java.lang.String r3 = "kotlinx.serialization.Polymorphic"
            dk.f r9 = p088dk.h.c(r3, r9, r0, r2)
            vi.d<T> r0 = r1.f36347a
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.b r1 = new dk.b
            r1.<init>(r9, r0)
            return r1
        Lbe:
            com.apple.android.music.social.lightidentity.a r1 = (com.apple.android.music.social.lightidentity.a) r1
            bb.i r9 = new bb.i
            android.os.Bundle r0 = r1.getArguments()
            r9.<init>(r0)
            return r9
        Lca:
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            androidx.lifecycle.SavedStateHandlesVM r9 = androidx.lifecycle.U.c(r1)
            return r9
        Ld1:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r9 = r1.getValue()
            oi.a r9 = (p308oi.a) r9
            java.lang.Object r9 = r9.invoke()
            W.L r9 = (W.L) r9
            return r9
        Le0:
            androidx.work.Worker r1 = (androidx.work.Worker) r1
            androidx.work.c$a r9 = androidx.work.Worker.f(r1)
            return r9
        Le7:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r1
            Qj.x0 r9 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.n(r1)
            return r9
    }
}
