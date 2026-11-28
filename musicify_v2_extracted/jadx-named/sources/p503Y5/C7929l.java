package p503Y5;

import android.os.SystemClock;
import p048C4.C0558f;
import p111F2.C1236a;
import p194J2.C2443a;
import p419U0.C6546f;
import p438V0.C7018z;
import p478X0.C7565b;
import p478X0.InterfaceC7568e;
import p518Z0.AbstractC8041c;
import p757m1.InterfaceC20527k;
import p902ui.C23539j;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: Y5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7929l extends AbstractC8041c {

    /* JADX INFO: renamed from: f */
    public AbstractC8041c f27134f;

    /* JADX INFO: renamed from: g */
    public final AbstractC8041c f27135g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20527k f27136h;

    /* JADX INFO: renamed from: j */
    public final int f27137j;

    /* JADX INFO: renamed from: k */
    public final boolean f27138k;

    /* JADX INFO: renamed from: y */
    public boolean f27141y;

    /* JADX INFO: renamed from: l */
    public final C25506A0 f27139l = new C25506A0(0);

    /* JADX INFO: renamed from: x */
    public long f27140x = -1;

    /* JADX INFO: renamed from: H */
    public final C25641z0 f27132H = new C25641z0(1.0f);

    /* JADX INFO: renamed from: L */
    public final C25512C0 f27133L = C0558f.m1093h(null);

    public C7929l(AbstractC8041c abstractC8041c, AbstractC8041c abstractC8041c2, InterfaceC20527k interfaceC20527k, int i10, boolean z10) {
        this.f27134f = abstractC8041c;
        this.f27135g = abstractC8041c2;
        this.f27136h = interfaceC20527k;
        this.f27137j = i10;
        this.f27138k = z10;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f27132H.mo31896o(f10);
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f27133L.setValue(c7018z);
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        AbstractC8041c abstractC8041c = this.f27134f;
        long jMo1185h = abstractC8041c != null ? abstractC8041c.mo1185h() : 0L;
        AbstractC8041c abstractC8041c2 = this.f27135g;
        long jMo1185h2 = abstractC8041c2 != null ? abstractC8041c2.mo1185h() : 0L;
        boolean z10 = jMo1185h != 9205357640488583168L;
        boolean z11 = jMo1185h2 != 9205357640488583168L;
        if (z10 && z11) {
            return C2443a.m3839b(Math.max(C6546f.m8835d(jMo1185h), C6546f.m8835d(jMo1185h2)), Math.max(C6546f.m8833b(jMo1185h), C6546f.m8833b(jMo1185h2)));
        }
        return 9205357640488583168L;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        boolean z10 = this.f27141y;
        AbstractC8041c abstractC8041c = this.f27135g;
        C25641z0 c25641z0 = this.f27132H;
        if (z10) {
            m10394j(interfaceC7568e, abstractC8041c, c25641z0.mo31756a());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f27140x == -1) {
            this.f27140x = jUptimeMillis;
        }
        float f10 = (jUptimeMillis - this.f27140x) / this.f27137j;
        float fMo31756a = c25641z0.mo31756a() * C23539j.m29859g(f10, 0.0f, 1.0f);
        float fMo31756a2 = this.f27138k ? c25641z0.mo31756a() - fMo31756a : c25641z0.mo31756a();
        this.f27141y = f10 >= 1.0f;
        m10394j(interfaceC7568e, this.f27134f, fMo31756a2);
        m10394j(interfaceC7568e, abstractC8041c, fMo31756a);
        if (this.f27141y) {
            this.f27134f = null;
        } else {
            C25506A0 c25506a0 = this.f27139l;
            c25506a0.mo31949f(c25506a0.mo31950p() + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m10394j(InterfaceC7568e interfaceC7568e, AbstractC8041c abstractC8041c, float f10) {
        if (abstractC8041c == null || f10 <= 0.0f) {
            return;
        }
        long jMo10050c = interfaceC7568e.mo10050c();
        long jMo1185h = abstractC8041c.mo1185h();
        long jM2163o = (jMo1185h == 9205357640488583168L || C6546f.m8836e(jMo1185h) || jMo10050c == 9205357640488583168L || C6546f.m8836e(jMo10050c)) ? jMo10050c : C1236a.m2163o(jMo1185h, this.f27136h.mo27071a(jMo1185h, jMo10050c));
        C25512C0 c25512c0 = this.f27133L;
        if (jMo10050c == 9205357640488583168L || C6546f.m8836e(jMo10050c)) {
            abstractC8041c.m10564g(interfaceC7568e, jM2163o, f10, (C7018z) c25512c0.getValue());
            return;
        }
        float f11 = 2;
        float fM8835d = (C6546f.m8835d(jMo10050c) - C6546f.m8835d(jM2163o)) / f11;
        float fM8833b = (C6546f.m8833b(jMo10050c) - C6546f.m8833b(jM2163o)) / f11;
        interfaceC7568e.mo10004E1().f25717a.m10033h(fM8835d, fM8833b, fM8835d, fM8833b);
        abstractC8041c.m10564g(interfaceC7568e, jM2163o, f10, (C7018z) c25512c0.getValue());
        C7565b c7565b = interfaceC7568e.mo10004E1().f25717a;
        float f12 = -fM8835d;
        float f13 = -fM8833b;
        c7565b.m10033h(f12, f13, f12, f13);
    }
}
