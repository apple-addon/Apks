package fk;

import com.google.android.gms.internal.measurement.C4625j2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 implements p044bk.c<p020ai.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A0 f58258a = new A0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f58259b = C4625j2.b(n0.f58336a, "kotlin.UShort");

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return new p020ai.C(decoder.s0(f58259b).U());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58259b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        short s10 = ((p020ai.C) obj).f29093a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.H(f58259b).f0(s10);
    }
}
