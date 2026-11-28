package com.apple.android.music.common.actionsheet;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import bi.C10075n;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C12146m0;
import com.apple.android.music.common.views.C12152p0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p230Kh.C3340u;
import p829q8.AbstractC22516l7;
import p902ui.C23535f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/CollectionItemView;", "itemToShare", "shareOptionItem", "", "", "lyricsToShare", "shareLyricsUrl", "", "setShareItemDetails", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;[Ljava/lang/String;Ljava/lang/String;)V", "LAh/b;", "subscribeToSharePlatformIntent", "()LAh/b;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/mediaservices/utils/b;", "Landroid/content/Intent;", "intentObservable", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getIntentObservable", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToShare", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToShare", "(Lcom/apple/android/music/model/CollectionItemView;)V", "getShareOptionItem", "setShareOptionItem", "mLyricsToShare", "[Ljava/lang/String;", "mShareLyricsUrl", "Ljava/lang/String;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ShareSheetViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ShareSheetViewModel";
    private final SingleLiveEventObservable<C10530b<Intent>> intentObservable;
    public CollectionItemView itemToShare;
    private String[] mLyricsToShare;
    private String mShareLyricsUrl;
    public CollectionItemView shareOptionItem;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ShareSheetViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11643b<T> implements InterfaceC0873e {
        public C11643b() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            ShareSheetViewModel.this.getIntentObservable().postValue((C10530b) obj);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ShareSheetViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11644c<T> implements InterfaceC0873e {
        public C11644c() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable error = (Throwable) obj;
            C19981l.m26525g(error, "error");
            String unused = ShareSheetViewModel.TAG;
            ShareSheetViewModel.this.getIntentObservable().postValue(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSheetViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.intentObservable = new SingleLiveEventObservable<>();
    }

    public final SingleLiveEventObservable<C10530b<Intent>> getIntentObservable() {
        return this.intentObservable;
    }

    public final CollectionItemView getItemToShare() {
        CollectionItemView collectionItemView = this.itemToShare;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        C19981l.m26531m("itemToShare");
        throw null;
    }

    public final CollectionItemView getShareOptionItem() {
        CollectionItemView collectionItemView = this.shareOptionItem;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        C19981l.m26531m("shareOptionItem");
        throw null;
    }

    public final void setItemToShare(CollectionItemView collectionItemView) {
        C19981l.m26525g(collectionItemView, "<set-?>");
        this.itemToShare = collectionItemView;
    }

    public final void setShareItemDetails(CollectionItemView itemToShare, CollectionItemView shareOptionItem, String[] lyricsToShare, String shareLyricsUrl) {
        C19981l.m26525g(itemToShare, "itemToShare");
        C19981l.m26525g(shareOptionItem, "shareOptionItem");
        setItemToShare(itemToShare);
        setShareOptionItem(shareOptionItem);
        this.mLyricsToShare = lyricsToShare;
        this.mShareLyricsUrl = shareLyricsUrl;
    }

    public final void setShareOptionItem(CollectionItemView collectionItemView) {
        C19981l.m26525g(collectionItemView, "<set-?>");
        this.shareOptionItem = collectionItemView;
    }

    public final InterfaceC0136b subscribeToSharePlatformIntent() {
        C3340u c3340uM19404h;
        boolean z10 = true;
        if (this.mLyricsToShare == null || this.mShareLyricsUrl == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            CollectionItemView itemToShare = getItemToShare();
            CollectionItemView shareOptionItem = getShareOptionItem();
            int i10 = C15557f1.f52645a;
            C12152p0 c12152p0 = new C12152p0(contextM15193a);
            c12152p0.setItem(itemToShare);
            c3340uM19404h = C15557f1.m19404h(contextM15193a, c12152p0, itemToShare, shareOptionItem, null);
        } else {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            Context contextM15193a2 = AppleMusicApplication.C10541a.m15193a();
            CollectionItemView itemToShare2 = getItemToShare();
            String str = this.mShareLyricsUrl;
            C19981l.m26522d(str);
            String[] strArr = this.mLyricsToShare;
            C19981l.m26522d(strArr);
            CollectionItemView shareOptionItem2 = getShareOptionItem();
            int i11 = C15557f1.f52645a;
            C12146m0 c12146m0 = new C12146m0(contextM15193a2);
            C19981l.m26525g(itemToShare2, "itemToShare");
            int i12 = 0;
            boolean z11 = strArr.length <= 3 && C10075n.m14368b0(strArr, "", null, null, null, 62).length() <= 80;
            int dimensionPixelSize = c12146m0.getContext().getResources().getDimensionPixelSize(z11 ? R.dimen.share_lyrics_sticker_lyric_line_ascent_big : R.dimen.share_lyrics_sticker_lyric_line_ascent_small);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i13 = new C23535f(0, strArr.length - 1, 1).f78733b;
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
            ViewDataBinding viewDataBinding = c12146m0.f43836a;
            AbstractC22516l7 abstractC22516l7 = viewDataBinding instanceof AbstractC22516l7 ? (AbstractC22516l7) viewDataBinding : null;
            if (abstractC22516l7 != null) {
                abstractC22516l7.mo28969o0(spannableStringValueOf);
                abstractC22516l7.mo28970p0(z11);
            }
            c12146m0.setItem(itemToShare2);
            c12146m0.mo16198a();
            c3340uM19404h = C15557f1.m19404h(contextM15193a2, c12146m0, itemToShare2, shareOptionItem2, str);
        }
        return c3340uM19404h.m32279j(new C11643b(), new C11644c());
    }
}
