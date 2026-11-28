package Aj;

import J3.C1334e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f501a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f502b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            StringBuilder sbC = C1334e.c(i10, "must have at least ", " value parameter");
            sbC.append(i10 > 1 ? "s" : "");
            super(sbC.toString());
            this.f502b = i10;
        }

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return eVar.g().size() >= this.f502b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f503b;

        public b() {
            super("must have exactly 2 value parameters");
            this.f503b = 2;
        }

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return eVar.g().size() == this.f503b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f504b = new c("must have no value parameters");

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return eVar.g().isEmpty();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends D {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f505b = new d("must have a single value parameter");

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return eVar.g().size() == 1;
        }
    }

    public D(String str) {
        this.f501a = str;
    }

    @Override // Aj.f
    public final String a(Pi.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // Aj.f
    public final String getDescription() {
        return this.f501a;
    }
}
