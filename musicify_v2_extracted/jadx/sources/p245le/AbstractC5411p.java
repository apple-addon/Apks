package p245le;

import ke.a.b;
import p206je.C5157d;
import p283ne.C5538m;

/* JADX INFO: renamed from: le.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5411p<A extends ke.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5157d[] f64443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f64444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64445c;

    /* JADX INFO: renamed from: le.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends ke.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC5409n f64446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C5157d[] f64448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f64449d;

        public final P a() {
            C5538m.a("execute parameter required", this.f64446a != null);
            return new P(this, this.f64448c, this.f64447b, this.f64449d);
        }
    }

    public AbstractC5411p(C5157d[] c5157dArr, boolean z10, int i10) {
        this.f64443a = c5157dArr;
        boolean z11 = false;
        if (c5157dArr != null && z10) {
            z11 = true;
        }
        this.f64444b = z11;
        this.f64445c = i10;
    }

    public static <A extends ke.a.b, ResultT> a<A, ResultT> a() {
        a<A, ResultT> aVar = new a<>();
        aVar.f64447b = true;
        aVar.f64449d = 0;
        return aVar;
    }
}
