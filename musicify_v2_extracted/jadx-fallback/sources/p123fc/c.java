package p123fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f58083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<java.lang.String> f58084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f58085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f58086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f58087e;

    public c(android.content.Context r2, java.util.List<java.lang.String> r3) {
            r1 = this;
            java.lang.String r0 = "incomingColors"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f58083a = r2
            r1.f58084b = r3
            android.content.res.Resources r3 = r2.getResources()
            r0 = 2131165289(0x7f070069, float:1.794479E38)
            float r3 = r3.getDimension(r0)
            r1.f58085c = r3
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165560(0x7f070178, float:1.794534E38)
            float r2 = r2.getDimension(r0)
            r1.f58086d = r2
            float r2 = r2 - r3
            r3 = 2
            float r3 = (float) r3
            float r2 = r2 / r3
            r1.f58087e = r2
            return
    }
}
