package p898ud;

import p035Bd.C0358g;
import p674hd.AbstractC18925G;
import p674hd.C18930L;
import p798od.C21200r;

/* JADX INFO: renamed from: ud.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23507v {

    /* JADX INFO: renamed from: f */
    public static final C23507v f78580f = new C23507v(C21200r.f69076e, Object.class, null, false, null);

    /* JADX INFO: renamed from: a */
    public final C21200r f78581a;

    /* JADX INFO: renamed from: b */
    public final Class<? extends AbstractC18925G<?>> f78582b;

    /* JADX INFO: renamed from: c */
    public final Class<Object> f78583c;

    /* JADX INFO: renamed from: d */
    public final Class<?> f78584d;

    /* JADX INFO: renamed from: e */
    public final boolean f78585e;

    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Class<java.lang.Object>, code=java.lang.Class, for r5v0, types: [java.lang.Class<java.lang.Object>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23507v(C21200r c21200r, Class<?> cls, Class<? extends AbstractC18925G<?>> cls2, boolean z10, Class cls3) {
        this.f78581a = c21200r;
        this.f78584d = cls;
        this.f78582b = cls2;
        this.f78585e = z10;
        this.f78583c = cls3 == null ? C18930L.class : cls3;
    }

    public final String toString() {
        return "ObjectIdInfo: propName=" + this.f78581a + ", scope=" + C0358g.m591o(this.f78584d) + ", generatorType=" + C0358g.m591o(this.f78582b) + ", alwaysAsId=" + this.f78585e;
    }
}
