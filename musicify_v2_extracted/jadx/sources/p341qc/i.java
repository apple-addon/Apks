package p341qc;

import X2.s;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.j;
import p135g3.z;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f74197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74199c;

    public i(String str, String str2, boolean z10) {
        this.f74197a = z10;
        this.f74198b = str;
        this.f74199c = str2;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        j.a(Row.a(s.a.f25535a), 1, 0, H0.i.c(-1008678482, true, new h(this.f74198b, this.f74199c, this.f74197a), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        return Unit.f62964a;
    }
}
