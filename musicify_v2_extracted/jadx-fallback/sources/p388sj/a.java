package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Fi.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f75705b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.i f75706a;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<sj.a> r1 = p388sj.a.class
            java.lang.String r2 = "annotations"
            java.lang.String r3 = "getAnnotations()Ljava/util/List;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            p388sj.a.f75705b = r1
            return
    }

    public a(p408tj.c r2, p308oi.a r3) {
            r1 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f75706a = r0
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r1) {
            r0 = this;
            boolean r0 = Fi.g.b.b(r0, r1)
            return r0
    }

    @Override // Fi.g
    public boolean isEmpty() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p388sj.a.f75705b
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f75706a
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            return r2
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p388sj.a.f75705b
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f75706a
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
            return r2
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r1) {
            r0 = this;
            Fi.b r0 = Fi.g.b.a(r0, r1)
            return r0
    }
}
