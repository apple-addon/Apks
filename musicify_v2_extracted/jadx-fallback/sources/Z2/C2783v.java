package Z2;

/* JADX INFO: renamed from: Z2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2783v {
    public static void a(android.widget.RemoteViews r2, int r3, p254m3.b r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L4b
            java.lang.String r0 = "setClipToOutline"
            r1 = 1
            r2.setBoolean(r3, r0, r1)
            boolean r0 = r4 instanceof m3.b.a
            if (r0 == 0) goto L1d
            m3.b$a r4 = (m3.b.a) r4
            float r4 = r4.f65078a
            r2.setViewOutlinePreferredRadius(r3, r4, r1)
            return
        L1d:
            boolean r0 = r4 instanceof m3.b.d
            if (r0 == 0) goto L2b
            m3.b$d r4 = (m3.b.d) r4
            r4.getClass()
            r4 = 0
            r2.setViewOutlinePreferredRadiusDimen(r3, r4)
            return
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Rounded corners should not be "
            r3.<init>(r0)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L4b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "setClipToOutline is only available on SDK 31 and higher"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static void b(android.widget.RemoteViews r2, int r3, p254m3.b r4) {
            boolean r0 = r4 instanceof m3.b.e
            r1 = 0
            if (r0 == 0) goto Lb
            r4 = -1073741824(0xffffffffc0000000, float:-2.0)
            r2.setViewLayoutHeight(r3, r4, r1)
            goto L3b
        Lb:
            boolean r0 = r4 instanceof p254m3.b.C0770b
            if (r0 == 0) goto L14
            r4 = 0
            r2.setViewLayoutHeight(r3, r4, r1)
            goto L3b
        L14:
            boolean r0 = r4 instanceof m3.b.a
            if (r0 == 0) goto L21
            m3.b$a r4 = (m3.b.a) r4
            float r4 = r4.f65078a
            r0 = 1
            r2.setViewLayoutHeight(r3, r4, r0)
            goto L3b
        L21:
            boolean r0 = r4 instanceof m3.b.d
            if (r0 == 0) goto L2e
            m3.b$d r4 = (m3.b.d) r4
            r4.getClass()
            r2.setViewLayoutHeightDimen(r3, r1)
            goto L3b
        L2e:
            m3.b$c r0 = m3.b.c.f65080a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 == 0) goto L3e
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.setViewLayoutHeight(r3, r4, r1)
        L3b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return
        L3e:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    public static void c(android.widget.RemoteViews r2, int r3, p254m3.b r4) {
            boolean r0 = r4 instanceof m3.b.e
            r1 = 0
            if (r0 == 0) goto Lb
            r4 = -1073741824(0xffffffffc0000000, float:-2.0)
            r2.setViewLayoutWidth(r3, r4, r1)
            goto L3b
        Lb:
            boolean r0 = r4 instanceof p254m3.b.C0770b
            if (r0 == 0) goto L14
            r4 = 0
            r2.setViewLayoutWidth(r3, r4, r1)
            goto L3b
        L14:
            boolean r0 = r4 instanceof m3.b.a
            if (r0 == 0) goto L21
            m3.b$a r4 = (m3.b.a) r4
            float r4 = r4.f65078a
            r0 = 1
            r2.setViewLayoutWidth(r3, r4, r0)
            goto L3b
        L21:
            boolean r0 = r4 instanceof m3.b.d
            if (r0 == 0) goto L2e
            m3.b$d r4 = (m3.b.d) r4
            r4.getClass()
            r2.setViewLayoutWidthDimen(r3, r1)
            goto L3b
        L2e:
            m3.b$c r0 = m3.b.c.f65080a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 == 0) goto L3e
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.setViewLayoutWidth(r3, r4, r1)
        L3b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return
        L3e:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
