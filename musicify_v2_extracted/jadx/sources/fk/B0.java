package fk;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 implements p044bk.c<Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B0 f58262b = new B0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z<Unit> f58263a = new Z<>(Unit.f62964a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        this.f58263a.deserialize(decoder);
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58263a.getDescriptor();
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        Unit value = (Unit) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        this.f58263a.serialize(encoder, value);
    }
}
