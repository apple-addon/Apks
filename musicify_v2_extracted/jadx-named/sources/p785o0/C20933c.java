package p785o0;

import p067D1.AbstractC0751f;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4290d;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25693x;

/* JADX INFO: renamed from: o0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20933c {

    /* JADX INFO: renamed from: h */
    public static C20933c f67978h;

    /* JADX INFO: renamed from: a */
    public final EnumC4300n f67979a;

    /* JADX INFO: renamed from: b */
    public final C25665X f67980b;

    /* JADX INFO: renamed from: c */
    public final C4290d f67981c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0751f.a f67982d;

    /* JADX INFO: renamed from: e */
    public final C25665X f67983e;

    /* JADX INFO: renamed from: f */
    public float f67984f = Float.NaN;

    /* JADX INFO: renamed from: g */
    public float f67985g = Float.NaN;

    /* JADX INFO: renamed from: o0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C20933c m27521a(C20933c c20933c, EnumC4300n enumC4300n, C25665X c25665x, InterfaceC4289c interfaceC4289c, AbstractC0751f.a aVar) {
            if (c20933c != null && enumC4300n == c20933c.f67979a && C25666Y.m31999a(c25665x, enumC4300n).equals(c20933c.f67980b) && interfaceC4289c.getDensity() == c20933c.f67981c.f14575a && aVar == c20933c.f67982d) {
                return c20933c;
            }
            C20933c c20933c2 = C20933c.f67978h;
            if (c20933c2 != null && enumC4300n == c20933c2.f67979a && C25666Y.m31999a(c25665x, enumC4300n).equals(c20933c2.f67980b) && interfaceC4289c.getDensity() == c20933c2.f67981c.f14575a && aVar == c20933c2.f67982d) {
                return c20933c2;
            }
            C20933c c20933c3 = new C20933c(enumC4300n, C25666Y.m31999a(c25665x, enumC4300n), new C4290d(interfaceC4289c.getDensity(), interfaceC4289c.mo6325y1()), aVar);
            C20933c.f67978h = c20933c3;
            return c20933c3;
        }
    }

    public C20933c(EnumC4300n enumC4300n, C25665X c25665x, C4290d c4290d, AbstractC0751f.a aVar) {
        this.f67979a = enumC4300n;
        this.f67980b = c25665x;
        this.f67981c = c4290d;
        this.f67982d = aVar;
        this.f67983e = C25666Y.m31999a(c25665x, enumC4300n);
    }

    /* JADX INFO: renamed from: a */
    public final long m27520a(int i10, long j10) {
        int iM6454i;
        float f10 = this.f67985g;
        float f11 = this.f67984f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = C20934d.f67986a;
            long jM6460b = C4288b.m6460b(0, 0, 15);
            C4290d c4290d = this.f67981c;
            float fM32003d = C25693x.m32051a(str, this.f67983e, jM6460b, c4290d, this.f67982d, 1, 96).m32003d();
            float fM32003d2 = C25693x.m32051a(C20934d.f67987b, this.f67983e, C4288b.m6460b(0, 0, 15), c4290d, this.f67982d, 2, 96).m32003d() - fM32003d;
            this.f67985g = fM32003d;
            this.f67984f = fM32003d2;
            f11 = fM32003d2;
            f10 = fM32003d;
        }
        if (i10 != 1) {
            int iRound = Math.round((f11 * (i10 - 1)) + f10);
            iM6454i = iRound >= 0 ? iRound : 0;
            int iM6452g = C4287a.m6452g(j10);
            if (iM6454i > iM6452g) {
                iM6454i = iM6452g;
            }
        } else {
            iM6454i = C4287a.m6454i(j10);
        }
        return C4288b.m6459a(C4287a.m6455j(j10), C4287a.m6453h(j10), iM6454i, C4287a.m6452g(j10));
    }
}
