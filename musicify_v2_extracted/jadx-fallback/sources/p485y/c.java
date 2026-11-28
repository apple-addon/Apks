package p485y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p485y.c f84178b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet<java.lang.Class<? extends androidx.car.app.model.CarSpan>> f84179a;

    static {
            y.c r0 = new y.c
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.<init>(r1)
            y.c r0 = new y.c
            java.lang.Class<androidx.car.app.model.CarIconSpan> r1 = androidx.car.app.model.CarIconSpan.class
            java.lang.Class<androidx.car.app.model.ClickableSpan> r2 = androidx.car.app.model.ClickableSpan.class
            java.lang.Class<androidx.car.app.model.DistanceSpan> r3 = androidx.car.app.model.DistanceSpan.class
            java.lang.Class<androidx.car.app.model.DurationSpan> r4 = androidx.car.app.model.DurationSpan.class
            java.lang.Class<androidx.car.app.model.ForegroundCarColorSpan> r5 = androidx.car.app.model.ForegroundCarColorSpan.class
            java.lang.Class[] r6 = new java.lang.Class[]{r1, r2, r3, r4, r5}
            java.util.List r6 = java.util.Arrays.asList(r6)
            r0.<init>(r6)
            y.c r0 = new y.c
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3, r4}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            y.c r0 = new y.c
            java.lang.Class[] r2 = new java.lang.Class[]{r5}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            y.c r0 = new y.c
            java.lang.Class[] r2 = new java.lang.Class[]{r3, r4}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            p485y.c.f84178b = r0
            y.c r0 = new y.c
            java.lang.Class[] r2 = new java.lang.Class[]{r3, r4, r1}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            y.c r0 = new y.c
            java.lang.Class[] r2 = new java.lang.Class[]{r3, r4, r5}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            y.c r0 = new y.c
            java.lang.Class[] r1 = new java.lang.Class[]{r3, r4, r5, r1}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            return
    }

    public c(java.util.List<java.lang.Class<? extends androidx.car.app.model.CarSpan>> r2) {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r2)
            r1.f84179a = r0
            return
    }

    public final void a(java.util.List<androidx.car.app.model.CarText.SpanWrapper> r3) {
            r2 = this;
            java.util.Iterator r3 = r3.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r3.next()
            androidx.car.app.model.CarText$SpanWrapper r0 = (androidx.car.app.model.CarText.SpanWrapper) r0
            androidx.car.app.model.CarSpan r0 = r0.getCarSpan()
            java.lang.Class r0 = r0.getClass()
            java.util.HashSet<java.lang.Class<? extends androidx.car.app.model.CarSpan>> r1 = r2.f84179a
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L21
            goto L4
        L21:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r0.getSimpleName()
            java.lang.String r0 = "CarSpan type is not allowed: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
        L31:
            return
    }
}
