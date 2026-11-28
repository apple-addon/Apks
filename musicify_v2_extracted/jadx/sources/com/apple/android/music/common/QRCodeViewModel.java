package com.apple.android.music.common;

import Nj.C1699g;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.utils.i1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/QRCodeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arg", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "height", "qrMargin", "generateQRCode", "(II)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "url", "getUrl", "setUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/Bitmap;", "bitmapLiveData", "Landroidx/lifecycle/MutableLiveData;", "getBitmapLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setBitmapLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRCodeViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "QRCodeViewModel";
    private MutableLiveData<Bitmap> bitmapLiveData;
    private String subtitle;
    private String title;
    private String url;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.QRCodeViewModel$generateQRCode$1", f = "QRCodeViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f40626c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f40625b = i10;
            this.f40626c = i11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QRCodeViewModel.this.new b(this.f40625b, this.f40626c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            QRCodeViewModel qRCodeViewModel = QRCodeViewModel.this;
            String url = qRCodeViewModel.getUrl();
            kotlin.jvm.internal.l.d(url);
            qRCodeViewModel.getBitmapLiveData().postValue(i1.u(this.f40625b, this.f40626c, url));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRCodeViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.bitmapLiveData = new MutableLiveData<>();
    }

    public final void generateQRCode(int height, int qrMargin) {
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new b(height, qrMargin, null), 2);
    }

    public final MutableLiveData<Bitmap> getBitmapLiveData() {
        return this.bitmapLiveData;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void parseArguments(Bundle arg) {
        this.url = arg != null ? arg.getString("qrcode_url") : null;
        this.title = arg != null ? arg.getString("qrcode_title") : null;
        this.subtitle = arg != null ? arg.getString("qrcode_subtitle") : null;
    }

    public final void setBitmapLiveData(MutableLiveData<Bitmap> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.bitmapLiveData = mutableLiveData;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
