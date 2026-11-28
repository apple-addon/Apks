package hk;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Fj.i<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f59271a;

    public F(Iterator it) {
        this.f59271a = it;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Iterator<java.lang.Object>] */
    @Override // Fj.i
    public final Iterator<Object> iterator() {
        return this.f59271a;
    }
}
