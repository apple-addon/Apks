package p506z0;

import p020ai.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0 f85909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f85910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t1<T> f85911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f85913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f85914f = true;

    /* JADX WARN: Multi-variable type inference failed */
    public P0(O0 o10, Object obj, boolean z10, t1 t1Var, boolean z11) {
        this.f85909a = o10;
        this.f85910b = z10;
        this.f85911c = t1Var;
        this.f85912d = z11;
        this.f85913e = obj;
    }

    public final T a() {
        if (this.f85910b) {
            return null;
        }
        T t9 = this.f85913e;
        if (t9 != null) {
            return t9;
        }
        C7003v.b("Unexpected form of a provided value");
        throw new h();
    }
}
