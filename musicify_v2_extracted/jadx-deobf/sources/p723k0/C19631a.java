package p723k0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p022B0.C0212c;
import p195J3.C2495e;
import p195J3.C2521r;
import p292Nj.C4130u0;
import p356R.C4907d;
import p371Re.C5173M;
import p740l0.C20003D0;
import p740l0.C20005E0;
import p740l0.C20086n;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: k0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19631a implements Appendable {

    /* JADX INFO: renamed from: a */
    public final C20003D0 f63331a;

    /* JADX INFO: renamed from: b */
    public final C20005E0 f63332b;

    /* JADX INFO: renamed from: c */
    public C20086n f63333c;

    /* JADX INFO: renamed from: d */
    public long f63334d;

    /* JADX INFO: renamed from: e */
    public C25664W f63335e;

    /* JADX INFO: renamed from: f */
    public C0212c<C25672c.d<C25672c.a>> f63336f;

    /* JADX INFO: renamed from: g */
    public Pair<C19637g, C25664W> f63337g;

    public C19631a(C19632b c19632b, C20086n c20086n, C20003D0 c20003d0, int i10) {
        C0212c<C25672c.d<C25672c.a>> c0212c = null;
        c20086n = (i10 & 2) != 0 ? null : c20086n;
        this.f63331a = (i10 & 8) != 0 ? null : c20003d0;
        C20005E0 c20005e0 = new C20005E0();
        c20005e0.f64651a = c19632b;
        c20005e0.f64653c = -1;
        c20005e0.f64654d = -1;
        this.f63332b = c20005e0;
        this.f63333c = c20086n != null ? new C20086n(c20086n) : null;
        this.f63334d = c19632b.f63341d;
        this.f63335e = c19632b.f63342e;
        List<C25672c.d<C25672c.a>> list = c19632b.f63338a;
        List<C25672c.d<C25672c.a>> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            int size = list.size();
            C25672c.d[] dVarArr = new C25672c.d[size];
            for (int i11 = 0; i11 < size; i11++) {
                dVarArr[i11] = list.get(i11);
            }
            c0212c = new C0212c<>(size, dVarArr);
        }
        this.f63336f = c0212c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX INFO: renamed from: g */
    public static C19632b m26194g(C19631a c19631a, long j10, C25664W c25664w, int i10) {
        List<C25672c.d<C25672c.a>> list;
        if ((i10 & 1) != 0) {
            j10 = c19631a.f63334d;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            c25664w = c19631a.f63335e;
        }
        C25664W c25664w2 = c25664w;
        C0212c<C25672c.d<C25672c.a>> c0212c = c19631a.f63336f;
        if (c0212c != null) {
            List<C25672c.d<C25672c.a>> listM407n = c0212c.m407n();
            if (listM407n.isEmpty()) {
                list = null;
            } else {
                list = listM407n;
            }
        } else {
            list = null;
        }
        return new C19632b(c19631a.f63332b.toString(), j11, c25664w2, null, list, null, 8);
    }

    /* JADX INFO: renamed from: a */
    public final C20086n m26195a() {
        C20086n c20086n = this.f63333c;
        if (c20086n != null) {
            return c20086n;
        }
        C20086n c20086n2 = new C20086n(null);
        this.f63333c = c20086n2;
        return c20086n2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c10) {
        C20005E0 c20005e0 = this.f63332b;
        m26196b(c20005e0.length(), c20005e0.length(), 1);
        int length = c20005e0.length();
        int length2 = c20005e0.length();
        String strValueOf = String.valueOf(c10);
        c20005e0.m26544a(length, length2, strValueOf.length(), strValueOf);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m26196b(int i10, int i11, int i12) {
        int i13;
        C20086n c20086nM26195a = m26195a();
        if (i10 != i11 || i12 != 0) {
            int iMin = Math.min(i10, i11);
            int iMax = Math.max(i10, i11);
            int i14 = i12 - (iMax - iMin);
            int i15 = 0;
            C20086n.a aVar = null;
            boolean z10 = false;
            while (true) {
                C0212c<C20086n.a> c0212c = c20086nM26195a.f64956a;
                if (i15 >= c0212c.f734c) {
                    break;
                }
                C20086n.a aVar2 = c0212c.f732a[i15];
                int i16 = aVar2.f64958a;
                if ((iMin > i16 || i16 > iMax) && ((iMin > (i13 = aVar2.f64959b) || i13 > iMax) && ((iMin > i13 || i16 > iMin) && (iMax > i13 || i16 > iMax)))) {
                    if (i16 > iMax && !z10) {
                        c20086nM26195a.m26635a(aVar, iMin, iMax, i14);
                        z10 = true;
                    }
                    if (z10) {
                        aVar2.f64958a += i14;
                        aVar2.f64959b += i14;
                    }
                    c20086nM26195a.f64957b.m403e(aVar2);
                } else if (aVar == null) {
                    aVar = aVar2;
                } else {
                    aVar.f64959b = aVar2.f64959b;
                    aVar.f64961d = aVar2.f64961d;
                }
                i15++;
            }
            if (!z10) {
                c20086nM26195a.m26635a(aVar, iMin, iMax, i14);
            }
            C0212c<C20086n.a> c0212c2 = c20086nM26195a.f64956a;
            c20086nM26195a.f64956a = c20086nM26195a.f64957b;
            c20086nM26195a.f64957b = c0212c2;
            c0212c2.m408o();
        }
        C20003D0 c20003d0 = this.f63331a;
        if (c20003d0 != null) {
            c20003d0.m26540c(i10, i11, i12);
        }
        this.f63334d = C5173M.m7509b(i10, i11, this.f63334d, i12);
    }

    /* JADX INFO: renamed from: c */
    public final void m26197c(int i10, int i11, CharSequence charSequence) {
        int length = charSequence.length();
        if (i10 > i11) {
            C4907d.m7139a("Expected start=" + i10 + " <= end=" + i11);
        }
        if (length < 0) {
            C4907d.m7139a("Expected textStart=0 <= textEnd=" + length);
        }
        m26196b(i10, i11, length);
        this.f63332b.m26544a(i10, i11, length, charSequence);
        m26199e(null);
        this.f63337g = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m26198d(ArrayList arrayList, int i10, int i11) {
        C20005E0 c20005e0 = this.f63332b;
        if (i10 < 0 || i10 > c20005e0.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "start (", ") offset is outside of text region ");
            sbM3981c.append(c20005e0.length());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 < 0 || i11 > c20005e0.length()) {
            StringBuilder sbM3981c2 = C2495e.m3981c(i11, "end (", ") offset is outside of text region ");
            sbM3981c2.append(c20005e0.length());
            throw new IndexOutOfBoundsException(sbM3981c2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "Do not set reversed or empty range: ", " > "));
        }
        m26199e(new C25664W(C4130u0.m6260d(i10, i11)));
        C0212c<C25672c.d<C25672c.a>> c0212c = this.f63336f;
        if (c0212c != null) {
            c0212c.m408o();
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (this.f63336f == null) {
            this.f63336f = new C0212c<>(0, new C25672c.d[16]);
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C25672c.d dVar = (C25672c.d) arrayList.get(i12);
            C0212c<C25672c.d<C25672c.a>> c0212c2 = this.f63336f;
            if (c0212c2 != null) {
                c0212c2.m403e(C25672c.d.m32026a(dVar, null, dVar.f88276b + i10, dVar.f88277c + i10, 9));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26199e(C25664W c25664w) {
        if (c25664w != null && !C25664W.m31988d(c25664w.f88247a)) {
            this.f63335e = c25664w;
            return;
        }
        this.f63335e = null;
        C0212c<C25672c.d<C25672c.a>> c0212c = this.f63336f;
        if (c0212c != null) {
            c0212c.m408o();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26200f(long j10) {
        long jM6260d = C4130u0.m6260d(0, this.f63332b.length());
        if (!C25664W.m31985a(jM6260d, j10)) {
            C4907d.m7139a("Expected " + ((Object) C25664W.m31993i(j10)) + " to be in " + ((Object) C25664W.m31993i(jM6260d)));
        }
        this.f63334d = j10;
        this.f63337g = null;
    }

    public final String toString() {
        return this.f63332b.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            C20005E0 c20005e0 = this.f63332b;
            m26196b(c20005e0.length(), c20005e0.length(), charSequence.length());
            c20005e0.m26544a(c20005e0.length(), c20005e0.length(), charSequence.length(), charSequence);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence != null) {
            C20005E0 c20005e0 = this.f63332b;
            m26196b(c20005e0.length(), c20005e0.length(), i11 - i10);
            int length = c20005e0.length();
            int length2 = c20005e0.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
            c20005e0.m26544a(length, length2, charSequenceSubSequence.length(), charSequenceSubSequence);
        }
        return this;
    }
}
