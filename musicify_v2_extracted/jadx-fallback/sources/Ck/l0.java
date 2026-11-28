package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2374b;

    public /* synthetic */ l0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2373a = r2
            r0.f2374b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f2374b
            int r9 = r9.f2373a
            switch(r9) {
                case 0: goto Lee;
                case 1: goto Lce;
                case 2: goto L7c;
                case 3: goto L4f;
                case 4: goto L32;
                case 5: goto L28;
                case 6: goto L12;
                default: goto L9;
            }
        L9:
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContext) r2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r10
            kotlin.Unit r9 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.AnonymousClass1.b(r2, r10)
            return r9
        L12:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r9 = "description"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.ui.modal.i1 r9 = new com.apple.android.music.ui.modal.i1
            r9.<init>(r10)
            int r10 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            com.apple.android.music.profiles.CuratorLabelFragment r2 = (com.apple.android.music.profiles.CuratorLabelFragment) r2
            r2.showModalBottomSheet(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L28:
            U0.c r10 = (U0.c) r10
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L32:
            com.apple.android.music.utils.StoreListener$b r10 = (com.apple.android.music.utils.StoreListener.b) r10
            java.lang.String r9 = "signInData"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.commerce.fragments.StorePageFragment r2 = (com.apple.android.music.commerce.fragments.StorePageFragment) r2
            java.util.Objects.toString(r2)
            com.apple.android.music.commerce.WebViewModel r9 = r2.A1()
            r9.setUserName(r1)
            com.apple.android.music.commerce.WebViewModel r9 = r2.A1()
            r9.setPassword(r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L4f:
            A7.b r10 = (A7.b) r10
            java.lang.String r9 = "label"
            kotlin.jvm.internal.l.g(r10, r9)
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r9 = r10.f353a
            java.lang.String r10 = "adamId"
            r5.putString(r10, r9)
            java.lang.String r9 = "intent_key_content_type"
            r10 = 45
            r5.putInt(r9, r10)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            O4.w r3 = E1.M.g(r2)
            r6 = 0
            r7 = 0
            r4 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L7c:
            r9.d r10 = (p359r9.d) r10
            com.apple.android.music.mediaapi.models.Error r9 = r10.f74878a
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r2.d1()
            androidx.lifecycle.H r1 = r1.getEndCollabLiveData()
            java.lang.System.identityHashCode(r1)
            java.util.Objects.toString(r9)
            com.apple.android.music.common.views.Loader r9 = r2.f38792d
            if (r9 == 0) goto L97
            r9.b()
        L97:
            com.apple.android.music.mediaapi.models.Error r9 = r10.f74878a
            if (r9 != 0) goto Lc8
            java.lang.Long r10 = r10.f74879b
            if (r10 == 0) goto Lc8
            long r3 = r10.longValue()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto Laa
            goto Lc8
        Laa:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r9 = r2.d1()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "endCollab"
            r1.putBoolean(r3, r0)
            long r3 = r10.longValue()
            java.lang.String r10 = "collab_new_PID"
            r1.putLong(r10, r3)
            r9.setResultBundle(r1)
            com.apple.android.music.utils.ExtensionsKt.w(r2)
            goto Lcb
        Lc8:
            java.util.Objects.toString(r9)
        Lcb:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lce:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            com.apple.android.music.groupings.EditorialGroupingViewFragment r2 = (com.apple.android.music.groupings.EditorialGroupingViewFragment) r2
            r2.f43264h = r1
            if (r10 != 0) goto Le8
            android.os.Handler r9 = new android.os.Handler
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            r9.<init>(r10)
            T4.C r10 = new T4.C
            r10.<init>(r2, r0)
            r9.post(r10)
            goto Leb
        Le8:
            r10.toString()
        Leb:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lee:
            V0.M r10 = (V0.M) r10
            java.lang.String r9 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r10, r9)
            Ck.r0 r2 = (Ck.r0) r2
            I.c<U0.c, I.p> r9 = r2.f2236t
            java.lang.Object r9 = r9.d()
            U0.c r9 = (U0.c) r9
            long r0 = r9.f21743a
            r9 = 32
            long r0 = r0 >> r9
            int r9 = (int) r0
            float r9 = java.lang.Float.intBitsToFloat(r9)
            r10.L1(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
