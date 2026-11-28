package p625ei;

import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e.a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ei.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18307b<B extends InterfaceC18310e.a, E extends B> implements InterfaceC18310e.b<E> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC18310e.a, E> f58856a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e.b<?> f58857b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [ei.e$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [oi.l<? super ei.e$a, ? extends E extends B>, oi.l<ei.e$a, E extends B>] */
    public AbstractC18307b(InterfaceC18310e.b<B> baseKey, InterfaceC21233l<? super InterfaceC18310e.a, ? extends E> interfaceC21233l) {
        C19981l.m26525g(baseKey, "baseKey");
        this.f58856a = interfaceC21233l;
        this.f58857b = baseKey instanceof AbstractC18307b ? (InterfaceC18310e.b<B>) ((AbstractC18307b) baseKey).f58857b : baseKey;
    }
}
