package p941x0;

import bi.C10076o;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p170I.C2084W;
import p294O0.C4272a;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p295O1.C4293g;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p379S1.InterfaceC5694S;
import p546a7.C8429b;
import p920w0.C24120j2;

/* JADX INFO: renamed from: x0.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24797Y implements InterfaceC5694S {

    /* JADX INFO: renamed from: a */
    public final long f84416a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4289c f84417b;

    /* JADX INFO: renamed from: c */
    public final int f84418c;

    /* JADX INFO: renamed from: d */
    public final C8429b f84419d;

    /* JADX INFO: renamed from: e */
    public final C24809f f84420e;

    /* JADX INFO: renamed from: f */
    public final C24809f f84421f;

    /* JADX INFO: renamed from: g */
    public final C24781I0 f84422g;

    /* JADX INFO: renamed from: h */
    public final C24781I0 f84423h;

    /* JADX INFO: renamed from: j */
    public final C24811g f84424j;

    /* JADX INFO: renamed from: k */
    public final C24811g f84425k;

    /* JADX INFO: renamed from: l */
    public final C24811g f84426l;

    /* JADX INFO: renamed from: x */
    public final C24783J0 f84427x;

    /* JADX INFO: renamed from: y */
    public final C24783J0 f84428y;

    public C24797Y() {
        throw null;
    }

    public C24797Y(long j10, InterfaceC4289c interfaceC4289c, C8429b c8429b) {
        int iMo6324x0 = interfaceC4289c.mo6324x0(C24120j2.f81081a);
        this.f84416a = j10;
        this.f84417b = interfaceC4289c;
        this.f84418c = iMo6324x0;
        this.f84419d = c8429b;
        int iMo6324x1 = interfaceC4289c.mo6324x0(Float.intBitsToFloat((int) (j10 >> 32)));
        C4276e.a aVar = InterfaceC4274c.a.f14532m;
        this.f84420e = new C24809f(aVar, aVar, iMo6324x1);
        C4276e.a aVar2 = InterfaceC4274c.a.f14534o;
        this.f84421f = new C24809f(aVar2, aVar2, iMo6324x1);
        this.f84422g = new C24781I0(C4272a.f14517c);
        this.f84423h = new C24781I0(C4272a.f14518d);
        int iMo6324x2 = interfaceC4289c.mo6324x0(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        C4276e.b bVar = InterfaceC4274c.a.f14529j;
        C4276e.b bVar2 = InterfaceC4274c.a.f14531l;
        this.f84424j = new C24811g(bVar, bVar2, iMo6324x2);
        this.f84425k = new C24811g(bVar2, bVar, iMo6324x2);
        this.f84426l = new C24811g(InterfaceC4274c.a.f14530k, bVar, iMo6324x2);
        this.f84427x = new C24783J0(bVar, iMo6324x0);
        this.f84428y = new C24783J0(bVar2, iMo6324x0);
    }

    @Override // p379S1.InterfaceC5694S
    /* JADX INFO: renamed from: a */
    public final long mo1292a(C4297k c4297k, long j10, EnumC4300n enumC4300n, long j11) {
        C4297k c4297k2;
        long j12;
        char c10;
        int iMo30858a;
        char c11;
        long j13;
        int i10;
        int i11;
        char c12 = 3;
        char c13 = ' ';
        int i12 = (int) (j10 >> 32);
        List listM14390t = C10076o.m14390t(this.f84420e, this.f84421f, ((int) (c4297k.m6486a() >> 32)) < i12 / 2 ? this.f84422g : this.f84423h);
        int size = listM14390t.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                c4297k2 = c4297k;
                j12 = j10;
                c10 = c12;
                iMo30858a = 0;
                break;
            }
            InterfaceC24812g0 interfaceC24812g0 = (InterfaceC24812g0) listM14390t.get(i13);
            int i14 = (int) (j11 >> 32);
            int i15 = size;
            c10 = c12;
            j12 = j10;
            int i16 = i13;
            c4297k2 = c4297k;
            iMo30858a = interfaceC24812g0.mo30858a(c4297k2, j12, i14, enumC4300n);
            if (i16 == C10076o.m14389s(listM14390t) || (iMo30858a >= 0 && i14 + iMo30858a <= i12)) {
                break;
            }
            i13 = i16 + 1;
            size = i15;
            c12 = c10;
        }
        long j14 = 4294967295L;
        int i17 = (int) (j12 & 4294967295L);
        C24783J0 c24783j0 = ((int) (c4297k2.m6486a() & 4294967295L)) < i17 / 2 ? this.f84427x : this.f84428y;
        C24811g c24811g = this.f84424j;
        C24811g c24811g2 = this.f84425k;
        C24811g c24811g3 = this.f84426l;
        InterfaceC24814h0[] interfaceC24814h0Arr = new InterfaceC24814h0[4];
        interfaceC24814h0Arr[0] = c24811g;
        interfaceC24814h0Arr[1] = c24811g2;
        interfaceC24814h0Arr[2] = c24811g3;
        interfaceC24814h0Arr[c10] = c24783j0;
        List listM14390t2 = C10076o.m14390t(interfaceC24814h0Arr);
        int size2 = listM14390t2.size();
        int i18 = 0;
        while (i18 < size2) {
            c11 = c13;
            j13 = j14;
            int i19 = (int) (j11 & j13);
            int iMo30859a = ((InterfaceC24814h0) listM14390t2.get(i18)).mo30859a(c4297k2, j12, i19);
            if (i18 == C10076o.m14389s(listM14390t2) || (iMo30859a >= (i11 = this.f84418c) && i19 + iMo30859a <= i17 - i11)) {
                i10 = iMo30859a;
                long j15 = (((long) iMo30858a) << c11) | (((long) i10) & j13);
                this.f84419d.invoke(c4297k2, C0514b.m944b(j15, j11));
                return j15;
            }
            i18++;
            c13 = c11;
            j14 = j13;
        }
        c11 = c13;
        j13 = j14;
        i10 = 0;
        long j16 = (((long) iMo30858a) << c11) | (((long) i10) & j13);
        this.f84419d.invoke(c4297k2, C0514b.m944b(j16, j11));
        return j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24797Y) {
            C24797Y c24797y = (C24797Y) obj;
            if (this.f84416a == c24797y.f84416a && C19981l.m26521c(this.f84417b, c24797y.f84417b) && this.f84418c == c24797y.f84418c && C19981l.m26521c(this.f84419d, c24797y.f84419d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f84419d.hashCode() + C2084W.m3470a(this.f84418c, (this.f84417b.hashCode() + (Long.hashCode(this.f84416a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) C4293g.m6474a(this.f84416a)) + ", density=" + this.f84417b + ", verticalMargin=" + this.f84418c + ", onPositionCalculated=" + this.f84419d + ')';
    }
}
