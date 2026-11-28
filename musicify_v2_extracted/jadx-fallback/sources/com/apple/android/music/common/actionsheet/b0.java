package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40922b;

    public /* synthetic */ b0(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40921a = r2
            r0.f40922b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r10) {
            r9 = this;
            androidx.fragment.app.o r0 = r9.f40922b
            int r9 = r9.f40921a
            switch(r9) {
                case 0: goto Lb7;
                case 1: goto L8e;
                case 2: goto L1c;
                default: goto L7;
            }
        L7:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            int r9 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
            if (r10 == 0) goto L10
            r10.getPersistentId()
        L10:
            if (r10 == 0) goto L1b
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment) r0
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r9 = r0.f48910i0
            if (r9 == 0) goto L1b
            r9.onPersistentIdUpdated(r10)
        L1b:
            return
        L1c:
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            com.apple.android.music.model.notifications.BannerTargetLocation r9 = com.apple.android.music.radio2.w.f48228U
            java.lang.String r9 = "badgingResult"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.common.U0 r9 = r10.f40702a
            if (r9 != 0) goto L2b
            r1 = -1
            goto L33
        L2b:
            int[] r1 = com.apple.android.music.radio2.w.a.f48241a
            int r2 = r9.ordinal()
            r1 = r1[r2]
        L33:
            r2 = 1
            if (r1 != r2) goto L8a
            r4 = r0
            com.apple.android.music.radio2.w r4 = (com.apple.android.music.radio2.w) r4
            com.apple.android.music.radio2.RadioViewModel r9 = r4.y1()
            androidx.lifecycle.H r9 = r9.getRadioGroupingsLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            if (r9 == 0) goto L8d
            T r9 = r9.f40704c
            r5 = r9
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.radio2.RadioViewModel r9 = r4.y1()
            androidx.lifecycle.H r9 = r9.getRadioRecentsLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            r0 = 0
            if (r9 == 0) goto L65
            T r9 = r9.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r9
            r6 = r9
            goto L66
        L65:
            r6 = r0
        L66:
            T r9 = r10.f40704c
            r7 = r9
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.radio2.RadioViewModel r9 = r4.y1()
            androidx.lifecycle.H r9 = r9.getBannerLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            if (r9 == 0) goto L80
            T r9 = r9.f40704c
            r0 = r9
            R7.a r0 = (R7.a) r0
        L80:
            r8 = r0
            Ck.g r3 = new Ck.g
            r3.<init>(r4, r5, r6, r7, r8)
            r4.t1(r3)
            goto L8d
        L8a:
            java.util.Objects.toString(r9)
        L8d:
            return
        L8e:
            java.util.List r10 = (java.util.List) r10
            int r9 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            java.lang.String r9 = "headerSectionsList"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
            r9 = 0
            r0.showLoader(r9)
            com.apple.android.music.library2.H r9 = r0.f44152g
            if (r9 == 0) goto Lb6
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r9.l
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lb6
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r9.l
            r10.toString()
            java.util.Objects.toString(r0)
            r9.l = r10
            r9.g()
        Lb6:
            return
        Lb7:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel$a r10 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.Companion
            r10.getClass()
            int r10 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.access$getCLOSE_DIALOG$cp()
            if (r9 != r10) goto Lcd
            com.apple.android.music.common.actionsheet.d0 r0 = (com.apple.android.music.common.actionsheet.d0) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
        Lcd:
            return
    }
}
