package p342qd;

import p342qd.b;
import p342qd.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<CFG extends p342qd.b, T extends p342qd.g<CFG, T>> extends p342qd.f<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final qd.c.a f74284j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f74285k = 0;
    public static final int l = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p422ud.C f74286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p459wd.h f74287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd.e.a f74288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bd.p f74289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p342qd.d f74290h;

    static {
            qd.c$a r0 = qd.c.a.f74275a
            p342qd.g.f74284j = r0
            java.lang.Class<od.n> r0 = p303od.n.class
            int r0 = p342qd.f.a(r0)
            p342qd.g.f74285k = r0
            od.n r0 = p303od.n.AUTO_DETECT_FIELDS
            int r0 = r0.e()
            od.n r1 = p303od.n.AUTO_DETECT_GETTERS
            int r1 = r1.e()
            r0 = r0 | r1
            od.n r1 = p303od.n.AUTO_DETECT_IS_GETTERS
            int r1 = r1.e()
            r0 = r0 | r1
            od.n r1 = p303od.n.AUTO_DETECT_SETTERS
            int r1 = r1.e()
            r0 = r0 | r1
            od.n r1 = p303od.n.AUTO_DETECT_CREATORS
            int r1 = r1.e()
            r0 = r0 | r1
            p342qd.g.l = r0
            return
    }

    public g(p342qd.a r2, p459wd.h r3, p422ud.C r4, Bd.p r5, p342qd.d r6) {
            r1 = this;
            int r0 = p342qd.g.f74285k
            r1.<init>(r2, r0)
            r1.f74286d = r4
            r1.f74287e = r3
            r1.f74289g = r5
            qd.e$a r2 = qd.e.a.f74277c
            r1.f74288f = r2
            r1.f74290h = r6
            return
    }

    public g(p342qd.g<CFG, T> r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            ud.C r2 = r1.f74286d
            r0.f74286d = r2
            wd.h r2 = r1.f74287e
            r0.f74287e = r2
            Bd.p r2 = r1.f74289g
            r0.f74289g = r2
            qd.e$a r2 = r1.f74288f
            r0.f74288f = r2
            qd.d r1 = r1.f74290h
            r0.f74290h = r1
            return
    }

    @Override // p342qd.f
    public final p164hd.InterfaceC5015i.d d(java.lang.Class<?> r1) {
            r0 = this;
            qd.d r0 = r0.f74290h
            r0.getClass()
            hd.i$d r0 = p342qd.f.f74281c
            return r0
    }

    public final p342qd.c h(java.lang.Class<?> r1) {
            r0 = this;
            qd.d r0 = r0.f74290h
            r0.getClass()
            qd.c$a r0 = p342qd.g.f74284j
            return r0
    }
}
