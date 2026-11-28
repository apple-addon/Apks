package com.apple.android.music.common;

import V0.InterfaceC2557x;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import kotlin.Unit;
import p291o1.AbstractC5558d0;

/* JADX INFO: renamed from: com.apple.android.music.common.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3483o0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41680b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3483o0(Object obj, int i10) {
        super(0);
        this.f41679a = i10;
        this.f41680b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f41679a) {
            case 0:
                return (BaseActivityFragment) this.f41680b;
            case 1:
                return ((LibraryTabbedContentFragment) this.f41680b).requireActivity().getDefaultViewModelCreationExtras();
            default:
                AbstractC5558d0 abstractC5558d0 = (AbstractC5558d0) this.f41680b;
                InterfaceC2557x interfaceC2557x = abstractC5558d0.f66729m0;
                kotlin.jvm.internal.l.d(interfaceC2557x);
                abstractC5558d0.d1(interfaceC2557x, abstractC5558d0.f66728l0);
                return Unit.f62964a;
        }
    }
}
