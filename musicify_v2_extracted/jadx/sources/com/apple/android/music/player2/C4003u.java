package com.apple.android.music.player2;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorViewPreviewKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4003u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47469a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f47470b;

    public /* synthetic */ C4003u(int i10) {
        this.f47470b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f47469a) {
            case 0:
                num.getClass();
                C4004v.a(this.f47470b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                return UIKitActivityIndicatorViewPreviewKt.ActivityIndicatorStatesPreview$lambda$0(this.f47470b, interfaceC6988n, num.intValue());
        }
    }
}
