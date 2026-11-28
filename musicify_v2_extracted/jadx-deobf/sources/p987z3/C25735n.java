package p987z3;

import com.google.android.exoplayer2.C16311C;
import java.util.AbstractCollection;
import java.util.Objects;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: z3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25735n {

    /* JADX INFO: renamed from: i */
    public static final String f88714i;

    /* JADX INFO: renamed from: j */
    public static final String f88715j;

    /* JADX INFO: renamed from: k */
    public static final String f88716k;

    /* JADX INFO: renamed from: l */
    public static final String f88717l;

    /* JADX INFO: renamed from: m */
    public static final String f88718m;

    /* JADX INFO: renamed from: n */
    public static final String f88719n;

    /* JADX INFO: renamed from: o */
    public static final String f88720o;

    /* JADX INFO: renamed from: p */
    public static final String f88721p;

    /* JADX INFO: renamed from: a */
    public final String f88722a;

    /* JADX INFO: renamed from: b */
    public final String f88723b;

    /* JADX INFO: renamed from: c */
    public final long f88724c;

    /* JADX INFO: renamed from: d */
    public final long f88725d;

    /* JADX INFO: renamed from: e */
    public final long f88726e;

    /* JADX INFO: renamed from: f */
    public final long f88727f;

    /* JADX INFO: renamed from: g */
    public final AbstractC6765E<String> f88728g;

    /* JADX INFO: renamed from: h */
    public final boolean f88729h;

    /* JADX INFO: renamed from: z3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f88730a;

        /* JADX INFO: renamed from: b */
        public String f88731b;

        /* JADX INFO: renamed from: c */
        public long f88732c = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: d */
        public long f88733d = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: e */
        public long f88734e = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: f */
        public long f88735f = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: g */
        public AbstractCollection f88736g;

        /* JADX INFO: renamed from: h */
        public boolean f88737h;

        public a(String str) {
            this.f88730a = str;
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            this.f88736g = C6809l0.f23112e;
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f88714i = Integer.toString(0, 36);
        f88715j = Integer.toString(1, 36);
        f88716k = Integer.toString(2, 36);
        f88717l = Integer.toString(3, 36);
        f88718m = Integer.toString(4, 36);
        f88719n = Integer.toString(5, 36);
        f88720o = Integer.toString(6, 36);
        f88721p = Integer.toString(7, 36);
    }

    public C25735n(a aVar) {
        this.f88722a = aVar.f88730a;
        this.f88723b = aVar.f88731b;
        this.f88724c = aVar.f88732c;
        this.f88725d = aVar.f88733d;
        this.f88726e = aVar.f88734e;
        this.f88727f = aVar.f88735f;
        this.f88728g = AbstractC6765E.m9125y(aVar.f88736g);
        this.f88729h = aVar.f88737h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25735n)) {
            return false;
        }
        C25735n c25735n = (C25735n) obj;
        return this.f88724c == c25735n.f88724c && this.f88725d == c25735n.f88725d && this.f88726e == c25735n.f88726e && this.f88727f == c25735n.f88727f && this.f88729h == c25735n.f88729h && Objects.equals(this.f88722a, c25735n.f88722a) && Objects.equals(this.f88723b, c25735n.f88723b) && this.f88728g.equals(c25735n.f88728g);
    }

    public final int hashCode() {
        return Objects.hash(this.f88722a, this.f88723b, Long.valueOf(this.f88724c), Long.valueOf(this.f88725d), Long.valueOf(this.f88726e), Long.valueOf(this.f88727f), this.f88728g, Boolean.valueOf(this.f88729h));
    }
}
