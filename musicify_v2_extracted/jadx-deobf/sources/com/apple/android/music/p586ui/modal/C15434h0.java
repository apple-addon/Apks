package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p822q0.C21732B0;
import p958xh.C25151Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15434h0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52288a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52289b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f52290c;

    public /* synthetic */ C15434h0(Object obj, int i10, Object obj2) {
        this.f52288a = i10;
        this.f52289b = obj;
        this.f52290c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52288a) {
            case 0:
                C25151Q rememberBottomSheetState = (C25151Q) obj;
                EnumC15469u0 it = (EnumC15469u0) obj2;
                C19981l.m26525g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                C19981l.m26525g(it, "it");
                return Boolean.valueOf(!((Boolean) ((InterfaceC25623t0) this.f52289b).getValue()).booleanValue() && (!((Boolean) ((InterfaceC25623t0) this.f52290c).getValue()).booleanValue() || it == EnumC15469u0.COLLAPSED));
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((C1852h) this.f52289b).invoke(((C21732B0) this.f52290c).f70627a, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
        }
    }
}
