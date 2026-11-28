package com.apple.android.music.library3;

import U5.C2449x;
import X.C2680g;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44361e;

    public /* synthetic */ J(Object obj, Object obj2, Object obj3, p308oi.a aVar, int i10, int i11) {
        this.f44357a = i11;
        this.f44358b = obj;
        this.f44359c = obj2;
        this.f44360d = obj3;
        this.f44361e = aVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44357a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                C2449x c2449x = (C2449x) this.f44359c;
                com.apple.android.music.collection.mediaapi.fragment.U0 u9 = (com.apple.android.music.collection.mediaapi.fragment.U0) this.f44360d;
                C2680g c2680g = (C2680g) this.f44361e;
                C3716v0.b((Q7.e) this.f44358b, c2449x, u9, c2680g, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(27649);
                C7015c c7015c = (C7015c) this.f44359c;
                p435v7.F f10 = (p435v7.F) this.f44360d;
                com.apple.android.music.collection2.fragment.c cVar = (com.apple.android.music.collection2.fragment.c) this.f44361e;
                p435v7.E.b((O0.i) this.f44358b, c7015c, f10, cVar, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
