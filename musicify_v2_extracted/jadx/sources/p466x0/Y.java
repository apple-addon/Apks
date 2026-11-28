package p466x0;

import C3.C0984b;
import I.W;
import O0.a;
import O0.e;
import O1.c;
import O1.g;
import O1.k;
import O1.n;
import S1.S;
import java.util.List;
import kotlin.jvm.internal.l;
import p009a7.b;
import p042bi.o;
import p446w0.C6431j2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f82572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f82574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6732f f82575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C6732f f82576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final I0 f82577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I0 f82578h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C6734g f82579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C6734g f82580k;
    public final C6734g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final J0 f82581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final J0 f82582y;

    public Y() {
        throw null;
    }

    public Y(long j10, c cVar, b bVar) {
        int iX0 = cVar.x0(C6431j2.f79280a);
        this.f82571a = j10;
        this.f82572b = cVar;
        this.f82573c = iX0;
        this.f82574d = bVar;
        int iX1 = cVar.x0(Float.intBitsToFloat((int) (j10 >> 32)));
        e.a aVar = O0.c.a.f14350m;
        this.f82575e = new C6732f(aVar, aVar, iX1);
        e.a aVar2 = O0.c.a.f14352o;
        this.f82576f = new C6732f(aVar2, aVar2, iX1);
        this.f82577g = new I0(a.f14336c);
        this.f82578h = new I0(a.f14337d);
        int iX2 = cVar.x0(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        e.b bVar2 = O0.c.a.f14348j;
        e.b bVar3 = O0.c.a.l;
        this.f82579j = new C6734g(bVar2, bVar3, iX2);
        this.f82580k = new C6734g(bVar3, bVar2, iX2);
        this.l = new C6734g(O0.c.a.f14349k, bVar2, iX2);
        this.f82581x = new J0(bVar2, iX0);
        this.f82582y = new J0(bVar3, iX0);
    }

    @Override // S1.S
    public final long a(k kVar, long j10, n nVar, long j11) {
        k kVar2;
        long j12;
        char c10;
        int iA;
        char c11;
        long j13;
        int i10;
        int i11;
        char c12 = 3;
        char c13 = ' ';
        int i12 = (int) (j10 >> 32);
        List listT = o.t(this.f82575e, this.f82576f, ((int) (kVar.a() >> 32)) < i12 / 2 ? this.f82577g : this.f82578h);
        int size = listT.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                kVar2 = kVar;
                j12 = j10;
                c10 = c12;
                iA = 0;
                break;
            }
            InterfaceC6735g0 interfaceC6735g0 = (InterfaceC6735g0) listT.get(i13);
            int i14 = (int) (j11 >> 32);
            int i15 = size;
            c10 = c12;
            j12 = j10;
            int i16 = i13;
            kVar2 = kVar;
            iA = interfaceC6735g0.a(kVar2, j12, i14, nVar);
            if (i16 == o.s(listT) || (iA >= 0 && i14 + iA <= i12)) {
                break;
            }
            i13 = i16 + 1;
            size = i15;
            c12 = c10;
        }
        long j14 = 4294967295L;
        int i17 = (int) (j12 & 4294967295L);
        J0 j15 = ((int) (kVar2.a() & 4294967295L)) < i17 / 2 ? this.f82581x : this.f82582y;
        C6734g c6734g = this.f82579j;
        C6734g c6734g2 = this.f82580k;
        C6734g c6734g3 = this.l;
        InterfaceC6737h0[] interfaceC6737h0Arr = new InterfaceC6737h0[4];
        interfaceC6737h0Arr[0] = c6734g;
        interfaceC6737h0Arr[1] = c6734g2;
        interfaceC6737h0Arr[2] = c6734g3;
        interfaceC6737h0Arr[c10] = j15;
        List listT2 = o.t(interfaceC6737h0Arr);
        int size2 = listT2.size();
        int i18 = 0;
        while (i18 < size2) {
            c11 = c13;
            j13 = j14;
            int i19 = (int) (j11 & j13);
            int iA2 = ((InterfaceC6737h0) listT2.get(i18)).a(kVar2, j12, i19);
            if (i18 == o.s(listT2) || (iA2 >= (i11 = this.f82573c) && i19 + iA2 <= i17 - i11)) {
                i10 = iA2;
                long j16 = (((long) iA) << c11) | (((long) i10) & j13);
                this.f82574d.invoke(kVar2, C0984b.b(j16, j11));
                return j16;
            }
            i18++;
            c13 = c11;
            j14 = j13;
        }
        c11 = c13;
        j13 = j14;
        i10 = 0;
        long j17 = (((long) iA) << c11) | (((long) i10) & j13);
        this.f82574d.invoke(kVar2, C0984b.b(j17, j11));
        return j17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Y) {
            Y y10 = (Y) obj;
            if (this.f82571a == y10.f82571a && l.c(this.f82572b, y10.f82572b) && this.f82573c == y10.f82573c && l.c(this.f82574d, y10.f82574d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f82574d.hashCode() + W.a(this.f82573c, (this.f82572b.hashCode() + (Long.hashCode(this.f82571a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) g.a(this.f82571a)) + ", density=" + this.f82572b + ", verticalMargin=" + this.f82573c + ", onPositionCalculated=" + this.f82574d + ')';
    }
}
