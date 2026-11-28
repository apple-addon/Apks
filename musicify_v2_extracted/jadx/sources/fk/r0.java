package fk;

import com.google.android.gms.internal.measurement.C4625j2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements p044bk.c<p020ai.v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f58348a = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f58349b = C4625j2.b(C4968k.f58328a, "kotlin.UByte");

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return new p020ai.v(decoder.s0(f58349b).A0());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58349b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        byte b10 = ((p020ai.v) obj).f29122a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.H(f58349b).w(b10);
    }
}
