package p353r3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f74673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f74674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f74675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f74676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p353r3.a f74677e;

    public b(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "initialState"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            r1.f74673a = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f74674b = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f74675c = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f74676d = r2
            r3.a r2 = new r3.a
            r2.<init>(r1)
            r1.f74677e = r2
            return
    }

    public final <T> void a(java.lang.String r2, T r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r0 = r1.f74673a
            r0.put(r2, r3)
            java.util.LinkedHashMap r0 = r1.f74675c
            java.lang.Object r0 = r0.get(r2)
            Qj.j0 r0 = (Qj.j0) r0
            if (r0 == 0) goto L17
            r0.setValue(r3)
        L17:
            java.util.LinkedHashMap r1 = r1.f74676d
            java.lang.Object r1 = r1.get(r2)
            Qj.j0 r1 = (Qj.j0) r1
            if (r1 == 0) goto L24
            r1.setValue(r3)
        L24:
            return
    }
}
