package p987z3;

import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25736o {

    /* JADX INFO: renamed from: e */
    public static final C25736o f88738e = new a(0).m32145a();

    /* JADX INFO: renamed from: f */
    public static final String f88739f;

    /* JADX INFO: renamed from: g */
    public static final String f88740g;

    /* JADX INFO: renamed from: h */
    public static final String f88741h;

    /* JADX INFO: renamed from: i */
    public static final String f88742i;

    /* JADX INFO: renamed from: a */
    public final int f88743a;

    /* JADX INFO: renamed from: b */
    public final int f88744b;

    /* JADX INFO: renamed from: c */
    public final int f88745c;

    /* JADX INFO: renamed from: d */
    public final String f88746d;

    /* JADX INFO: renamed from: z3.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f88747a;

        /* JADX INFO: renamed from: b */
        public int f88748b;

        /* JADX INFO: renamed from: c */
        public int f88749c;

        /* JADX INFO: renamed from: d */
        public String f88750d;

        public a(int i10) {
            this.f88747a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final C25736o m32145a() {
            C1255m.m2200n(this.f88748b <= this.f88749c);
            return new C25736o(this);
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f88739f = Integer.toString(0, 36);
        f88740g = Integer.toString(1, 36);
        f88741h = Integer.toString(2, 36);
        f88742i = Integer.toString(3, 36);
    }

    public C25736o(a aVar) {
        this.f88743a = aVar.f88747a;
        this.f88744b = aVar.f88748b;
        this.f88745c = aVar.f88749c;
        this.f88746d = aVar.f88750d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25736o)) {
            return false;
        }
        C25736o c25736o = (C25736o) obj;
        return this.f88743a == c25736o.f88743a && this.f88744b == c25736o.f88744b && this.f88745c == c25736o.f88745c && Objects.equals(this.f88746d, c25736o.f88746d);
    }

    public final int hashCode() {
        int i10 = (((((527 + this.f88743a) * 31) + this.f88744b) * 31) + this.f88745c) * 31;
        String str = this.f88746d;
        return i10 + (str == null ? 0 : str.hashCode());
    }
}
