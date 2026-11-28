package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p252m1.InterfaceC5472u;
import p322pc.C5709m;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4092d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50875a;

    public /* synthetic */ C4092d(int i10) {
        this.f50875a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50875a) {
            case 0:
                ((Integer) obj2).getClass();
                AnthemBottomSheetKt.b((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 1:
                ((Integer) obj2).getClass();
                C5709m.a((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 2:
                return Integer.valueOf(((InterfaceC5472u) obj).x(((Integer) obj2).intValue()));
            default:
                L0.w wVar = (L0.w) obj;
                K1.m mVar = (K1.m) obj2;
                O1.p pVar = new O1.p(mVar.f9885a);
                p507z1.I i10 = p507z1.H.f86268x;
                return p042bi.o.p(p507z1.H.a(pVar, i10, wVar), p507z1.H.a(new O1.p(mVar.f9886b), i10, wVar));
        }
    }
}
