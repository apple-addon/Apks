package p607dh;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: dh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18157c<E> implements Iterator<E>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator<E> f58395a;

    /* JADX WARN: Multi-variable type inference failed */
    public C18157c(Iterator<? extends E> delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f58395a = delegate;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58395a.hasNext();
    }

    @Override // java.util.Iterator
    public final E next() {
        return this.f58395a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
