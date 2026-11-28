package p418u8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p418u8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f76501a;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f76501a = r0
            return
    }

    @Override // p418u8.b
    public final p418u8.a a(p418u8.a.EnumC0835a r2) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f76501a     // Catch: java.lang.Throwable -> L10
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L10
            u8.a r2 = (p418u8.a) r2     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r2
        L10:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }
}
