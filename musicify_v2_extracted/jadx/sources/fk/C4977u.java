package fk;

import Gj.C1149a;

/* JADX INFO: renamed from: fk.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4977u implements p044bk.c<Hj.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4977u f58356a = new C4977u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58357b = new g0("kotlin.time.Duration", dk.d.i.f56960a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        int i10 = Hj.a.f6551d;
        String value = decoder.p0();
        kotlin.jvm.internal.l.g(value, "value");
        try {
            return new Hj.a(C1149a.d(value));
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(F9.j.c("Invalid ISO duration string format: '", value, "'."), e10);
        }
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58357b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        long j10 = ((Hj.a) obj).f6552a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        int i10 = Hj.a.f6551d;
        StringBuilder sb2 = new StringBuilder();
        if (j10 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jV = j10 < 0 ? Hj.a.v(j10) : j10;
        long jT = Hj.a.t(jV, Hj.c.HOURS);
        int iO = Hj.a.o(jV);
        int iQ = Hj.a.q(jV);
        int iP = Hj.a.p(jV);
        if (Hj.a.r(j10)) {
            jT = 9999999999999L;
        }
        boolean z10 = false;
        boolean z11 = jT != 0;
        boolean z12 = (iQ == 0 && iP == 0) ? false : true;
        if (iO != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(jT);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iO);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            Hj.a.e(sb2, iQ, iP, 9, "S", true);
        }
        encoder.D0(sb2.toString());
    }
}
