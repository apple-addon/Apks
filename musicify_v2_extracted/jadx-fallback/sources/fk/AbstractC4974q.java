package fk;

import java.util.Collection;

/* JADX INFO: renamed from: fk.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4974q<E, C extends java.util.Collection<? extends E>, B> extends fk.AbstractC4973p<E, C, B> {
    @Override // fk.AbstractC4955a
    public final java.util.Iterator c(java.lang.Object r1) {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Iterator r0 = r1.iterator()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.size()
            return r0
    }
}
