package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f50663d;

    public /* synthetic */ C0(int i10, int i11, Object obj, Object obj2) {
        this.f50660a = i11;
        this.f50662c = obj;
        this.f50663d = obj2;
        this.f50661b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f50660a) {
            case 0:
                num.intValue();
                D0.a((String) this.f50662c, (p308oi.a) this.f50663d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f50661b | 1));
                break;
            default:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f50661b | 1);
                p331q0.K0.a((p331q0.E0) this.f50662c, (O0.i) this.f50663d, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
