package hk;

import ai.C8520C;
import ai.C8545v;
import ai.C8547x;
import ai.C8549z;
import de.AbstractC18125f;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p127Fi.C1443i;
import p149Gj.C1731v;
import p195J3.C2462J;
import p660gk.AbstractC18808c;
import p700ik.C19249c;

/* JADX INFO: renamed from: hk.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19014t extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final AbstractC18993a f60934b;

    /* JADX INFO: renamed from: c */
    public final C19249c f60935c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19014t(AbstractC18993a abstractC18993a, AbstractC18808c json) {
        super(15);
        C19981l.m26525g(json, "json");
        this.f60934b = abstractC18993a;
        this.f60935c = json.f60461b;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: A0 */
    public final byte mo1924A0() {
        C8545v c8545v;
        AbstractC18993a abstractC18993a = this.f60934b;
        String strM25216l = abstractC18993a.m25216l();
        try {
            C19981l.m26525g(strM25216l, "<this>");
            C8547x c8547xM2493m = C1443i.m2493m(strM25216l);
            if (c8547xM2493m != null) {
                int i10 = c8547xM2493m.f29540a;
                c8545v = Integer.compareUnsigned(i10, 255) > 0 ? null : new C8545v((byte) i10);
            }
            if (c8545v != null) {
                return c8545v.f29536a;
            }
            C1731v.m2965o(strM25216l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'UByte' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: B */
    public final int mo1925B() {
        AbstractC18993a abstractC18993a = this.f60934b;
        String strM25216l = abstractC18993a.m25216l();
        try {
            C19981l.m26525g(strM25216l, "<this>");
            C8547x c8547xM2493m = C1443i.m2493m(strM25216l);
            if (c8547xM2493m != null) {
                return c8547xM2493m.f29540a;
            }
            C1731v.m2965o(strM25216l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'UInt' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: I */
    public final long mo1929I() {
        AbstractC18993a abstractC18993a = this.f60934b;
        String strM25216l = abstractC18993a.m25216l();
        try {
            C19981l.m26525g(strM25216l, "<this>");
            C8549z c8549zM2494n = C1443i.m2494n(strM25216l);
            if (c8549zM2494n != null) {
                return c8549zM2494n.f29544a;
            }
            C1731v.m2965o(strM25216l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'ULong' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: U */
    public final short mo1935U() {
        C8520C c8520c;
        AbstractC18993a abstractC18993a = this.f60934b;
        String strM25216l = abstractC18993a.m25216l();
        try {
            C19981l.m26525g(strM25216l, "<this>");
            C8547x c8547xM2493m = C1443i.m2493m(strM25216l);
            if (c8547xM2493m != null) {
                int i10 = c8547xM2493m.f29540a;
                c8520c = Integer.compareUnsigned(i10, 65535) > 0 ? null : new C8520C((short) i10);
            }
            if (c8520c != null) {
                return c8520c.f29507a;
            }
            C1731v.m2965o(strM25216l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'UShort' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60935c;
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public final int mo24451v0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }
}
