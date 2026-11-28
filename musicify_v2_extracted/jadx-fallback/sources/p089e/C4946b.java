package p089e;

/* JADX INFO: renamed from: e.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4946b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f56989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f56990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f56991d;

    public C4946b(android.window.BackEvent r4) {
            r3 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r4, r0)
            float r0 = p089e.C4945a.c(r4)
            float r1 = p089e.C4945a.d(r4)
            float r2 = p089e.C4945a.a(r4)
            int r4 = p089e.C4945a.b(r4)
            r3.<init>()
            r3.f56988a = r0
            r3.f56989b = r1
            r3.f56990c = r2
            r3.f56991d = r4
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BackEventCompat{touchX="
            r0.<init>(r1)
            float r1 = r2.f56988a
            r0.append(r1)
            java.lang.String r1 = ", touchY="
            r0.append(r1)
            float r1 = r2.f56989b
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            float r1 = r2.f56990c
            r0.append(r1)
            java.lang.String r1 = ", swipeEdge="
            r0.append(r1)
            int r2 = r2.f56991d
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
