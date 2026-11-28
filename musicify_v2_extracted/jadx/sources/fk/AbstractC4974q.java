package fk;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: fk.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4974q<E, C extends Collection<? extends E>, B> extends AbstractC4973p<E, C, B> {
    @Override // fk.AbstractC4955a
    public final Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        kotlin.jvm.internal.l.g(collection, "<this>");
        return collection.iterator();
    }

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        Collection collection = (Collection) obj;
        kotlin.jvm.internal.l.g(collection, "<this>");
        return collection.size();
    }
}
