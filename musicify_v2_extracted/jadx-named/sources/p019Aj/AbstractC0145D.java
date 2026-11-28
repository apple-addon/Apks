package p019Aj;

import p195J3.C2495e;
import p333Pi.C4672e;

/* JADX INFO: renamed from: Aj.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0145D implements InterfaceC0151f {

    /* JADX INFO: renamed from: a */
    public final String f473a;

    /* JADX INFO: renamed from: Aj.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0145D {

        /* JADX INFO: renamed from: b */
        public final int f474b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "must have at least ", " value parameter");
            sbM3981c.append(i10 > 1 ? "s" : "");
            super(sbM3981c.toString());
            this.f474b = i10;
        }

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return c4672e.mo1855g().size() >= this.f474b;
        }
    }

    /* JADX INFO: renamed from: Aj.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0145D {

        /* JADX INFO: renamed from: b */
        public final int f475b;

        public b() {
            super("must have exactly 2 value parameters");
            this.f475b = 2;
        }

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return c4672e.mo1855g().size() == this.f475b;
        }
    }

    /* JADX INFO: renamed from: Aj.D$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC0145D {

        /* JADX INFO: renamed from: b */
        public static final c f476b = new c("must have no value parameters");

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return c4672e.mo1855g().isEmpty();
        }
    }

    /* JADX INFO: renamed from: Aj.D$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC0145D {

        /* JADX INFO: renamed from: b */
        public static final d f477b = new d("must have a single value parameter");

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return c4672e.mo1855g().size() == 1;
        }
    }

    public AbstractC0145D(String str) {
        this.f473a = str;
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: a */
    public final String mo329a(C4672e c4672e) {
        return InterfaceC0151f.a.m336a(this, c4672e);
    }

    @Override // p019Aj.InterfaceC0151f
    public final String getDescription() {
        return this.f473a;
    }
}
