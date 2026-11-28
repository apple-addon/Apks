package gk;

import J3.C1330c;
import fk.g0;
import fk.x0;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements p044bk.c<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f58938a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58939b = p088dk.h.a("kotlinx.serialization.json.JsonLiteral", dk.d.i.f56960a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        l lVarA = O2.j.b(decoder).A();
        if (lVarA instanceof t) {
            return (t) lVarA;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw O1.q.e(C1330c.c(G.f62970a, lVarA.getClass(), sb2), lVarA.toString(), -1);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58939b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        Double dValueOf;
        t value = (t) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        boolean z10 = value.f58935a;
        String str = value.f58937c;
        if (z10) {
            encoder.D0(str);
            return;
        }
        p088dk.e eVar = value.f58936b;
        if (eVar != null) {
            encoder.H(eVar).D0(str);
            return;
        }
        Long lR = Gj.v.r(str);
        if (lR != null) {
            encoder.T(lR.longValue());
            return;
        }
        p020ai.z zVarN = Fi.i.n(str);
        if (zVarN != null) {
            encoder.H(x0.f58374b).T(zVarN.f29130a);
            return;
        }
        Boolean bool = null;
        try {
            dValueOf = Gj.v.n(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            encoder.r(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            encoder.h0(bool.booleanValue());
        } else {
            encoder.D0(str);
        }
    }
}
