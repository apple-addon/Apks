package fk;

import fk.d0;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f0<Element, Array, Builder extends d0<Array>> extends AbstractC4973p<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f58313b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p044bk.c<Element> primitiveSerializer) {
        super(primitiveSerializer);
        kotlin.jvm.internal.l.g(primitiveSerializer, "primitiveSerializer");
        this.f58313b = new e0(primitiveSerializer.getDescriptor());
    }

    @Override // fk.AbstractC4955a
    public final Object a() {
        return g(j());
    }

    @Override // fk.AbstractC4955a
    public final int b(Object obj) {
        d0 d0Var = (d0) obj;
        kotlin.jvm.internal.l.g(d0Var, "<this>");
        return d0Var.d();
    }

    @Override // fk.AbstractC4955a
    public final Iterator<Element> c(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // fk.AbstractC4955a, p044bk.b
    public final Array deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return (Array) e(decoder);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58313b;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        d0 d0Var = (d0) obj;
        kotlin.jvm.internal.l.g(d0Var, "<this>");
        return d0Var.a();
    }

    @Override // fk.AbstractC4973p
    public final void i(Object obj, int i10, Object obj2) {
        kotlin.jvm.internal.l.g((d0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Array j();

    public abstract void k(ek.b bVar, Array array, int i10);

    @Override // fk.AbstractC4973p, p044bk.j
    public final void serialize(ek.d encoder, Array array) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        int iD = d(array);
        e0 e0Var = this.f58313b;
        ek.b bVarT = encoder.t(e0Var);
        k(bVarT, array, iD);
        bVarT.c(e0Var);
    }
}
