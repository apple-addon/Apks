package I;

import I.AbstractC1262s;
import p506z0.D1;

/* JADX INFO: renamed from: I.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1253n<T, V extends AbstractC1262s> implements D1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0<T, V> f6802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6807f;

    public /* synthetic */ C1253n(S0 s10, Object obj, AbstractC1262s abstractC1262s, int i10) {
        this(s10, obj, (i10 & 4) != 0 ? null : abstractC1262s, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final T d() {
        return this.f6802a.b().invoke(this.f6804c);
    }

    @Override // p506z0.D1
    public final T getValue() {
        return this.f6803b.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f6803b.getValue() + ", velocity=" + d() + ", isRunning=" + this.f6807f + ", lastFrameTimeNanos=" + this.f6805d + ", finishedTimeNanos=" + this.f6806e + ')';
    }

    public C1253n(S0<T, V> s10, T t9, V v9, long j10, long j11, boolean z10) {
        V vInvoke;
        this.f6802a = s10;
        this.f6803b = C4.f.h(t9);
        if (v9 != null) {
            vInvoke = (V) Gj.r.e(v9);
        } else {
            vInvoke = s10.a().invoke(t9);
            vInvoke.d();
        }
        this.f6804c = vInvoke;
        this.f6805d = j10;
        this.f6806e = j11;
        this.f6807f = z10;
    }
}
