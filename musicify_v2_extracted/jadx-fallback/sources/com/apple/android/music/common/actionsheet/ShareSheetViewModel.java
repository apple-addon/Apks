package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/CollectionItemView;", "itemToShare", "shareOptionItem", "", "", "lyricsToShare", "shareLyricsUrl", "", "setShareItemDetails", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;[Ljava/lang/String;Ljava/lang/String;)V", "LAh/b;", "subscribeToSharePlatformIntent", "()LAh/b;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/mediaservices/utils/b;", "Landroid/content/Intent;", "intentObservable", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getIntentObservable", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToShare", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToShare", "(Lcom/apple/android/music/model/CollectionItemView;)V", "getShareOptionItem", "setShareOptionItem", "mLyricsToShare", "[Ljava/lang/String;", "mShareLyricsUrl", "Ljava/lang/String;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareSheetViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.ShareSheetViewModel.a Companion = null;
    private static final java.lang.String TAG = "ShareSheetViewModel";
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.mediaservices.utils.b<android.content.Intent>> intentObservable;
    public com.apple.android.music.model.CollectionItemView itemToShare;
    private java.lang.String[] mLyricsToShare;
    private java.lang.String mShareLyricsUrl;
    public com.apple.android.music.model.CollectionItemView shareOptionItem;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ShareSheetViewModel f40872a;

        public b(com.apple.android.music.common.actionsheet.ShareSheetViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f40872a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                com.apple.android.mediaservices.utils.b r1 = (com.apple.android.mediaservices.utils.b) r1
                com.apple.android.music.common.actionsheet.ShareSheetViewModel r0 = r0.f40872a
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getIntentObservable()
                r0.postValue(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ShareSheetViewModel f40873a;

        public c(com.apple.android.music.common.actionsheet.ShareSheetViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f40873a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.actionsheet.ShareSheetViewModel.access$getTAG$cp()
                com.apple.android.music.common.actionsheet.ShareSheetViewModel r1 = r1.f40873a
                com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getIntentObservable()
                r2 = 0
                r1.postValue(r2)
                return
        }
    }

    static {
            com.apple.android.music.common.actionsheet.ShareSheetViewModel$a r0 = new com.apple.android.music.common.actionsheet.ShareSheetViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.ShareSheetViewModel.Companion = r0
            return
    }

    public ShareSheetViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.intentObservable = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.actionsheet.ShareSheetViewModel.TAG
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.mediaservices.utils.b<android.content.Intent>> getIntentObservable() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.mediaservices.utils.b<android.content.Intent>> r0 = r0.intentObservable
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView getItemToShare() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.itemToShare
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "itemToShare"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.model.CollectionItemView getShareOptionItem() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.shareOptionItem
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "shareOptionItem"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void setItemToShare(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.itemToShare = r2
            return
    }

    public final void setShareItemDetails(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String[] r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "itemToShare"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "shareOptionItem"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.setItemToShare(r2)
            r1.setShareOptionItem(r3)
            r1.mLyricsToShare = r4
            r1.mShareLyricsUrl = r5
            return
    }

    public final void setShareOptionItem(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.shareOptionItem = r2
            return
    }

    public final Ah.b subscribeToSharePlatformIntent() {
            r17 = this;
            r0 = r17
            r1 = 1
            java.lang.String[] r2 = r0.mLyricsToShare
            r3 = 0
            if (r2 == 0) goto Laf
            java.lang.String r2 = r0.mShareLyricsUrl
            if (r2 == 0) goto Laf
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.CollectionItemView r4 = r0.getItemToShare()
            java.lang.String r5 = r0.mShareLyricsUrl
            kotlin.jvm.internal.l.d(r5)
            java.lang.String[] r6 = r0.mLyricsToShare
            kotlin.jvm.internal.l.d(r6)
            com.apple.android.music.model.CollectionItemView r12 = r0.getShareOptionItem()
            int r7 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.common.views.m0 r13 = new com.apple.android.music.common.views.m0
            r13.<init>(r2)
            java.lang.String r7 = "itemToShare"
            kotlin.jvm.internal.l.g(r4, r7)
            r9 = 0
            r10 = 0
            java.lang.String r7 = ""
            r8 = 0
            r11 = 62
            java.lang.String r7 = p042bi.n.b0(r6, r7, r8, r9, r10, r11)
            int r7 = r7.length()
            int r8 = r6.length
            r9 = 3
            r10 = 0
            if (r8 > r9) goto L4a
            r8 = 80
            if (r7 > r8) goto L4a
            r7 = r1
            goto L4b
        L4a:
            r7 = r10
        L4b:
            android.content.Context r8 = r13.getContext()
            android.content.res.Resources r8 = r8.getResources()
            if (r7 == 0) goto L59
            r9 = 2131166613(0x7f070595, float:1.7947476E38)
            goto L5c
        L59:
            r9 = 2131166614(0x7f070596, float:1.7947478E38)
        L5c:
            int r8 = r8.getDimensionPixelSize(r9)
            android.text.SpannableStringBuilder r9 = new android.text.SpannableStringBuilder
            r9.<init>()
            ui.f r11 = new ui.f
            int r14 = r6.length
            int r14 = r14 - r1
            r11.<init>(r10, r14, r1)
            int r11 = r11.f76977b
            if (r11 < 0) goto L8f
        L70:
            r14 = r6[r10]
            r9.append(r14)
            if (r10 >= r11) goto L86
            android.text.style.AbsoluteSizeSpan r14 = new android.text.style.AbsoluteSizeSpan
            r14.<init>(r8)
            r15 = 33
            r16 = r1
            java.lang.String r1 = "\n \n"
            r9.append(r1, r14, r15)
            goto L88
        L86:
            r16 = r1
        L88:
            if (r10 == r11) goto L8f
            int r10 = r10 + 1
            r1 = r16
            goto L70
        L8f:
            android.text.SpannableString r1 = android.text.SpannableString.valueOf(r9)
            androidx.databinding.ViewDataBinding r6 = r13.f42630a
            boolean r8 = r6 instanceof p338q8.AbstractC5992l7
            if (r8 == 0) goto L9c
            r3 = r6
            q8.l7 r3 = (p338q8.AbstractC5992l7) r3
        L9c:
            if (r3 == 0) goto La4
            r3.o0(r1)
            r3.p0(r7)
        La4:
            r13.setItem(r4)
            r13.a()
            Kh.u r1 = com.apple.android.music.utils.f1.h(r2, r13, r4, r12, r5)
            goto Lcb
        Laf:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.CollectionItemView r2 = r0.getItemToShare()
            com.apple.android.music.model.CollectionItemView r4 = r0.getShareOptionItem()
            int r5 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.common.views.p0 r5 = new com.apple.android.music.common.views.p0
            r5.<init>(r1)
            r5.setItem(r2)
            Kh.u r1 = com.apple.android.music.utils.f1.h(r1, r5, r2, r4, r3)
        Lcb:
            com.apple.android.music.common.actionsheet.ShareSheetViewModel$b r2 = new com.apple.android.music.common.actionsheet.ShareSheetViewModel$b
            r2.<init>(r0)
            com.apple.android.music.common.actionsheet.ShareSheetViewModel$c r3 = new com.apple.android.music.common.actionsheet.ShareSheetViewModel$c
            r3.<init>(r0)
            Hh.i r0 = r1.j(r2, r3)
            return r0
    }
}
