package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4105j0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f50925b;

    public /* synthetic */ C4105j0(int i10, p308oi.p pVar) {
        this.f50924a = i10;
        this.f50925b = pVar;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f50924a) {
            case 0:
                S.A BottomSheetScaffold = (S.A) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(BottomSheetScaffold, "$this$BottomSheetScaffold");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(BottomSheetScaffold) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    ((H0.h) this.f50925b).invoke(BottomSheetScaffold, interfaceC6988n, Integer.valueOf(iIntValue & 14));
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    this.f50925b.invoke(interfaceC6988n2, 0);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
