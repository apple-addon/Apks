package p108ei;

import ei.e.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<B extends ei.e.a, E extends B> implements ei.e.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<ei.e.a, E> f57335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ei.e.b<?> f57336b;

    public b(ei.e.b<B> r2, p308oi.l<? super ei.e.a, ? extends E> r3) {
            r1 = this;
            java.lang.String r0 = "baseKey"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f57335a = r3
            boolean r3 = r2 instanceof p108ei.b
            if (r3 == 0) goto L12
            ei.b r2 = (p108ei.b) r2
            ei.e$b<?> r2 = r2.f57336b
        L12:
            r1.f57336b = r2
            return
    }
}
