package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/QRCodeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arg", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "height", "qrMargin", "generateQRCode", "(II)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "url", "getUrl", "setUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/Bitmap;", "bitmapLiveData", "Landroidx/lifecycle/MutableLiveData;", "getBitmapLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setBitmapLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRCodeViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.QRCodeViewModel.a Companion = null;
    private static final java.lang.String TAG = "QRCodeViewModel";
    private androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> bitmapLiveData;
    private java.lang.String subtitle;
    private java.lang.String title;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.QRCodeViewModel$generateQRCode$1", f = "QRCodeViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.QRCodeViewModel f40624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f40626c;

        public b(com.apple.android.music.common.QRCodeViewModel r1, int r2, int r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.QRCodeViewModel.b> r4) {
                r0 = this;
                r0.f40624a = r1
                r0.f40625b = r2
                r0.f40626c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.QRCodeViewModel$b r3 = new com.apple.android.music.common.QRCodeViewModel$b
                int r0 = r2.f40625b
                int r1 = r2.f40626c
                com.apple.android.music.common.QRCodeViewModel r2 = r2.f40624a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.QRCodeViewModel$b r0 = (com.apple.android.music.common.QRCodeViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.common.QRCodeViewModel r3 = r2.f40624a
                java.lang.String r0 = r3.getUrl()
                kotlin.jvm.internal.l.d(r0)
                int r1 = r2.f40625b
                int r2 = r2.f40626c
                android.graphics.Bitmap r2 = com.apple.android.music.utils.i1.u(r1, r2, r0)
                androidx.lifecycle.MutableLiveData r3 = r3.getBitmapLiveData()
                r3.postValue(r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.common.QRCodeViewModel$a r0 = new com.apple.android.music.common.QRCodeViewModel$a
            r0.<init>()
            com.apple.android.music.common.QRCodeViewModel.Companion = r0
            return
    }

    public QRCodeViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.bitmapLiveData = r2
            return
    }

    public final void generateQRCode(int r5, int r6) {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.common.QRCodeViewModel$b r2 = new com.apple.android.music.common.QRCodeViewModel$b
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> getBitmapLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> r0 = r0.bitmapLiveData
            return r0
    }

    public final java.lang.String getSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.subtitle
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final void parseArguments(android.os.Bundle r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto La
            java.lang.String r1 = "qrcode_url"
            java.lang.String r1 = r3.getString(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            r2.url = r1
            if (r3 == 0) goto L16
            java.lang.String r1 = "qrcode_title"
            java.lang.String r1 = r3.getString(r1)
            goto L17
        L16:
            r1 = r0
        L17:
            r2.title = r1
            if (r3 == 0) goto L21
            java.lang.String r0 = "qrcode_subtitle"
            java.lang.String r0 = r3.getString(r0)
        L21:
            r2.subtitle = r0
            return
    }

    public final void setBitmapLiveData(androidx.lifecycle.MutableLiveData<android.graphics.Bitmap> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bitmapLiveData = r2
            return
    }

    public final void setSubtitle(java.lang.String r1) {
            r0 = this;
            r0.subtitle = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
