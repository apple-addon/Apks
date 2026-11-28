package com.apple.android.music.common.actionsheet;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C3553m0;
import com.apple.android.music.common.views.p0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import p338q8.AbstractC5992l7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/CollectionItemView;", "itemToShare", "shareOptionItem", "", "", "lyricsToShare", "shareLyricsUrl", "", "setShareItemDetails", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;[Ljava/lang/String;Ljava/lang/String;)V", "LAh/b;", "subscribeToSharePlatformIntent", "()LAh/b;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/mediaservices/utils/b;", "Landroid/content/Intent;", "intentObservable", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getIntentObservable", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToShare", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToShare", "(Lcom/apple/android/music/model/CollectionItemView;)V", "getShareOptionItem", "setShareOptionItem", "mLyricsToShare", "[Ljava/lang/String;", "mShareLyricsUrl", "Ljava/lang/String;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareSheetViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ShareSheetViewModel";
    private final SingleLiveEventObservable<com.apple.android.mediaservices.utils.b<Intent>> intentObservable;
    public CollectionItemView itemToShare;
    private String[] mLyricsToShare;
    private String mShareLyricsUrl;
    public CollectionItemView shareOptionItem;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {
        public b() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            ShareSheetViewModel.this.getIntentObservable().postValue((com.apple.android.mediaservices.utils.b) obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {
        public c() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable error = (Throwable) obj;
            kotlin.jvm.internal.l.g(error, "error");
            String unused = ShareSheetViewModel.TAG;
            ShareSheetViewModel.this.getIntentObservable().postValue(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSheetViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.intentObservable = new SingleLiveEventObservable<>();
    }

    public final SingleLiveEventObservable<com.apple.android.mediaservices.utils.b<Intent>> getIntentObservable() {
        return this.intentObservable;
    }

    public final CollectionItemView getItemToShare() {
        CollectionItemView collectionItemView = this.itemToShare;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        kotlin.jvm.internal.l.m("itemToShare");
        throw null;
    }

    public final CollectionItemView getShareOptionItem() {
        CollectionItemView collectionItemView = this.shareOptionItem;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        kotlin.jvm.internal.l.m("shareOptionItem");
        throw null;
    }

    public final void setItemToShare(CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemView, "<set-?>");
        this.itemToShare = collectionItemView;
    }

    public final void setShareItemDetails(CollectionItemView itemToShare, CollectionItemView shareOptionItem, String[] lyricsToShare, String shareLyricsUrl) {
        kotlin.jvm.internal.l.g(itemToShare, "itemToShare");
        kotlin.jvm.internal.l.g(shareOptionItem, "shareOptionItem");
        setItemToShare(itemToShare);
        setShareOptionItem(shareOptionItem);
        this.mLyricsToShare = lyricsToShare;
        this.mShareLyricsUrl = shareLyricsUrl;
    }

    public final void setShareOptionItem(CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemView, "<set-?>");
        this.shareOptionItem = collectionItemView;
    }

    public final Ah.b subscribeToSharePlatformIntent() {
        Kh.u uVarH;
        boolean z10 = true;
        if (this.mLyricsToShare == null || this.mShareLyricsUrl == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            CollectionItemView itemToShare = getItemToShare();
            CollectionItemView shareOptionItem = getShareOptionItem();
            int i10 = f1.f51264a;
            p0 p0Var = new p0(contextA);
            p0Var.setItem(itemToShare);
            uVarH = f1.h(contextA, p0Var, itemToShare, shareOptionItem, null);
        } else {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            Context contextA2 = AppleMusicApplication.a.a();
            CollectionItemView itemToShare2 = getItemToShare();
            String str = this.mShareLyricsUrl;
            kotlin.jvm.internal.l.d(str);
            String[] strArr = this.mLyricsToShare;
            kotlin.jvm.internal.l.d(strArr);
            CollectionItemView shareOptionItem2 = getShareOptionItem();
            int i11 = f1.f51264a;
            C3553m0 c3553m0 = new C3553m0(contextA2);
            kotlin.jvm.internal.l.g(itemToShare2, "itemToShare");
            int i12 = 0;
            boolean z11 = strArr.length <= 3 && p042bi.n.b0(strArr, "", null, null, null, 62).length() <= 80;
            int dimensionPixelSize = c3553m0.getContext().getResources().getDimensionPixelSize(z11 ? R.dimen.share_lyrics_sticker_lyric_line_ascent_big : R.dimen.share_lyrics_sticker_lyric_line_ascent_small);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i13 = new p425ui.f(0, strArr.length - 1, 1).f76977b;
            if (i13 >= 0) {
                while (true) {
                    spannableStringBuilder.append((CharSequence) strArr[i12]);
                    if (i12 < i13) {
                        spannableStringBuilder.append("\n \n", new AbsoluteSizeSpan(dimensionPixelSize), 33);
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12++;
                    z10 = z10;
                }
            }
            SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilder);
            ViewDataBinding viewDataBinding = c3553m0.f42630a;
            AbstractC5992l7 abstractC5992l7 = viewDataBinding instanceof AbstractC5992l7 ? (AbstractC5992l7) viewDataBinding : null;
            if (abstractC5992l7 != null) {
                abstractC5992l7.o0(spannableStringValueOf);
                abstractC5992l7.p0(z11);
            }
            c3553m0.setItem(itemToShare2);
            c3553m0.a();
            uVarH = f1.h(contextA2, c3553m0, itemToShare2, shareOptionItem2, str);
        }
        return uVarH.j(new b(), new c());
    }
}
