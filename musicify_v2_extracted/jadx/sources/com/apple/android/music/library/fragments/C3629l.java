package com.apple.android.music.library.fragments;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3629l implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f44022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44023b;

    public C3629l(BlurTarget blurTarget, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44022a = blurTarget;
        this.f44023b = libraryDetailsPageFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, H0.i.c(1797585206, true, new C3628k(this.f44022a, this.f44023b), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
