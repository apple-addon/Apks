package fk;

import com.google.android.gms.internal.measurement.C4625j2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 implements p044bk.c<p020ai.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f58358a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f58359b = C4625j2.b(J.f58272a, "kotlin.UInt");

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return new p020ai.x(decoder.s0(f58359b).B());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58359b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        int i10 = ((p020ai.x) obj).f29126a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.H(f58359b).x0(i10);
    }
}
