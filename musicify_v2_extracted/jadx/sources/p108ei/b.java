package p108ei;

import ei.e.a;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<B extends e.a, E extends B> implements e.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<e.a, E> f57335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.b<?> f57336b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [ei.e$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [oi.l<? super ei.e$a, ? extends E extends B>, oi.l<ei.e$a, E extends B>] */
    public b(e.b<B> baseKey, l<? super e.a, ? extends E> lVar) {
        kotlin.jvm.internal.l.g(baseKey, "baseKey");
        this.f57335a = lVar;
        this.f57336b = baseKey instanceof b ? (e.b<B>) ((b) baseKey).f57336b : baseKey;
    }
}
