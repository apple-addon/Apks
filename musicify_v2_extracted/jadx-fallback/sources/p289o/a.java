package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f66242a;

    public static p289o.a a(android.content.Context r1) {
            o.a r0 = new o.a
            r0.<init>()
            r0.f66242a = r1
            return r0
    }

    public final int b() {
            r3 = this;
            android.content.Context r3 = r3.f66242a
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r0 = r3.screenWidthDp
            int r1 = r3.screenHeightDp
            int r3 = r3.smallestScreenWidthDp
            r2 = 600(0x258, float:8.41E-43)
            if (r3 > r2) goto L3e
            if (r0 > r2) goto L3e
            r3 = 720(0x2d0, float:1.009E-42)
            r2 = 960(0x3c0, float:1.345E-42)
            if (r0 <= r2) goto L1e
            if (r1 > r3) goto L3e
        L1e:
            if (r0 <= r3) goto L23
            if (r1 <= r2) goto L23
            goto L3e
        L23:
            r3 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r3) goto L3c
            r3 = 480(0x1e0, float:6.73E-43)
            r2 = 640(0x280, float:8.97E-43)
            if (r0 <= r2) goto L2f
            if (r1 > r3) goto L3c
        L2f:
            if (r0 <= r3) goto L34
            if (r1 <= r2) goto L34
            goto L3c
        L34:
            r3 = 360(0x168, float:5.04E-43)
            if (r0 < r3) goto L3a
            r3 = 3
            return r3
        L3a:
            r3 = 2
            return r3
        L3c:
            r3 = 4
            return r3
        L3e:
            r3 = 5
            return r3
    }

    public final int c() {
            r5 = this;
            int[] r0 = p191j.a.f59944a
            android.content.Context r1 = r5.f66242a
            r2 = 0
            r3 = 2130968586(0x7f04000a, float:1.754583E38)
            r4 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0, r3, r4)
            r2 = 13
            int r2 = r0.getLayoutDimension(r2, r4)
            android.content.res.Resources r1 = r1.getResources()
            android.content.Context r5 = r5.f66242a
            android.content.res.Resources r5 = r5.getResources()
            r3 = 2131034112(0x7f050000, float:1.7678732E38)
            boolean r5 = r5.getBoolean(r3)
            if (r5 != 0) goto L30
            r5 = 2131165193(0x7f070009, float:1.7944596E38)
            int r5 = r1.getDimensionPixelSize(r5)
            int r2 = java.lang.Math.min(r2, r5)
        L30:
            r0.recycle()
            return r2
    }
}
