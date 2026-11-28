package p084Di;

import bi.C10087z;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.Collection;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.C0428s;
import p067D1.C0767v;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p129G.C1477b;
import p148Gi.InterfaceC1705b;
import p168Hi.C1990N;
import p168Hi.C2025q;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Di.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0884g implements InterfaceC1705b {

    /* JADX INFO: renamed from: g */
    public static final C18167f f2926g;

    /* JADX INFO: renamed from: h */
    public static final C18163b f2927h;

    /* JADX INFO: renamed from: a */
    public final C1990N f2928a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC1108D, InterfaceC1150k> f2929b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23366i f2930c;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f2924e = {C19965G.f64588a.mo26499g(new C19993x(C0884g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d */
    public static final a f2923d = new a();

    /* JADX INFO: renamed from: f */
    public static final C18164c f2925f = C0428s.f1476l;

    /* JADX INFO: renamed from: Di.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        C18165d c18165d = C0428s.a.f1512c;
        f2926g = c18165d.m24177f();
        C18164c c18164cM24178g = c18165d.m24178g();
        f2927h = new C18163b(c18164cM24178g.m24169b(), c18164cM24178g.f58406a.m24177f());
    }

    public C0884g() {
        throw null;
    }

    public C0884g(C23360c c23360c, C1990N c1990n) {
        C0883f c0883f = C0883f.f2922a;
        this.f2928a = c1990n;
        this.f2929b = c0883f;
        this.f2930c = new C23360c.h(c23360c, new C0882e(this, c23360c));
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: a */
    public final boolean mo1213a(C18164c packageFqName, C18167f name) {
        C19981l.m26525g(packageFqName, "packageFqName");
        C19981l.m26525g(name, "name");
        return name.equals(f2926g) && packageFqName.equals(f2925f);
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: b */
    public final Collection<InterfaceC1138e> mo1214b(C18164c packageFqName) {
        C19981l.m26525g(packageFqName, "packageFqName");
        if (!packageFqName.equals(f2925f)) {
            return C10087z.f36821a;
        }
        return C1477b.m2539m((C2025q) C0767v.m1395f(this.f2930c, f2924e[0]));
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: c */
    public final InterfaceC1138e mo1215c(C18163b classId) {
        C19981l.m26525g(classId, "classId");
        if (!classId.equals(f2927h)) {
            return null;
        }
        return (C2025q) C0767v.m1395f(this.f2930c, f2924e[0]);
    }
}
