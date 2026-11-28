package p740l0;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p371Re.C5173M;
import p437V.C6948t;
import p558b0.C9664b1;
import p723k0.C19631a;
import p723k0.C19632b;
import p723k0.C19635e;
import p769n0.EnumC20716c;
import p984z0.C25512C0;
import p984z0.C25538M;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20085m1 {

    /* JADX INFO: renamed from: a */
    public final C19635e f64948a;

    /* JADX INFO: renamed from: b */
    public C9664b1 f64949b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20089o f64950c;

    /* JADX INFO: renamed from: d */
    public final C25538M f64951d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f64952e;

    /* JADX INFO: renamed from: l0.m1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: l0.m1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C26241a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f64953a;

            static {
                int[] iArr = new int[EnumC20094p1.values().length];
                try {
                    iArr[EnumC20094p1.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20094p1.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f64953a = iArr;
            }
        }

        /* JADX INFO: renamed from: a */
        public static long m26634a(long j10, C20003D0 c20003d0, C20009G0 c20009g0) {
            long jM6260d;
            int i10 = C25664W.f88246c;
            long jM26539a = c20003d0.m26539a((int) (j10 >> 32), true);
            long jM26539a2 = C25664W.m31988d(j10) ? jM26539a : c20003d0.m26539a((int) (j10 & 4294967295L), true);
            EnumC20094p1 enumC20094p1 = null;
            EnumC20094p1 enumC20094p2 = c20009g0 != null ? c20009g0.f64666a : null;
            if (C25664W.m31988d(j10)) {
                enumC20094p1 = enumC20094p2;
            } else if (c20009g0 != null) {
                enumC20094p1 = c20009g0.f64667b;
            }
            if (enumC20094p2 != null && !C25664W.m31988d(jM26539a)) {
                int i11 = C26241a.f64953a[enumC20094p2.ordinal()];
                if (i11 == 1) {
                    int i12 = (int) (jM26539a >> 32);
                    jM26539a = C4130u0.m6260d(i12, i12);
                } else {
                    if (i11 != 2) {
                        throw new C8537n();
                    }
                    int i13 = (int) (jM26539a & 4294967295L);
                    jM26539a = C4130u0.m6260d(i13, i13);
                }
            }
            if (enumC20094p1 != null && !C25664W.m31988d(jM26539a2)) {
                int i14 = C26241a.f64953a[enumC20094p1.ordinal()];
                if (i14 == 1) {
                    int i15 = (int) (jM26539a2 >> 32);
                    jM6260d = C4130u0.m6260d(i15, i15);
                } else {
                    if (i14 != 2) {
                        throw new C8537n();
                    }
                    int i16 = (int) (jM26539a2 & 4294967295L);
                    jM6260d = C4130u0.m6260d(i16, i16);
                }
                jM26539a2 = jM6260d;
            }
            int iMin = Math.min(C25664W.m31991g(jM26539a), C25664W.m31991g(jM26539a2));
            int iMax = Math.max(C25664W.m31990f(jM26539a), C25664W.m31990f(jM26539a2));
            return C25664W.m31992h(j10) ? C4130u0.m6260d(iMax, iMin) : C4130u0.m6260d(iMin, iMax);
        }
    }

    /* JADX INFO: renamed from: l0.m1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C19632b f64954a;

        /* JADX INFO: renamed from: b */
        public final C20003D0 f64955b;

        public b(C19632b c19632b, C20003D0 c20003d0) {
            this.f64954a = c19632b;
            this.f64955b = c20003d0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f64954a, bVar.f64954a) && C19981l.m26521c(this.f64955b, bVar.f64955b);
        }

        public final int hashCode() {
            return this.f64955b.hashCode() + (this.f64954a.hashCode() * 31);
        }

        public final String toString() {
            return "TransformedText(text=" + ((Object) this.f64954a) + ", offsetMapping=" + this.f64955b + ')';
        }
    }

    public C20085m1(C19635e c19635e, C9664b1 c9664b1, InterfaceC20089o interfaceC20089o) {
        this.f64948a = c19635e;
        this.f64949b = c9664b1;
        this.f64950c = interfaceC20089o;
        this.f64951d = interfaceC20089o != null ? C0558f.m1091f(new C6948t(this, 2, interfaceC20089o)) : null;
        EnumC20094p1 enumC20094p1 = EnumC20094p1.Start;
        this.f64952e = C0558f.m1093h(new C20009G0(enumC20094p1, enumC20094p1));
    }

    /* JADX INFO: renamed from: h */
    public static void m26622h(C20085m1 c20085m1, CharSequence charSequence, EnumC20716c enumC20716c, boolean z10, int i10) {
        boolean z11 = (i10 & 2) == 0;
        if ((i10 & 4) != 0) {
            enumC20716c = EnumC20716c.MergeIfPossible;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        C9664b1 c9664b1 = c20085m1.f64949b;
        C19635e c19635e = c20085m1.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        if (z11) {
            c19631a.m26199e(null);
        }
        long j10 = c19631a.f63334d;
        c19631a.m26197c(C25664W.m31991g(j10), C25664W.m31990f(j10), charSequence);
        int length = charSequence.length() + C25664W.m31991g(j10);
        C5173M.m7514g(c19631a, length, length);
        c20085m1.m26633l(c19631a);
        C19635e.m26201a(c19635e, c9664b1, z10, enumC20716c);
    }

    /* JADX INFO: renamed from: i */
    public static void m26623i(C20085m1 c20085m1, String str, long j10, boolean z10, int i10) {
        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        C9664b1 c9664b1 = c20085m1.f64949b;
        C19635e c19635e = c20085m1.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        long jM26628e = c20085m1.m26628e(j10);
        c19631a.m26197c(C25664W.m31991g(jM26628e), C25664W.m31990f(jM26628e), str);
        int length = str.length() + C25664W.m31991g(jM26628e);
        C5173M.m7514g(c19631a, length, length);
        c20085m1.m26633l(c19631a);
        C19635e.m26201a(c19635e, c9664b1, z10, enumC20716c);
    }

    /* JADX INFO: renamed from: a */
    public final void m26624a() {
        C9664b1 c9664b1 = this.f64949b;
        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
        C19635e c19635e = this.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        int iM31990f = C25664W.m31990f(c19631a.f63334d);
        C5173M.m7514g(c19631a, iM31990f, iM31990f);
        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final EnumC18475a m26625b(C20068h c20068h, AbstractC18775c abstractC18775c) {
        C20088n1 c20088n1;
        if (abstractC18775c instanceof C20088n1) {
            c20088n1 = (C20088n1) abstractC18775c;
            int i10 = c20088n1.f64968d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20088n1.f64968d = i10 - Integer.MIN_VALUE;
            } else {
                c20088n1 = new C20088n1(this, abstractC18775c);
            }
        } else {
            c20088n1 = new C20088n1(this, abstractC18775c);
        }
        Object obj = c20088n1.f64966b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20088n1.f64968d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c20088n1.f64965a = c20068h;
            c20088n1.f64968d = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c20088n1));
            c4111l.m6245s();
            this.f64948a.f63355f.m403e(c20068h);
            c4111l.m6247u(new C20091o1(this, c20068h));
            if (c4111l.m6244r() == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    /* JADX INFO: renamed from: c */
    public final void m26626c() {
        C9664b1 c9664b1 = this.f64949b;
        EnumC20716c enumC20716c = EnumC20716c.NeverMerge;
        C19635e c19635e = this.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        c19631a.m26197c(C25664W.m31991g(c19631a.f63334d), C25664W.m31990f(c19631a.f63334d), "");
        int iM31991g = C25664W.m31991g(c19631a.f63334d);
        C5173M.m7514g(c19631a, iM31991g, iM31991g);
        m26633l(c19631a);
        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
    }

    /* JADX INFO: renamed from: d */
    public final C19632b m26627d() {
        b bVar;
        C25538M c25538m = this.f64951d;
        return (c25538m == null || (bVar = (b) c25538m.getValue()) == null) ? this.f64948a.m26202b() : bVar.f64954a;
    }

    /* JADX INFO: renamed from: e */
    public final long m26628e(long j10) {
        b bVar;
        C25538M c25538m = this.f64951d;
        C20003D0 c20003d0 = (c25538m == null || (bVar = (b) c25538m.getValue()) == null) ? null : bVar.f64955b;
        if (c20003d0 == null) {
            return j10;
        }
        int i10 = C25664W.f88246c;
        long jM26539a = c20003d0.m26539a((int) (j10 >> 32), false);
        long jM26539a2 = C25664W.m31988d(j10) ? jM26539a : c20003d0.m26539a((int) (4294967295L & j10), false);
        int iMin = Math.min(C25664W.m31991g(jM26539a), C25664W.m31991g(jM26539a2));
        int iMax = Math.max(C25664W.m31990f(jM26539a), C25664W.m31990f(jM26539a2));
        return C25664W.m31992h(j10) ? C4130u0.m6260d(iMax, iMin) : C4130u0.m6260d(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20085m1)) {
            return false;
        }
        C20085m1 c20085m1 = (C20085m1) obj;
        if (!C19981l.m26521c(this.f64948a, c20085m1.f64948a) || !C19981l.m26521c(this.f64950c, c20085m1.f64950c)) {
            return false;
        }
        c20085m1.getClass();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final long m26629f(long j10) {
        b bVar;
        C25538M c25538m = this.f64951d;
        C20003D0 c20003d0 = (c25538m == null || (bVar = (b) c25538m.getValue()) == null) ? null : bVar.f64955b;
        return c20003d0 != null ? a.m26634a(j10, c20003d0, (C20009G0) this.f64952e.getValue()) : j10;
    }

    /* JADX INFO: renamed from: g */
    public final void m26630g(CharSequence charSequence) {
        C9664b1 c9664b1 = this.f64949b;
        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
        C19635e c19635e = this.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        c19631a.m26197c(0, c19631a.f63332b.length(), "");
        c19631a.append(charSequence.toString());
        m26633l(c19631a);
        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
    }

    public final int hashCode() {
        int iHashCode = this.f64948a.hashCode() * 31;
        InterfaceC20089o interfaceC20089o = this.f64950c;
        return (iHashCode + (interfaceC20089o != null ? interfaceC20089o.hashCode() : 0)) * 31;
    }

    /* JADX INFO: renamed from: j */
    public final void m26631j(long j10) {
        m26632k(m26628e(j10));
    }

    /* JADX INFO: renamed from: k */
    public final void m26632k(long j10) {
        C9664b1 c9664b1 = this.f64949b;
        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
        C19635e c19635e = this.f64948a;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        int i10 = C25664W.f88246c;
        C5173M.m7514g(c19631a, (int) (j10 >> 32), (int) (j10 & 4294967295L));
        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
    }

    /* JADX INFO: renamed from: l */
    public final void m26633l(C19631a c19631a) {
        if (c19631a.m26195a().f64956a.f734c <= 0 || !C25664W.m31988d(c19631a.f63334d)) {
            return;
        }
        EnumC20094p1 enumC20094p1 = EnumC20094p1.Start;
        this.f64952e.setValue(new C20009G0(enumC20094p1, enumC20094p1));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransformedTextFieldState(textFieldState=");
        C19635e c19635e = this.f64948a;
        sb2.append(c19635e);
        sb2.append(", outputTransformation=null, outputTransformedText=null, codepointTransformation=");
        sb2.append(this.f64950c);
        sb2.append(", codepointTransformedText=");
        sb2.append(this.f64951d);
        sb2.append(", outputText=\"");
        sb2.append((Object) c19635e.m26202b());
        sb2.append("\", visualText=\"");
        sb2.append((Object) m26627d());
        sb2.append("\")");
        return sb2.toString();
    }
}
