package p660gk;

import ai.C8549z;
import dk.AbstractC18176d;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18550g0;
import fk.C18584x0;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p127Fi.C1443i;
import p149Gj.C1731v;
import p195J3.C2491c;
import p295O1.C4303q;
import p296O2.C4315j;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18826u implements InterfaceC10091c<C18825t> {

    /* JADX INFO: renamed from: a */
    public static final C18826u f60498a = new C18826u();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f60499b = C18180h.m24204a("kotlinx.serialization.json.JsonLiteral", AbstractC18176d.i.f58471a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        AbstractC18817l abstractC18817lMo25057A = C4315j.m6547b(decoder).mo25057A();
        if (abstractC18817lMo25057A instanceof C18825t) {
            return (C18825t) abstractC18817lMo25057A;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw C4303q.m6506e(C2491c.m3974c(C19965G.f64588a, abstractC18817lMo25057A.getClass(), sb2), abstractC18817lMo25057A.toString(), -1);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60499b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        Double dValueOf;
        C18825t value = (C18825t) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        boolean z10 = value.f60495a;
        String str = value.f60497c;
        if (z10) {
            encoder.mo3426D0(str);
            return;
        }
        InterfaceC18177e interfaceC18177e = value.f60496b;
        if (interfaceC18177e != null) {
            encoder.mo3428H(interfaceC18177e).mo3426D0(str);
            return;
        }
        Long lM2968r = C1731v.m2968r(str);
        if (lM2968r != null) {
            encoder.mo3432T(lM2968r.longValue());
            return;
        }
        C8549z c8549zM2494n = C1443i.m2494n(str);
        if (c8549zM2494n != null) {
            encoder.mo3428H(C18584x0.f59925b).mo3432T(c8549zM2494n.f29544a);
            return;
        }
        Boolean bool = null;
        try {
            dValueOf = C1731v.m2964n(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            encoder.mo3455r(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            encoder.mo3441h0(bool.booleanValue());
        } else {
            encoder.mo3426D0(str);
        }
    }
}
