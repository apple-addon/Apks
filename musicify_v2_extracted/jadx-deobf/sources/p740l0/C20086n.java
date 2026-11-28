package p740l0;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p170I.C2084W;
import p195J3.C2533x;
import p292Nj.C4130u0;

/* JADX INFO: renamed from: l0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20086n {

    /* JADX INFO: renamed from: a */
    public C0212c<a> f64956a = new C0212c<>(0, new a[16]);

    /* JADX INFO: renamed from: b */
    public C0212c<a> f64957b = new C0212c<>(0, new a[16]);

    /* JADX INFO: renamed from: l0.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f64958a;

        /* JADX INFO: renamed from: b */
        public int f64959b;

        /* JADX INFO: renamed from: c */
        public int f64960c;

        /* JADX INFO: renamed from: d */
        public int f64961d;

        public a(int i10, int i11, int i12, int i13) {
            this.f64958a = i10;
            this.f64959b = i11;
            this.f64960c = i12;
            this.f64961d = i13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64958a == aVar.f64958a && this.f64959b == aVar.f64959b && this.f64960c == aVar.f64960c && this.f64961d == aVar.f64961d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f64961d) + C2084W.m3470a(this.f64960c, C2084W.m3470a(this.f64959b, Integer.hashCode(this.f64958a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Change(preStart=");
            sb2.append(this.f64958a);
            sb2.append(", preEnd=");
            sb2.append(this.f64959b);
            sb2.append(", originalStart=");
            sb2.append(this.f64960c);
            sb2.append(", originalEnd=");
            return C2533x.m4043d(sb2, this.f64961d, ')');
        }
    }

    public C20086n(C20086n c20086n) {
        C0212c<a> c0212c;
        if (c20086n == null || (c0212c = c20086n.f64956a) == null) {
            return;
        }
        a[] aVarArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            this.f64956a.m403e(new a(aVar.f64958a, aVar.f64959b, aVar.f64960c, aVar.f64961d));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26635a(a aVar, int i10, int i11, int i12) {
        int i13;
        C0212c<a> c0212c = this.f64957b;
        int i14 = c0212c.f734c;
        if (i14 == 0) {
            i13 = 0;
        } else {
            if (i14 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            a aVar2 = c0212c.f732a[i14 - 1];
            i13 = aVar2.f64959b - aVar2.f64961d;
        }
        if (aVar == null) {
            int i15 = i10 - i13;
            aVar = new a(i10, i11 + i12, i15, (i11 - i10) + i15);
        } else {
            if (aVar.f64958a > i10) {
                aVar.f64958a = i10;
                aVar.f64960c = i10;
            }
            int i16 = aVar.f64959b;
            if (i11 > i16) {
                int i17 = i16 - aVar.f64961d;
                aVar.f64959b = i11;
                aVar.f64961d = i11 - i17;
            }
            aVar.f64959b += i12;
        }
        c0212c.m403e(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m26636b() {
        this.f64956a.m408o();
    }

    /* JADX INFO: renamed from: c */
    public final long m26637c() {
        a aVar = this.f64956a.f732a[0];
        return C4130u0.m6260d(aVar.f64958a, aVar.f64959b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChangeList(changes=[");
        C0212c<a> c0212c = this.f64956a;
        a[] aVarArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            sb2.append("(" + aVar.f64960c + ',' + aVar.f64961d + ")->(" + aVar.f64958a + ',' + aVar.f64959b + ')');
            if (i11 < this.f64956a.f734c - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
