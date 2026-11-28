package com.apple.android.music.library3.librarypin;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44723c;

    public /* synthetic */ n(int i10, int i11, Object obj) {
        this.f44721a = i11;
        this.f44723c = obj;
        this.f44722b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f44721a) {
            case 0:
                num.intValue();
                LibraryPinKt.a((MediaEntity) this.f44723c, interfaceC6988n, o.m(this.f44722b | 1));
                return Unit.f62964a;
            default:
                return UIKitButton.Render$lambda$1((UIKitButton) this.f44723c, this.f44722b, interfaceC6988n, num.intValue());
        }
    }
}
