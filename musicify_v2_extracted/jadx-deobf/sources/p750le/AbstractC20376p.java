package p750le;

import je.C19514d;
import ke.C19920a;
import ke.C19920a.b;
import ne.C20856m;

/* JADX INFO: renamed from: le.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20376p<A extends C19920a.b, ResultT> {

    /* JADX INFO: renamed from: a */
    public final C19514d[] f66087a;

    /* JADX INFO: renamed from: b */
    public final boolean f66088b;

    /* JADX INFO: renamed from: c */
    public final int f66089c;

    /* JADX INFO: renamed from: le.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends C19920a.b, ResultT> {

        /* JADX INFO: renamed from: a */
        public InterfaceC20374n f66090a;

        /* JADX INFO: renamed from: b */
        public boolean f66091b;

        /* JADX INFO: renamed from: c */
        public C19514d[] f66092c;

        /* JADX INFO: renamed from: d */
        public int f66093d;

        /* JADX INFO: renamed from: a */
        public final C20342P m26843a() {
            C20856m.m27420a("execute parameter required", this.f66090a != null);
            return new C20342P(this, this.f66092c, this.f66091b, this.f66093d);
        }
    }

    public AbstractC20376p(C19514d[] c19514dArr, boolean z10, int i10) {
        this.f66087a = c19514dArr;
        boolean z11 = false;
        if (c19514dArr != null && z10) {
            z11 = true;
        }
        this.f66088b = z11;
        this.f66089c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static <A extends C19920a.b, ResultT> a<A, ResultT> m26842a() {
        a<A, ResultT> aVar = new a<>();
        aVar.f66091b = true;
        aVar.f66093d = 0;
        return aVar;
    }
}
