package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements K2.d0<p049c3.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p049c3.l f36559a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p049c3.f f36560b = null;

    static {
            c3.l r0 = new c3.l
            r0.<init>()
            p049c3.l.f36559a = r0
            c3.f r0 = p049c3.f.u()
            java.lang.String r1 = "getDefaultInstance(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            p049c3.l.f36560b = r0
            return
    }

    @Override // K2.d0
    public final kotlin.Unit a(java.lang.Object r2, K2.o0 r3) {
            r1 = this;
            c3.f r2 = (p049c3.f) r2
            r2.getClass()
            r1 = 0
            int r1 = r2.e(r1)
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 <= r0) goto L11
            r1 = r0
        L11:
            androidx.glance.appwidget.protobuf.l$d r0 = new androidx.glance.appwidget.protobuf.l$d
            r0.<init>(r3, r1)
            r2.b(r0)
            int r1 = r0.f31340f
            if (r1 <= 0) goto L20
            r0.I()
        L20:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // K2.d0
    public final p049c3.f b() {
            r0 = this;
            c3.f r0 = p049c3.l.f36560b
            return r0
    }

    @Override // K2.d0
    public final java.lang.Object c(java.io.FileInputStream r2) throws K2.C1574b {
            r1 = this;
            c3.f r1 = p049c3.f.x(r2)     // Catch: androidx.glance.appwidget.protobuf.A -> L5
            return r1
        L5:
            r1 = move-exception
            K2.b r2 = new K2.b
            java.lang.String r0 = "Cannot read proto."
            r2.<init>(r0, r1)
            throw r2
    }
}
