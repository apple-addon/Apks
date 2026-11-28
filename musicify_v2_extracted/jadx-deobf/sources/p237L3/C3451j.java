package p237L3;

import androidx.media3.exoplayer.drm.InterfaceC9207f;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p118F9.C1364j;
import p154H3.C1890f;
import p174I3.C2209b0;
import p195J3.C2491c;
import p196J4.C2654X0;
import p360R3.C4997t;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC5003z;
import p512Yf.C7992b;
import p987z3.C25739r;

/* JADX INFO: renamed from: L3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3451j implements InterfaceC4966J {

    /* JADX INFO: renamed from: a */
    public final int f11608a;

    /* JADX INFO: renamed from: b */
    public final C3454m f11609b;

    /* JADX INFO: renamed from: c */
    public int f11610c = -1;

    public C3451j(C3454m c3454m, int i10) {
        this.f11609b = c3454m;
        this.f11608a = i10;
    }

    @Override // p360R3.InterfaceC4966J
    /* JADX INFO: renamed from: a */
    public final int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
        C25739r c25739r;
        if (this.f11610c == -3) {
            c1890f.m3176a(4);
            return -4;
        }
        if (m5361c()) {
            int i11 = this.f11610c;
            C3454m c3454m = this.f11609b;
            if (!c3454m.m5376t()) {
                ArrayList<C3448g> arrayList = c3454m.f11617L;
                int i12 = 0;
                if (!arrayList.isEmpty()) {
                    int i13 = 0;
                    loop0: while (i13 < arrayList.size() - 1) {
                        int i14 = arrayList.get(i13).f11564k;
                        int length = c3454m.f11625Y.length;
                        for (int i15 = 0; i15 < length; i15++) {
                            if (c3454m.f11654q0[i15] && c3454m.f11625Y[i15].m7247w() == i14) {
                                break loop0;
                            }
                        }
                        i13++;
                    }
                    int i16 = C0519d0.f1713a;
                    if (i13 > arrayList.size() || i13 < 0) {
                        throw new IllegalArgumentException();
                    }
                    if (i13 != 0) {
                        arrayList.subList(0, i13).clear();
                    }
                    C3448g c3448g = arrayList.get(0);
                    C25739r c25739r2 = c3448g.f19352d;
                    if (!c25739r2.equals(c3454m.f11645j0)) {
                        InterfaceC5003z.a aVar = c3454m.f11661x;
                        aVar.getClass();
                        aVar.m7294a(new C2654X0(aVar, 1, new C4997t(1, c3454m.f11629b, c25739r2, c3448g.f19353e, c3448g.f19354f, C0519d0.m991e0(c3448g.f19355g), C16311C.TIME_UNSET)));
                    }
                    c3454m.f11645j0 = c25739r2;
                }
                if (arrayList.isEmpty() || arrayList.get(0).m5348c()) {
                    int iM7248x = c3454m.f11625Y[i11].m7248x(c2209b0, c1890f, i10, c3454m.f11660w0);
                    if (iM7248x == -5) {
                        C25739r c25739rM32157d = (C25739r) c2209b0.f7086b;
                        c25739rM32157d.getClass();
                        if (i11 == c3454m.f11636e0) {
                            int iM10449i1 = C7992b.m10449i1(c3454m.f11625Y[i11].m7247w());
                            while (i12 < arrayList.size() && arrayList.get(i12).f11564k != iM10449i1) {
                                i12++;
                            }
                            if (i12 < arrayList.size()) {
                                c25739r = arrayList.get(i12).f19352d;
                            } else {
                                c25739r = c3454m.f11643i0;
                                c25739r.getClass();
                            }
                            c25739rM32157d = c25739rM32157d.m32157d(c25739r);
                        }
                        c2209b0.f7086b = c25739rM32157d;
                    }
                    return iM7248x;
                }
            }
        }
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX INFO: renamed from: b */
    public final void m5360b() {
        C1255m.m2200n(this.f11610c == -1);
        C3454m c3454m = this.f11609b;
        StringBuilder sb2 = new StringBuilder("bindSampleQueueToSampleStream() trackGroupIndex: ");
        int i10 = this.f11608a;
        sb2.append(i10);
        C0550x.m1057b(sb2.toString());
        c3454m.m5371l();
        c3454m.f11651n0.getClass();
        int i11 = c3454m.f11651n0[i10];
        if (i11 != -1) {
            boolean[] zArr = c3454m.f11654q0;
            if (zArr[i11]) {
                i11 = -2;
            } else {
                zArr[i11] = true;
            }
        } else if (c3454m.f11650m0.contains(c3454m.f11649l0.m7255a(i10))) {
            i11 = -3;
        } else {
            i11 = -2;
        }
        this.f11610c = i11;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5361c() {
        int i10 = this.f11610c;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    @Override // p360R3.InterfaceC4966J
    public final boolean isReady() {
        if (this.f11610c == -3) {
            return true;
        }
        if (!m5361c()) {
            return false;
        }
        int i10 = this.f11610c;
        C3454m c3454m = this.f11609b;
        return !c3454m.m5376t() && c3454m.f11625Y[i10].m7244t(c3454m.f11660w0);
    }

    @Override // p360R3.InterfaceC4966J
    public final void maybeThrowError() throws IOException {
        int i10 = this.f11610c;
        C3454m c3454m = this.f11609b;
        if (i10 == -2) {
            c3454m.m5371l();
            throw new C3456o(C1364j.m2297c("Unable to bind a sample queue to TrackGroup with MIME type ", c3454m.f11649l0.m7255a(this.f11608a).f88475d[0].f88847o, "."));
        }
        if (i10 == -1) {
            c3454m.m5378v();
            return;
        }
        if (i10 != -3) {
            c3454m.m5378v();
            C3454m.b bVar = c3454m.f11625Y[i10];
            InterfaceC9207f interfaceC9207f = bVar.f16823h;
            if (interfaceC9207f == null || interfaceC9207f.getState() != 1) {
                return;
            }
            InterfaceC9207f.a error = bVar.f16823h.getError();
            error.getClass();
            throw error;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // p360R3.InterfaceC4966J
    public final int skipData(long j10) throws Throwable {
        C3448g next;
        Object objM3973b;
        if (!m5361c()) {
            return 0;
        }
        int i10 = this.f11610c;
        C3454m c3454m = this.f11609b;
        if (c3454m.m5376t()) {
            return 0;
        }
        C3454m.b bVar = c3454m.f11625Y[i10];
        int iM7242r = bVar.m7242r(j10, c3454m.f11660w0);
        ArrayList<C3448g> arrayList = c3454m.f11617L;
        if (arrayList == null) {
            Iterator<C3448g> it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objM3973b = next;
            } else {
                objM3973b = null;
            }
        } else if (arrayList.isEmpty()) {
            objM3973b = null;
        } else {
            objM3973b = C2491c.m3973b(1, arrayList);
        }
        C3448g c3448g = (C3448g) objM3973b;
        if (c3448g != null && !c3448g.m5348c()) {
            iM7242r = Math.min(iM7242r, c3448g.m5347b(i10) - bVar.m7240p());
        }
        bVar.m7232C(iM7242r);
        return iM7242r;
    }
}
