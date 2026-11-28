package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G2 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19507c;

    public /* synthetic */ G2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19505a = r2
            r0.f19506b = r1
            r0.f19507c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f19507c
            java.lang.Object r2 = r7.f19506b
            int r7 = r7.f19505a
            switch(r7) {
                case 0: goto L104;
                case 1: goto L36;
                case 2: goto L25;
                default: goto La;
            }
        La:
            g0.b r2 = (p132g0.C4984b) r2
            oi.a<m1.A> r7 = r2.f58394c
            java.lang.Object r7 = r7.invoke()
            m1.A r7 = (p252m1.A) r7
            i0.h r1 = (p172i0.h) r1
            U0.d r0 = r1.I(r7)
            r1 = 0
            long r1 = r7.I(r1)
            U0.d r7 = r0.k(r1)
            return r7
        L25:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r1.setValue(r7)
            com.apple.android.music.social.fragments.SocialEditProfileFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r2
            r2.f50034g = r0
            r2.dismissAllowingStateLoss()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L36:
            int r7 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r7 = r1.getValue()
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            if (r7 != 0) goto L46
            goto L101
        L46:
            android.content.Context r1 = r2.getContext()
            r3 = 0
            if (r1 == 0) goto L58
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            java.lang.String r6 = r7.getId()
            com.apple.android.music.metrics.b.v(r1, r4, r5, r6, r3)
        L58:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r2.y1()
            int r1 = r1.getLaunchMode()
            r4 = 0
            if (r1 != r0) goto L65
            r1 = r0
            goto L66
        L65:
            r1 = r4
        L66:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r7.getLibraryAttributes()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r6 == 0) goto L71
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r5
            goto L72
        L71:
            r5 = r3
        L72:
            if (r5 == 0) goto L77
            r5.setStrictLibraryInstance(r1)
        L77:
            com.apple.android.music.model.CollectionItemView r7 = r7.toCollectionItemView(r3, r4)
            boolean r5 = r7 instanceof com.apple.android.music.model.BaseContentItem
            if (r5 == 0) goto L82
            r3 = r7
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
        L82:
            if (r3 == 0) goto Lc5
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r2.y1()
            Qj.x0 r5 = r5.getActionButtonState()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r5
            com.apple.android.music.collection.mediaapi.viewmodel.a r5 = r5.f39611a
            int[] r6 = com.apple.android.music.collection2.fragment.AlbumPageFragment.k.f39734b
            int r5 = r5.ordinal()
            r5 = r6[r5]
            if (r5 == r0) goto Lbf
            r6 = 2
            if (r5 == r6) goto Lb8
            r6 = 3
            if (r5 == r6) goto Lb8
            r6 = 4
            if (r5 == r6) goto Lb1
            r3 = 5
            if (r5 != r3) goto Lab
            goto Lc5
        Lab:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        Lb1:
            r3.setInLibrary(r4)
            r3.setDownloaded(r4)
            goto Lc5
        Lb8:
            r3.setInLibrary(r0)
            r3.setDownloaded(r4)
            goto Lc5
        Lbf:
            r3.setInLibrary(r0)
            r3.setDownloaded(r0)
        Lc5:
            F9.a$b r3 = new F9.a$b
            r3.<init>()
            r3.f4114e = r1
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r2.y1()
            boolean r5 = r5.isShowOfflineContentOnly()
            r3.f4110a = r5
            F9.a r5 = new F9.a
            r5.<init>(r3)
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a r3 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a
            r3.<init>(r7)
            r3.f40750b = r4
            r3.f40751c = r5
            r3.f40755g = r1
            r3.f40753e = r7
            r3.f40757i = r0
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r7 = com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.d1(r3)
            o7.E r0 = r2.z1()
            r7.f40740c = r0
            androidx.fragment.app.t r0 = r2.requireActivity()
            androidx.fragment.app.H r0 = r0.M()
            java.lang.String r1 = "actionsheet"
            r7.show(r0, r1)
        L101:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L104:
            oi.l r2 = (p308oi.l) r2
            A7.b r1 = (A7.b) r1
            r2.invoke(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
