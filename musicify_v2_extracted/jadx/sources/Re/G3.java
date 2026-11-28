package Re;

import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G3 extends AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H3 f17285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G3(H3 h3, InterfaceC1997w1 interfaceC1997w1) {
        super(interfaceC1997w1);
        this.f17285e = h3;
    }

    @Override // Re.AbstractC1990v
    public final void c() {
        H3 h3 = this.f17285e;
        h3.f17295d.g();
        B3 b10 = h3.f17295d;
        b10.f18141a.f17572H.getClass();
        h3.a(SystemClock.elapsedRealtime(), false, false);
        R0 r10 = b10.f18141a;
        C1995w c1995w = r10.f17575Q;
        R0.d(c1995w);
        r10.f17572H.getClass();
        c1995w.m(SystemClock.elapsedRealtime());
    }
}
