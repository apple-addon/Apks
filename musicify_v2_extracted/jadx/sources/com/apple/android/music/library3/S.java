package com.apple.android.music.library3;

import U5.C2449x;
import X.C2680g;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p200j8.C5094c;
import p221k8.C5202k1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f44514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44515e;

    public /* synthetic */ S(Object obj, InterfaceC2826f interfaceC2826f, p308oi.a aVar, int i10, int i11) {
        this.f44511a = i11;
        this.f44513c = obj;
        this.f44514d = interfaceC2826f;
        this.f44515e = aVar;
        this.f44512b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f44511a) {
            case 0:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f44512b | 1);
                C3716v0.d((Q7.e) this.f44513c, (C2449x) this.f44514d, (C2680g) this.f44515e, interfaceC6988n, iM);
                break;
            default:
                num.intValue();
                C5202k1.b((C5094c) this.f44513c, (p308oi.a) this.f44514d, this.f44515e, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f44512b | 1));
                break;
        }
        return Unit.f62964a;
    }
}
