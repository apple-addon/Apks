package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4338y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f52241e;

    public /* synthetic */ C4338y(Object obj, Object obj2, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f52237a = i11;
        this.f52239c = obj;
        this.f52240d = obj2;
        this.f52241e = interfaceC2826f;
        this.f52238b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52237a) {
            case 0:
                return UIKitNavigationBar.Render$lambda$6((UIKitNavigationBar) this.f52239c, (p506z0.W) this.f52240d, (p308oi.l) this.f52241e, this.f52238b, (InterfaceC6988n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj2).intValue();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f52238b | 1);
                p132g0.o.c((p090e0.g) this.f52239c, (p172i0.h) this.f52240d, (p308oi.a) this.f52241e, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
        }
    }
}
