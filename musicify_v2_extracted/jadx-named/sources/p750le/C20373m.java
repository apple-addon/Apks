package p750le;

import je.C19514d;
import ke.C19920a;
import ke.C19920a.b;
import ne.C20856m;

/* JADX INFO: renamed from: le.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20373m<A extends C19920a.b, L> {

    /* JADX INFO: renamed from: a */
    public final C20337K f66080a;

    /* JADX INFO: renamed from: b */
    public final C20338L f66081b;

    /* JADX INFO: renamed from: le.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends C19920a.b, L> {

        /* JADX INFO: renamed from: a */
        public InterfaceC20374n f66082a;

        /* JADX INFO: renamed from: b */
        public InterfaceC20374n f66083b;

        /* JADX INFO: renamed from: c */
        public C20366h f66084c;

        /* JADX INFO: renamed from: d */
        public C19514d[] f66085d;

        /* JADX INFO: renamed from: e */
        public int f66086e;

        /* JADX INFO: renamed from: a */
        public final C20373m<A, L> m26841a() {
            C20856m.m27420a("Must set register function", this.f66082a != null);
            C20856m.m27420a("Must set unregister function", this.f66083b != null);
            C20856m.m27420a("Must set holder", this.f66084c != null);
            C20366h.a aVar = this.f66084c.f66069c;
            C20856m.m27428i(aVar, "Key must not be null");
            return new C20373m<>(new C20337K(this, this.f66084c, this.f66085d, this.f66086e), new C20338L(this, aVar));
        }
    }

    public /* synthetic */ C20373m(C20337K c20337k, C20338L c20338l) {
        this.f66080a = c20337k;
        this.f66081b = c20338l;
    }
}
