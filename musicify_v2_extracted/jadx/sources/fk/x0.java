package fk;

import com.google.android.gms.internal.measurement.C4625j2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements p044bk.c<p020ai.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f58373a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f58374b = C4625j2.b(S.f58280a, "kotlin.ULong");

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return new p020ai.z(decoder.s0(f58374b).I());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58374b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        long j10 = ((p020ai.z) obj).f29130a;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.H(f58374b).T(j10);
    }
}
