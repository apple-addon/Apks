package dk;

import fk.C18583x;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: dk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18179g implements Iterator<String>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f58484a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18583x f58485b;

    public C18179g(C18583x c18583x) {
        this.f58485b = c18583x;
        this.f58484a = c18583x.f59849c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58484a > 0;
    }

    @Override // java.util.Iterator
    public final String next() {
        C18583x c18583x = this.f58485b;
        int i10 = this.f58484a;
        this.f58484a = i10 - 1;
        return c18583x.f59851e[c18583x.f59849c - i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
