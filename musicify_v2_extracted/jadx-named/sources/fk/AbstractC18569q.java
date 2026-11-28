package fk;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18569q<E, C extends Collection<? extends E>, B> extends AbstractC18567p<E, C, B> {
    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: c */
    public final Iterator mo24711c(Object obj) {
        Collection collection = (Collection) obj;
        C19981l.m26525g(collection, "<this>");
        return collection.iterator();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        Collection collection = (Collection) obj;
        C19981l.m26525g(collection, "<this>");
        return collection.size();
    }
}
