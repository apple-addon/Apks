package com.apple.android.music.common;

import com.apple.android.music.library2.LibraryTabbedContentFragment;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p438V0.InterfaceC7016x;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11926o0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42872a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42873b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11926o0(Object obj, int i10) {
        super(0);
        this.f42872a = i10;
        this.f42873b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42872a) {
            case 0:
                return (BaseActivityFragment) this.f42873b;
            case 1:
                return ((LibraryTabbedContentFragment) this.f42873b).requireActivity().getDefaultViewModelCreationExtras();
            default:
                AbstractC20995d0 abstractC20995d0 = (AbstractC20995d0) this.f42873b;
                InterfaceC7016x interfaceC7016x = abstractC20995d0.f68403m0;
                C19981l.m26522d(interfaceC7016x);
                abstractC20995d0.m27735d1(interfaceC7016x, abstractC20995d0.f68402l0);
                return Unit.f64582a;
        }
    }
}
