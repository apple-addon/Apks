package com.apple.android.music.common;

import ai.C8541r;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.utils.C15566i1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/common/QRCodeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arg", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "height", "qrMargin", "generateQRCode", "(II)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "url", "getUrl", "setUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/Bitmap;", "bitmapLiveData", "Landroidx/lifecycle/MutableLiveData;", "getBitmapLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setBitmapLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class QRCodeViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "QRCodeViewModel";
    private MutableLiveData<Bitmap> bitmapLiveData;
    private String subtitle;
    private String title;
    private String url;

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.QRCodeViewModel$generateQRCode$1", m24904f = "QRCodeViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11570b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f41812b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f41813c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11570b(int i10, int i11, Continuation<? super C11570b> continuation) {
            super(2, continuation);
            this.f41812b = i10;
            this.f41813c = i11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QRCodeViewModel.this.new C11570b(this.f41812b, this.f41813c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11570b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            QRCodeViewModel qRCodeViewModel = QRCodeViewModel.this;
            String url = qRCodeViewModel.getUrl();
            C19981l.m26522d(url);
            qRCodeViewModel.getBitmapLiveData().postValue(C15566i1.m19453u(this.f41812b, this.f41813c, url));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRCodeViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.bitmapLiveData = new MutableLiveData<>();
    }

    public final void generateQRCode(int height, int qrMargin) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11570b(height, qrMargin, null), 2);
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
        C19981l.m26525g(mutableLiveData, "<set-?>");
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
