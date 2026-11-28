package p421uc;

import H0.i;
import X2.s;
import Y2.e;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.D;
import p135g3.j;
import p135g3.k;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f76696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f76697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f76699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76701f;

    public w(boolean z10, e eVar, String str, float f10, String str2, String str3) {
        this.f76696a = z10;
        this.f76697b = eVar;
        this.f76698c = str;
        this.f76699d = f10;
        this.f76700e = str2;
        this.f76701f = str3;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        s.a aVar = s.a.f25535a;
        j.a(Column.a(B.a(aVar)), 1, 0, i.c(-924930117, true, new v(this.f76699d, this.f76698c, this.f76700e, this.f76701f), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        G.b(this.f76696a, null, this.f76697b, interfaceC6988n2, 0);
        D.a(B.d(aVar, 4), interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
