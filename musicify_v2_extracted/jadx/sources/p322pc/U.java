package p322pc;

import H0.h;
import H0.i;
import O1.f;
import X2.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.o;
import p135g3.B;
import p135g3.D;
import p135g3.k;
import p135g3.y;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f68436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<Object> f68438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f68439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f68440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f68441g;

    public U(float f10, int i10, ArrayList arrayList, List list, int i11, h hVar, float f11) {
        this.f68435a = f10;
        this.f68436b = i10;
        this.f68437c = arrayList;
        this.f68438d = list;
        this.f68439e = i11;
        this.f68440f = hVar;
        this.f68441g = f11;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        s.a aVar = s.a.f25535a;
        y.a(B.h(aVar), 1, 0, i.c(-909248948, true, new T(this.f68438d, this.f68439e, this.f68440f, this.f68441g), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        float f10 = this.f68435a;
        if (f.a(f10, 0) > 0) {
            if (this.f68436b < o.s(this.f68437c)) {
                D.a(B.d(aVar, f10), interfaceC6988n2, 0);
            }
        }
        return Unit.f62964a;
    }
}
