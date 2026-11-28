package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L4.h[] f76813b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.annotation.Annotation[] f76814c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.a f76815a;

    static {
            r0 = 0
            L4.h[] r1 = new L4.h[r0]
            p422ud.q.f76813b = r1
            java.lang.annotation.Annotation[] r0 = new java.lang.annotation.Annotation[r0]
            p422ud.q.f76814c = r0
            return
    }

    public q(p303od.a r1) {
            r0 = this;
            r0.<init>()
            r0.f76815a = r1
            return
    }

    public final p422ud.m a(p422ud.m r5, java.lang.annotation.Annotation[] r6) {
            r4 = this;
            int r0 = r6.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L19
            r2 = r6[r1]
            ud.m r5 = r5.a(r2)
            od.a r3 = r4.f76815a
            boolean r3 = r3.X(r2)
            if (r3 == 0) goto L16
            ud.m r5 = r4.d(r5, r2)
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            return r5
    }

    public final p422ud.m b(java.lang.annotation.Annotation[] r6) {
            r5 = this;
            ud.m$a r0 = ud.m.a.f76788b
            int r1 = r6.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L1b
            r3 = r6[r2]
            ud.m r0 = r0.a(r3)
            od.a r4 = r5.f76815a
            boolean r4 = r4.X(r3)
            if (r4 == 0) goto L18
            ud.m r0 = r5.d(r0, r3)
        L18:
            int r2 = r2 + 1
            goto L4
        L1b:
            return r0
    }

    public final p422ud.m c(p422ud.m r10, java.lang.annotation.Annotation[] r11) {
            r9 = this;
            int r0 = r11.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L4a
            r3 = r11[r2]
            boolean r4 = r10.d(r3)
            if (r4 != 0) goto L47
            ud.m r10 = r10.a(r3)
            od.a r4 = r9.f76815a
            boolean r5 = r4.X(r3)
            if (r5 == 0) goto L47
            java.lang.Class r3 = r3.annotationType()
            java.lang.annotation.Annotation[] r3 = Bd.g.g(r3)
            int r5 = r3.length
            r6 = r1
        L23:
            if (r6 >= r5) goto L47
            r7 = r3[r6]
            boolean r8 = r7 instanceof java.lang.annotation.Target
            if (r8 != 0) goto L44
            boolean r8 = r7 instanceof java.lang.annotation.Retention
            if (r8 == 0) goto L30
            goto L44
        L30:
            boolean r8 = r10.d(r7)
            if (r8 != 0) goto L44
            ud.m r10 = r10.a(r7)
            boolean r8 = r4.X(r7)
            if (r8 == 0) goto L44
            ud.m r10 = r9.d(r10, r7)
        L44:
            int r6 = r6 + 1
            goto L23
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            return r10
    }

    public final p422ud.m d(p422ud.m r5, java.lang.annotation.Annotation r6) {
            r4 = this;
            java.lang.Class r6 = r6.annotationType()
            java.lang.annotation.Annotation[] r6 = Bd.g.g(r6)
            int r0 = r6.length
            r1 = 0
        La:
            if (r1 >= r0) goto L35
            r2 = r6[r1]
            boolean r3 = r2 instanceof java.lang.annotation.Target
            if (r3 != 0) goto L32
            boolean r3 = r2 instanceof java.lang.annotation.Retention
            if (r3 == 0) goto L17
            goto L32
        L17:
            od.a r3 = r4.f76815a
            boolean r3 = r3.X(r2)
            if (r3 == 0) goto L2e
            boolean r3 = r5.d(r2)
            if (r3 != 0) goto L32
            ud.m r5 = r5.a(r2)
            ud.m r5 = r4.d(r5, r2)
            goto L32
        L2e:
            ud.m r5 = r5.a(r2)
        L32:
            int r1 = r1 + 1
            goto La
        L35:
            return r5
    }
}
