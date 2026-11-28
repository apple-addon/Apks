package p410u0;

import C4.f;
import G5.d;
import K.Q0;
import Nj.G;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.InterfaceC7000t0;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f76378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC7000t0 f76379b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C7012z0 f76384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C7012z0 f76385h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f76380c = f.f(new d(this, 11));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f76381d = f.h(Boolean.FALSE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C7012z0 f76382e = new C7012z0(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C7012z0 f76383f = new C7012z0(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Q0 f76386i = new Q0();

    public m(G g10, InterfaceC7000t0 interfaceC7000t0, float f10, float f11) {
        this.f76378a = g10;
        this.f76379b = interfaceC7000t0;
        this.f76384g = new C7012z0(f11);
        this.f76385h = new C7012z0(f10);
    }

    public final float a() {
        return ((Number) this.f76380c.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        return ((Boolean) this.f76381d.getValue()).booleanValue();
    }
}
