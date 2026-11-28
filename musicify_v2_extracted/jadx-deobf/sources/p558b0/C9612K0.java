package p558b0;

import bi.C10086y;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p089E1.C0964Y;
import p170I.C2084W;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20482M;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b0.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9612K0 implements InterfaceC20482M {

    /* JADX INFO: renamed from: a */
    public final C9610J1 f34803a;

    /* JADX INFO: renamed from: b */
    public final int f34804b;

    /* JADX INFO: renamed from: c */
    public final C0964Y f34805c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<C9625O1> f34806d;

    public C9612K0(C9610J1 c9610j1, int i10, C0964Y c0964y, InterfaceC21222a<C9625O1> interfaceC21222a) {
        this.f34803a = c9610j1;
        this.f34804b = i10;
        this.f34805c = c0964y;
        this.f34806d = interfaceC21222a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9612K0)) {
            return false;
        }
        C9612K0 c9612k0 = (C9612K0) obj;
        return C19981l.m26521c(this.f34803a, c9612k0.f34803a) && this.f34804b == c9612k0.f34804b && C19981l.m26521c(this.f34805c, c9612k0.f34805c) && C19981l.m26521c(this.f34806d, c9612k0.f34806d);
    }

    public final int hashCode() {
        return this.f34806d.hashCode() + ((this.f34805c.hashCode() + C2084W.m3470a(this.f34804b, this.f34803a.hashCode() * 31, 31)) * 31);
    }

    @Override // p757m1.InterfaceC20482M
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo10391o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        long j11;
        if (interfaceC20506Z.mo27069x(C4287a.m6452g(j10)) < C4287a.m6453h(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = C4287a.m6446a(j11, 0, Log.LOG_LEVEL_OFF, 0, 0, 13);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        int iMin = Math.min(abstractC20556y0Mo27057z.f66670a, C4287a.m6453h(j11));
        return interfaceC20514d0.mo9770G0(iMin, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C9609J0(this, interfaceC20514d0, abstractC20556y0Mo27057z, iMin, 0));
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f34803a + ", cursorOffset=" + this.f34804b + ", transformedText=" + this.f34805c + ", textLayoutResultProvider=" + this.f34806d + ')';
    }
}
