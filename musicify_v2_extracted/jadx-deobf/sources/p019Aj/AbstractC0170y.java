package p019Aj;

import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p333Pi.C4672e;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Aj.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0170y implements InterfaceC0151f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<AbstractC0422m, AbstractC23607z> f540a;

    /* JADX INFO: renamed from: b */
    public final String f541b;

    /* JADX INFO: renamed from: Aj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0170y {

        /* JADX INFO: renamed from: c */
        public static final a f542c = new a("Boolean", C0169x.f539a);
    }

    /* JADX INFO: renamed from: Aj.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0170y {

        /* JADX INFO: renamed from: c */
        public static final b f543c = new b("Int", C0171z.f545a);
    }

    /* JADX INFO: renamed from: Aj.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC0170y {

        /* JADX INFO: renamed from: c */
        public static final c f544c = new c("Unit", C0142A.f468a);
    }

    public AbstractC0170y(String str, InterfaceC21233l interfaceC21233l) {
        this.f540a = interfaceC21233l;
        this.f541b = "must return ".concat(str);
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: a */
    public final String mo329a(C4672e c4672e) {
        return InterfaceC0151f.a.m336a(this, c4672e);
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: b */
    public final boolean mo330b(C4672e c4672e) {
        return C19981l.m26521c(c4672e.f6408g, this.f540a.invoke(C19955d.m26451e(c4672e)));
    }

    @Override // p019Aj.InterfaceC0151f
    public final String getDescription() {
        return this.f541b;
    }
}
