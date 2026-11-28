package p302oc;

import O1.p;
import O1.q;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import p114f3.b;
import p236l3.f;
import p254m3.a;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f67356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f67357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f67358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f67359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f67360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f67361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f67362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f67363h;

    static {
        b bVar = a.f67303a;
        a aVar = bVar.f57863t;
        q.k(17);
        a aVar2 = bVar.f57849e;
        f67356a = new f(aVar2, new p(q.k(17)), new p236l3.b(BR.sidePadding), null, 120);
        a aVar3 = bVar.f57863t;
        f67357b = new f(aVar3, new p(q.k(17)), new p236l3.b(500), null, 120);
        f67358c = new f(aVar3, new p(q.k(15)), new p236l3.b(500), null, 120);
        f67359d = new f(aVar2, new p(q.k(15)), new p236l3.b(BR.sidePadding), null, 120);
        f67360e = new f(aVar3, new p(q.k(13)), new p236l3.b(500), null, 120);
        q.k(13);
        f67361f = new f(aVar3, new p(q.k(12)), new p236l3.b(500), null, 120);
        f67362g = new f(aVar2, new p(q.k(12)), new p236l3.b(BR.sidePadding), null, 120);
        f67363h = new f(aVar2, new p(q.k(11)), new p236l3.b(500), new p236l3.c(4), 104);
        new LinkedHashMap();
    }

    public static f a(f style, a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(style, "style");
        interfaceC6988n.P(-386611229);
        int i11 = (i10 & 4) == 0 ? 3 : 4;
        p pVar = style.f63418b;
        f fVar = new f(aVar, new p(q.p(4294967296L, p.c(pVar != null ? q.p(4294967296L, p.c(pVar.f14410a)) : q.k(15)))), style.f63419c, new p236l3.c(i11), 104);
        interfaceC6988n.J();
        return fVar;
    }
}
