package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18577u implements InterfaceC10091c<C2035a> {

    /* JADX INFO: renamed from: a */
    public static final C18577u f59907a = new C18577u();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59908b = new C18550g0("kotlin.time.Duration", AbstractC18176d.i.f58471a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        int i10 = C2035a.f6615d;
        String value = decoder.mo1954p0();
        C19981l.m26525g(value, "value");
        try {
            return new C2035a(C1710a.m2890d(value));
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(C1364j.m2297c("Invalid ISO duration string format: '", value, "'."), e10);
        }
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59908b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        long j10 = ((C2035a) obj).f6616a;
        C19981l.m26525g(encoder, "encoder");
        int i10 = C2035a.f6615d;
        StringBuilder sb2 = new StringBuilder();
        if (j10 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jM3381v = j10 < 0 ? C2035a.m3381v(j10) : j10;
        long jM3379t = C2035a.m3379t(jM3381v, EnumC2037c.HOURS);
        int iM3374o = C2035a.m3374o(jM3381v);
        int iM3376q = C2035a.m3376q(jM3381v);
        int iM3375p = C2035a.m3375p(jM3381v);
        if (C2035a.m3377r(j10)) {
            jM3379t = 9999999999999L;
        }
        boolean z10 = false;
        boolean z11 = jM3379t != 0;
        boolean z12 = (iM3376q == 0 && iM3375p == 0) ? false : true;
        if (iM3374o != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(jM3379t);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iM3374o);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            C2035a.m3371e(sb2, iM3376q, iM3375p, 9, "S", true);
        }
        encoder.mo3426D0(sb2.toString());
    }
}
