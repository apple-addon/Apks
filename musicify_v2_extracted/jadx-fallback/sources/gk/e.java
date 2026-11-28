package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f58904a;

    public e() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f58904a = r0
            return
    }

    public final void a(gk.l r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f58904a
            r1.add(r2)
            return
    }

    public final gk.C5006d b() {
            r1 = this;
            gk.d r0 = new gk.d
            java.util.ArrayList r1 = r1.f58904a
            r0.<init>(r1)
            return r0
    }
}
