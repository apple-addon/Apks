package p268mh;

/* JADX INFO: renamed from: mh.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5510g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C0 f65554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f65555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C7012z0 f65556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.WindowId f65557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet f65558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f65559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65560g;

    public C5510g() {
            r3 = this;
            r3.<init>()
            U0.c r0 = new U0.c
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r3.f65554a = r0
            U0.f r0 = new U0.f
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r3.f65555b = r0
            z0.z0 r0 = new z0.z0
            r1 = 0
            r0.<init>(r1)
            r3.f65556c = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.f65558e = r0
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r3.f65559f = r0
            return
    }

    public final Y0.e a() {
            r0 = this;
            z0.C0 r0 = r0.f65559f
            java.lang.Object r0 = r0.getValue()
            Y0.e r0 = (Y0.e) r0
            return r0
    }

    public final long b() {
            r2 = this;
            z0.C0 r2 = r2.f65554a
            java.lang.Object r2 = r2.getValue()
            U0.c r2 = (U0.c) r2
            long r0 = r2.f21743a
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HazeArea("
            r0.<init>(r1)
            long r1 = r5.b()
            java.lang.String r1 = U0.c.h(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "positionOnScreen="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ", "
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            z0.C0 r2 = r5.f65555b
            java.lang.Object r2 = r2.getValue()
            U0.f r2 = (U0.f) r2
            long r2 = r2.f21757a
            java.lang.String r2 = U0.f.g(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "size="
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = r3.toString()
            r0.append(r2)
            z0.z0 r2 = r5.f65556c
            float r2 = r2.a()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "zIndex="
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = r3.toString()
            r0.append(r2)
            Y0.e r2 = r5.a()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "contentLayer="
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.append(r1)
            boolean r5 = r5.f65560g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "contentDrawing="
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
