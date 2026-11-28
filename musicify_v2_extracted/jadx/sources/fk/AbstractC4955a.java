package fk;

import java.util.Iterator;

/* JADX INFO: renamed from: fk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4955a<Element, Collection, Builder> implements p044bk.c<Collection> {
    public abstract Builder a();

    public abstract int b(Builder builder);

    public abstract Iterator<Element> c(Collection collection);

    public abstract int d(Collection collection);

    @Override // p044bk.b
    public Collection deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return (Collection) e(decoder);
    }

    public final Object e(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        Builder builderA = a();
        int iB = b(builderA);
        ek.a aVarE = decoder.e(getDescriptor());
        while (true) {
            int iV0 = aVarE.v0(getDescriptor());
            if (iV0 == -1) {
                aVarE.c(getDescriptor());
                return h(builderA);
            }
            f(aVarE, iV0 + iB, builderA);
        }
    }

    public abstract void f(ek.a aVar, int i10, Object obj);

    public abstract Builder g(Collection collection);

    public abstract Collection h(Builder builder);
}
