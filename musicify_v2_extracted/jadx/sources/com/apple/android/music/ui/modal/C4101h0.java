package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4101h0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50914c;

    public /* synthetic */ C4101h0(Object obj, int i10, Object obj2) {
        this.f50912a = i10;
        this.f50913b = obj;
        this.f50914c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50912a) {
            case 0:
                p482xh.Q rememberBottomSheetState = (p482xh.Q) obj;
                EnumC4126u0 it = (EnumC4126u0) obj2;
                kotlin.jvm.internal.l.g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.valueOf(!((Boolean) ((InterfaceC7000t0) this.f50913b).getValue()).booleanValue() && (!((Boolean) ((InterfaceC7000t0) this.f50914c).getValue()).booleanValue() || it == EnumC4126u0.COLLAPSED));
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((H0.h) this.f50913b).invoke(((p331q0.B0) this.f50914c).f68930a, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
        }
    }
}
