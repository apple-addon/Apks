package I;

import I.AbstractC1262s;
import kotlin.Unit;

/* JADX INFO: renamed from: I.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1247k<T, V extends AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0<T, V> f6780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f6781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<Unit> f6783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f6784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f6785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6787h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.C0 f6788i = C4.f.h(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public C1247k(Object obj, S0 s10, AbstractC1262s abstractC1262s, long j10, Object obj2, long j11, p308oi.a aVar) {
        this.f6780a = s10;
        this.f6781b = obj2;
        this.f6782c = j11;
        this.f6783d = aVar;
        this.f6784e = C4.f.h(obj);
        this.f6785f = (V) Gj.r.e(abstractC1262s);
        this.f6786g = j10;
    }

    public final void a() {
        this.f6788i.setValue(Boolean.FALSE);
        this.f6783d.invoke();
    }
}
