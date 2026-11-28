package p342qd;

import Bd.p;
import p164hd.InterfaceC5015i;
import p303od.n;
import p342qd.b;
import p342qd.g;
import p422ud.C;
import p459wd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<CFG extends b, T extends g<CFG, T>> extends f<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c.a f74284j = c.a.f74275a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f74285k = f.a(n.class);
    public static final int l = (((n.AUTO_DETECT_FIELDS.e() | n.AUTO_DETECT_GETTERS.e()) | n.AUTO_DETECT_IS_GETTERS.e()) | n.AUTO_DETECT_SETTERS.e()) | n.AUTO_DETECT_CREATORS.e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f74286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f74287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e.a f74288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f74289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f74290h;

    public g(a aVar, h hVar, C c10, p pVar, d dVar) {
        super(aVar, f74285k);
        this.f74286d = c10;
        this.f74287e = hVar;
        this.f74289g = pVar;
        this.f74288f = e.a.f74277c;
        this.f74290h = dVar;
    }

    @Override // p342qd.f
    public final InterfaceC5015i.d d(Class<?> cls) {
        this.f74290h.getClass();
        return f.f74281c;
    }

    public final c h(Class<?> cls) {
        this.f74290h.getClass();
        return f74284j;
    }

    public g(g<CFG, T> gVar, int i10) {
        super(gVar, i10);
        this.f74286d = gVar.f74286d;
        this.f74287e = gVar.f74287e;
        this.f74289g = gVar.f74289g;
        this.f74288f = gVar.f74288f;
        this.f74290h = gVar.f74290h;
    }
}
