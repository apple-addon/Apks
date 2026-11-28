package L3;

import C3.C1005x;
import C3.d0;
import I3.C1281b0;
import J3.C1330c;
import J4.X0;
import R3.C1869t;
import R3.J;
import R3.z;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f11478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11479c = -1;

    public j(m mVar, int i10) {
        this.f11478b = mVar;
        this.f11477a = i10;
    }

    @Override // R3.J
    public final int a(C1281b0 c1281b0, H3.f fVar, int i10) {
        r rVar;
        if (this.f11479c == -3) {
            fVar.a(4);
            return -4;
        }
        if (c()) {
            int i11 = this.f11479c;
            m mVar = this.f11478b;
            if (!mVar.t()) {
                ArrayList<g> arrayList = mVar.f11486L;
                int i12 = 0;
                if (!arrayList.isEmpty()) {
                    int i13 = 0;
                    loop0: while (i13 < arrayList.size() - 1) {
                        int i14 = arrayList.get(i13).f11436k;
                        int length = mVar.f11494Y.length;
                        for (int i15 = 0; i15 < length; i15++) {
                            if (mVar.f11522q0[i15] && mVar.f11494Y[i15].w() == i14) {
                                break loop0;
                            }
                        }
                        i13++;
                    }
                    int i16 = d0.f1720a;
                    if (i13 > arrayList.size() || i13 < 0) {
                        throw new IllegalArgumentException();
                    }
                    if (i13 != 0) {
                        arrayList.subList(0, i13).clear();
                    }
                    g gVar = arrayList.get(0);
                    r rVar2 = gVar.f19107d;
                    if (!rVar2.equals(mVar.f11514j0)) {
                        z.a aVar = mVar.f11529x;
                        aVar.getClass();
                        aVar.a(new X0(aVar, 1, new C1869t(1, mVar.f11498b, rVar2, gVar.f19108e, gVar.f19109f, d0.e0(gVar.f19110g), C.TIME_UNSET)));
                    }
                    mVar.f11514j0 = rVar2;
                }
                if (arrayList.isEmpty() || arrayList.get(0).c()) {
                    int iX = mVar.f11494Y[i11].x(c1281b0, fVar, i10, mVar.f11528w0);
                    if (iX == -5) {
                        r rVarD = (r) c1281b0.f7018b;
                        rVarD.getClass();
                        if (i11 == mVar.f11505e0) {
                            int iI1 = Yf.b.i1(mVar.f11494Y[i11].w());
                            while (i12 < arrayList.size() && arrayList.get(i12).f11436k != iI1) {
                                i12++;
                            }
                            if (i12 < arrayList.size()) {
                                rVar = arrayList.get(i12).f19107d;
                            } else {
                                rVar = mVar.f11512i0;
                                rVar.getClass();
                            }
                            rVarD = rVarD.d(rVar);
                        }
                        c1281b0.f7018b = rVarD;
                    }
                    return iX;
                }
            }
        }
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    public final void b() {
        F3.m.n(this.f11479c == -1);
        m mVar = this.f11478b;
        StringBuilder sb2 = new StringBuilder("bindSampleQueueToSampleStream() trackGroupIndex: ");
        int i10 = this.f11477a;
        sb2.append(i10);
        C1005x.b(sb2.toString());
        mVar.l();
        mVar.f11519n0.getClass();
        int i11 = mVar.f11519n0[i10];
        if (i11 != -1) {
            boolean[] zArr = mVar.f11522q0;
            if (zArr[i11]) {
                i11 = -2;
            } else {
                zArr[i11] = true;
            }
        } else if (mVar.f11518m0.contains(mVar.f11517l0.a(i10))) {
            i11 = -3;
        } else {
            i11 = -2;
        }
        this.f11479c = i11;
    }

    public final boolean c() {
        int i10 = this.f11479c;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    @Override // R3.J
    public final boolean isReady() {
        if (this.f11479c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i10 = this.f11479c;
        m mVar = this.f11478b;
        return !mVar.t() && mVar.f11494Y[i10].t(mVar.f11528w0);
    }

    @Override // R3.J
    public final void maybeThrowError() throws IOException {
        int i10 = this.f11479c;
        m mVar = this.f11478b;
        if (i10 == -2) {
            mVar.l();
            throw new o(F9.j.c("Unable to bind a sample queue to TrackGroup with MIME type ", mVar.f11517l0.a(this.f11477a).f86553d[0].f86915o, "."));
        }
        if (i10 == -1) {
            mVar.v();
            return;
        }
        if (i10 != -3) {
            mVar.v();
            m.b bVar = mVar.f11494Y[i10];
            androidx.media3.exoplayer.drm.f fVar = bVar.f16618h;
            if (fVar == null || fVar.getState() != 1) {
                return;
            }
            androidx.media3.exoplayer.drm.f.a error = bVar.f16618h.getError();
            error.getClass();
            throw error;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // R3.J
    public final int skipData(long j10) throws Throwable {
        g next;
        Object objB;
        if (!c()) {
            return 0;
        }
        int i10 = this.f11479c;
        m mVar = this.f11478b;
        if (mVar.t()) {
            return 0;
        }
        m.b bVar = mVar.f11494Y[i10];
        int iR = bVar.r(j10, mVar.f11528w0);
        ArrayList<g> arrayList = mVar.f11486L;
        if (arrayList == null) {
            Iterator<g> it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objB = next;
            } else {
                objB = null;
            }
        } else if (arrayList.isEmpty()) {
            objB = null;
        } else {
            objB = C1330c.b(1, arrayList);
        }
        g gVar = (g) objB;
        if (gVar != null && !gVar.c()) {
            iR = Math.min(iR, gVar.b(i10) - bVar.p());
        }
        bVar.C(iR);
        return iR;
    }
}
