package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zg.L f28448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.util.UUID> f28449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f28450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Zg.v f28452e;

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C(int r3) {
            r2 = this;
            Zg.L r3 = Zg.L.f28475a
            Zg.B r0 = Zg.B.f28447a
            java.lang.String r1 = "uuidGenerator"
            kotlin.jvm.internal.l.g(r0, r1)
            r2.<init>()
            r2.f28448a = r3
            r2.f28449b = r0
            java.lang.String r3 = r2.a()
            r2.f28450c = r3
            r3 = -1
            r2.f28451d = r3
            return
    }

    public final java.lang.String a() {
            r2 = this;
            oi.a<java.util.UUID> r2 = r2.f28449b
            java.lang.Object r2 = r2.invoke()
            java.util.UUID r2 = (java.util.UUID) r2
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "uuidGenerator().toString()"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "-"
            java.lang.String r1 = ""
            java.lang.String r2 = Gj.w.B(r2, r0, r1)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
