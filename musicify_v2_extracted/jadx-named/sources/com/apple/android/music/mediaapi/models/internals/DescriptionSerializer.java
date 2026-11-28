package com.apple.android.music.mediaapi.models.internals;

import bi.C10075n;
import ck.C10375a;
import dk.AbstractC18182j;
import dk.C18173a;
import dk.C18178f;
import dk.InterfaceC18177e;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/DescriptionSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Description;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Description;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Description;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DescriptionSerializer implements InterfaceC10091c<Description> {
    public static final DescriptionSerializer INSTANCE = new DescriptionSerializer();
    private static final InterfaceC18177e descriptor;

    static {
        InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[0];
        if (C1708A.m2860Q("Description")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a("Description");
        descriptor$lambda$0(c18173a);
        descriptor = new C18178f("Description", AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a);
    }

    private DescriptionSerializer() {
    }

    private static final Unit descriptor$lambda$0(C18173a buildClassSerialDescriptor) {
        C19981l.m26525g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        C18566o0 c18566o0 = C18566o0.f59891a;
        buildClassSerialDescriptor.m24194a("standard", C10375a.m14870b(c18566o0).getDescriptor(), (12 & 8) == 0);
        buildClassSerialDescriptor.m24194a("short", C10375a.m14870b(c18566o0).getDescriptor(), (12 & 8) == 0);
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // p569bk.InterfaceC10090b
    public Description deserialize(InterfaceC18340c decoder) {
        String strMo25048d;
        C19981l.m26525g(decoder, "decoder");
        String strMo25048d2 = null;
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("Expected JSON decoder");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (abstractC18817lMo25057A instanceof AbstractC18803B) {
            return new Description(((AbstractC18803B) abstractC18817lMo25057A).mo25048d(), null, 2, null);
        }
        if (!(abstractC18817lMo25057A instanceof C18830y)) {
            return new Description(null, null, 3, null);
        }
        AbstractC18817l abstractC18817l = (AbstractC18817l) C18818m.m25069k(abstractC18817lMo25057A).get("standard");
        if (abstractC18817l != null) {
            AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
            if (abstractC18803BM25070l instanceof C18828w) {
                strMo25048d = null;
            } else {
                strMo25048d = abstractC18803BM25070l.mo25048d();
            }
        } else {
            strMo25048d = null;
        }
        AbstractC18817l abstractC18817l2 = (AbstractC18817l) C18818m.m25069k(abstractC18817lMo25057A).get("short");
        if (abstractC18817l2 != null) {
            AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l2);
            if (!(abstractC18803BM25070l2 instanceof C18828w)) {
                strMo25048d2 = abstractC18803BM25070l2.mo25048d();
            }
        }
        return new Description(strMo25048d, strMo25048d2);
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Description value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("Expected JSON encoder");
        }
        C18831z c18831z = new C18831z();
        String standard = value.getStandard();
        if (standard != null) {
            C0953M.m1676q(c18831z, "standard", standard);
        }
        String str = value.getShort();
        if (str != null) {
            C0953M.m1676q(c18831z, "short", str);
        }
        interfaceC18821p.mo25075E(c18831z.m25079a());
    }
}
