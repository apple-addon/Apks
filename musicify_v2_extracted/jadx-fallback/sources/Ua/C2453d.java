package Ua;

/* JADX INFO: renamed from: Ua.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2453d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.ArrayList f22426a = null;

    static {
            r0 = 0
            r1 = 11
            ui.f r0 = p425ui.j.n(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L16:
            r2 = r0
            ui.e r2 = (p425ui.e) r2
            boolean r2 = r2.f76981c
            if (r2 == 0) goto L43
            r2 = r0
            bi.D r2 = (p042bi.D) r2
            r2.a()
            si.c$a r2 = p387si.c.f75702a
            r2.getClass()
            si.a r2 = p387si.c.f75703b
            java.util.Random r2 = r2.d()
            float r2 = r2.nextFloat()
            r3 = 2
            float r3 = (float) r3
            float r2 = r2 * r3
            r3 = 1
            float r3 = (float) r3
            float r2 = r2 - r3
            r3 = 6
            float r3 = (float) r3
            float r2 = r2 * r3
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.add(r2)
            goto L16
        L43:
            Ua.C2453d.f22426a = r1
            return
    }
}
