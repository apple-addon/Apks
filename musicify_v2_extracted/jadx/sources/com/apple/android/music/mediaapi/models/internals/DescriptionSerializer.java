package com.apple.android.music.mediaapi.models.internals;

import E1.M;
import Gj.A;
import ek.d;
import fk.o0;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p044bk.c;
import p088dk.a;
import p088dk.e;
import p088dk.f;
import p088dk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Description;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DescriptionSerializer implements c<Description> {
    public static final DescriptionSerializer INSTANCE = new DescriptionSerializer();
    private static final e descriptor;

    static {
        e[] eVarArr = new e[0];
        if (A.Q("Description")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a("Description");
        descriptor$lambda$0(aVar);
        descriptor = new f("Description", j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar);
    }

    private DescriptionSerializer() {
    }

    private static final Unit descriptor$lambda$0(a buildClassSerialDescriptor) {
        l.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        o0 o0Var = o0.f58340a;
        buildClassSerialDescriptor.a("standard", p066ck.a.b(o0Var).getDescriptor(), (12 & 8) == 0);
        buildClassSerialDescriptor.a("short", p066ck.a.b(o0Var).getDescriptor(), (12 & 8) == 0);
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // p044bk.b
    public Description deserialize(ek.c decoder) {
        String strD;
        l.g(decoder, "decoder");
        String strD2 = null;
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("Expected JSON decoder");
        }
        gk.l lVarA = kVar.A();
        if (lVarA instanceof B) {
            return new Description(((B) lVarA).d(), null, 2, null);
        }
        if (!(lVarA instanceof y)) {
            return new Description(null, null, 3, null);
        }
        gk.l lVar = (gk.l) m.k(lVarA).get("standard");
        if (lVar != null) {
            B bL = m.l(lVar);
            if (bL instanceof w) {
                strD = null;
            } else {
                strD = bL.d();
            }
        } else {
            strD = null;
        }
        gk.l lVar2 = (gk.l) m.k(lVarA).get("short");
        if (lVar2 != null) {
            B bL2 = m.l(lVar2);
            if (!(bL2 instanceof w)) {
                strD2 = bL2.d();
            }
        }
        return new Description(strD, strD2);
    }

    @Override // p044bk.j
    public void serialize(d encoder, Description value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("Expected JSON encoder");
        }
        z zVar = new z();
        String standard = value.getStandard();
        if (standard != null) {
            M.q(zVar, "standard", standard);
        }
        String str = value.getShort();
        if (str != null) {
            M.q(zVar, "short", str);
        }
        pVar.E(zVar.a());
    }
}
