package hk;

import gk.AbstractC5005c;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: hk.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5037t extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC5019a f59372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ik.c f59373c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5037t(AbstractC5019a abstractC5019a, AbstractC5005c json) {
        super(15);
        kotlin.jvm.internal.l.g(json, "json");
        this.f59372b = abstractC5019a;
        this.f59373c = json.f58901b;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final byte A0() {
        p020ai.v vVar;
        AbstractC5019a abstractC5019a = this.f59372b;
        String strL = abstractC5019a.l();
        try {
            kotlin.jvm.internal.l.g(strL, "<this>");
            p020ai.x xVarM = Fi.i.m(strL);
            if (xVarM != null) {
                int i10 = xVarM.f29126a;
                vVar = Integer.compareUnsigned(i10, 255) > 0 ? null : new p020ai.v((byte) i10);
            }
            if (vVar != null) {
                return vVar.f29122a;
            }
            Gj.v.o(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int B() {
        AbstractC5019a abstractC5019a = this.f59372b;
        String strL = abstractC5019a.l();
        try {
            kotlin.jvm.internal.l.g(strL, "<this>");
            p020ai.x xVarM = Fi.i.m(strL);
            if (xVarM != null) {
                return xVarM.f29126a;
            }
            Gj.v.o(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final long I() {
        AbstractC5019a abstractC5019a = this.f59372b;
        String strL = abstractC5019a.l();
        try {
            kotlin.jvm.internal.l.g(strL, "<this>");
            p020ai.z zVarN = Fi.i.n(strL);
            if (zVarN != null) {
                return zVarN.f29130a;
            }
            Gj.v.o(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final short U() {
        p020ai.C c10;
        AbstractC5019a abstractC5019a = this.f59372b;
        String strL = abstractC5019a.l();
        try {
            kotlin.jvm.internal.l.g(strL, "<this>");
            p020ai.x xVarM = Fi.i.m(strL);
            if (xVarM != null) {
                int i10 = xVarM.f29126a;
                c10 = Integer.compareUnsigned(i10, 65535) > 0 ? null : new p020ai.C((short) i10);
            }
            if (c10 != null) {
                return c10.f29093a;
            }
            Gj.v.o(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59373c;
    }

    @Override // ek.a
    public final int v0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }
}
