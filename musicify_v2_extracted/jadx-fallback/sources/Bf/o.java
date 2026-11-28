package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bf.j f1416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.RectF f1417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Path f1418e;

    public o() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f1414a = r0
            r1.f1415b = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f1417d = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r1.f1418e = r0
            return
    }

    public abstract void a(com.google.android.material.navigation.NavigationView r1);

    public abstract boolean b();

    public final void c() {
            r6 = this;
            android.graphics.RectF r3 = r6.f1417d
            float r0 = r3.left
            float r1 = r3.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L20
            float r0 = r3.top
            float r1 = r3.bottom
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L20
            Bf.j r1 = r6.f1416c
            if (r1 == 0) goto L20
            Bf.k r0 = Bf.k.a.f1381a
            android.graphics.Path r5 = r6.f1418e
            r4 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.a(r1, r2, r3, r4, r5)
        L20:
            return
    }
}
