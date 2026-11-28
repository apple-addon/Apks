package p170I;

import kotlin.Unit;
import p048C4.C0558f;
import p149Gj.C1727r;
import p170I.AbstractC2146s;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;

/* JADX INFO: renamed from: I.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2122k<T, V extends AbstractC2146s> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2077S0<T, V> f6845a;

    /* JADX INFO: renamed from: b */
    public final T f6846b;

    /* JADX INFO: renamed from: c */
    public final long f6847c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<Unit> f6848d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f6849e;

    /* JADX INFO: renamed from: f */
    public V f6850f;

    /* JADX INFO: renamed from: g */
    public long f6851g;

    /* JADX INFO: renamed from: h */
    public long f6852h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f6853i = C0558f.m1093h(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public C2122k(Object obj, InterfaceC2077S0 interfaceC2077S0, AbstractC2146s abstractC2146s, long j10, Object obj2, long j11, InterfaceC21222a interfaceC21222a) {
        this.f6845a = interfaceC2077S0;
        this.f6846b = obj2;
        this.f6847c = j11;
        this.f6848d = interfaceC21222a;
        this.f6849e = C0558f.m1093h(obj);
        this.f6850f = (V) C1727r.m2955e(abstractC2146s);
        this.f6851g = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m3498a() {
        this.f6853i.setValue(Boolean.FALSE);
        this.f6848d.invoke();
    }
}
