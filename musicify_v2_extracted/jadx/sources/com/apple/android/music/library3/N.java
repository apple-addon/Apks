package com.apple.android.music.library3;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44489b;

    public /* synthetic */ N(int i10, int i11, Object obj) {
        this.f44488a = i11;
        this.f44489b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f44488a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C3716v0.j((Q7.e) this.f44489b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                p135g3.D.a((X2.s) this.f44489b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
