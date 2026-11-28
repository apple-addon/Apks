package p233l0;

import B0.c;
import I.W;
import J3.C1366x;
import Nj.C1727u0;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: l0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5294n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<a> f63333a = new c<>(0, new a[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<a> f63334b = new c<>(0, new a[16]);

    /* JADX INFO: renamed from: l0.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f63336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f63337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f63338d;

        public a(int i10, int i11, int i12, int i13) {
            this.f63335a = i10;
            this.f63336b = i11;
            this.f63337c = i12;
            this.f63338d = i13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f63335a == aVar.f63335a && this.f63336b == aVar.f63336b && this.f63337c == aVar.f63337c && this.f63338d == aVar.f63338d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f63338d) + W.a(this.f63337c, W.a(this.f63336b, Integer.hashCode(this.f63335a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Change(preStart=");
            sb2.append(this.f63335a);
            sb2.append(", preEnd=");
            sb2.append(this.f63336b);
            sb2.append(", originalStart=");
            sb2.append(this.f63337c);
            sb2.append(", originalEnd=");
            return C1366x.d(sb2, this.f63338d, ')');
        }
    }

    public C5294n(C5294n c5294n) {
        c<a> cVar;
        if (c5294n == null || (cVar = c5294n.f63333a) == null) {
            return;
        }
        a[] aVarArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            this.f63333a.e(new a(aVar.f63335a, aVar.f63336b, aVar.f63337c, aVar.f63338d));
        }
    }

    public final void a(a aVar, int i10, int i11, int i12) {
        int i13;
        c<a> cVar = this.f63334b;
        int i14 = cVar.f757c;
        if (i14 == 0) {
            i13 = 0;
        } else {
            if (i14 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            a aVar2 = cVar.f755a[i14 - 1];
            i13 = aVar2.f63336b - aVar2.f63338d;
        }
        if (aVar == null) {
            int i15 = i10 - i13;
            aVar = new a(i10, i11 + i12, i15, (i11 - i10) + i15);
        } else {
            if (aVar.f63335a > i10) {
                aVar.f63335a = i10;
                aVar.f63337c = i10;
            }
            int i16 = aVar.f63336b;
            if (i11 > i16) {
                int i17 = i16 - aVar.f63338d;
                aVar.f63336b = i11;
                aVar.f63338d = i11 - i17;
            }
            aVar.f63336b += i12;
        }
        cVar.e(aVar);
    }

    public final void b() {
        this.f63333a.o();
    }

    public final long c() {
        a aVar = this.f63333a.f755a[0];
        return C1727u0.d(aVar.f63335a, aVar.f63336b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChangeList(changes=[");
        c<a> cVar = this.f63333a;
        a[] aVarArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            sb2.append("(" + aVar.f63337c + ',' + aVar.f63338d + ")->(" + aVar.f63335a + ',' + aVar.f63336b + ')');
            if (i11 < this.f63333a.f757c - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
