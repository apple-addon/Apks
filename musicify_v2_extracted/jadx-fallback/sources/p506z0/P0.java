package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.O0 f85909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f85910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.t1<T> f85911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f85913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f85914f;

    public P0(p506z0.O0 r1, java.lang.Object r2, boolean r3, p506z0.t1 r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f85909a = r1
            r0.f85910b = r3
            r0.f85911c = r4
            r0.f85912d = r5
            r0.f85913e = r2
            r1 = 1
            r0.f85914f = r1
            return
    }

    public final T a() {
            r1 = this;
            boolean r0 = r1.f85910b
            if (r0 == 0) goto L6
            r1 = 0
            return r1
        L6:
            T r1 = r1.f85913e
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.String r1 = "Unexpected form of a provided value"
            p506z0.C7003v.b(r1)
            ai.h r1 = new ai.h
            r1.<init>()
            throw r1
    }
}
