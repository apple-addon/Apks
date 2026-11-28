package p315p4;

import C3.I;
import C3.K;
import C3.U;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p082de.AbstractC4927f;
import p176i4.a;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f68085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f68086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U f68087d;

    public c() {
        super(19);
        this.f68085b = new K();
        this.f68086c = new I();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // p082de.AbstractC4927f
    public final z K0(a aVar, ByteBuffer byteBuffer) {
        z.a eVar;
        long j10;
        long j11;
        U u9 = this.f68087d;
        if (u9 != null) {
            long j12 = aVar.f59560j;
            synchronized (u9) {
                j11 = u9.f1695b;
            }
            if (j12 != j11) {
                U u10 = new U(aVar.f6070f);
                this.f68087d = u10;
                u10.a(aVar.f6070f - aVar.f59560j);
            }
        } else {
            U u11 = new U(aVar.f6070f);
            this.f68087d = u11;
            u11.a(aVar.f6070f - aVar.f59560j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        K k10 = this.f68085b;
        k10.L(bArrArray, iLimit);
        I i10 = this.f68086c;
        i10.l(bArrArray, iLimit);
        i10.o(39);
        long jG = (((long) i10.g(1)) << 32) | ((long) i10.g(32));
        i10.o(20);
        int iG = i10.g(12);
        int iG2 = i10.g(8);
        k10.O(14);
        if (iG2 == 0) {
            eVar = new e();
        } else if (iG2 == 255) {
            long jC = k10.C();
            int i11 = iG - 4;
            k10.k(new byte[i11], 0, i11);
            eVar = new a(jC, jG);
        } else if (iG2 == 4) {
            int iA = k10.A();
            ArrayList arrayList = new ArrayList(iA);
            for (int i12 = 0; i12 < iA; i12++) {
                k10.C();
                boolean z10 = (k10.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z10) {
                    int iA2 = k10.A();
                    boolean z11 = (iA2 & 64) != 0;
                    boolean z12 = (iA2 & 32) != 0;
                    if (z11) {
                        k10.C();
                    }
                    if (!z11) {
                        int iA3 = k10.A();
                        ArrayList arrayList3 = new ArrayList(iA3);
                        for (int i13 = 0; i13 < iA3; i13++) {
                            k10.A();
                            k10.C();
                            arrayList3.add(new f.a());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z12) {
                        k10.A();
                        k10.C();
                    }
                    k10.H();
                    k10.A();
                    k10.A();
                }
                arrayList.add(new f.b(arrayList2));
            }
            eVar = new f(arrayList);
        } else if (iG2 == 5) {
            U u12 = this.f68087d;
            k10.C();
            boolean z13 = (k10.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z13) {
                j10 = C.TIME_UNSET;
            } else {
                int iA4 = k10.A();
                boolean z14 = (iA4 & 64) != 0;
                boolean z15 = (32 & iA4) != 0;
                boolean z16 = (iA4 & 16) != 0;
                long jB = (!z14 || z16) ? C.TIME_UNSET : g.b(jG, k10);
                if (!z14) {
                    int iA5 = k10.A();
                    ArrayList arrayList4 = new ArrayList(iA5);
                    for (int i14 = 0; i14 < iA5; i14++) {
                        k10.A();
                        u12.b(!z16 ? g.b(jG, k10) : C.TIME_UNSET);
                        arrayList4.add(new d.a());
                    }
                    list = arrayList4;
                }
                if (z15) {
                    k10.A();
                    k10.C();
                }
                k10.H();
                k10.A();
                k10.A();
                j10 = jB;
            }
            eVar = new d(list, j10, u12.b(j10));
        } else if (iG2 != 6) {
            eVar = null;
        } else {
            U u13 = this.f68087d;
            long jB2 = g.b(jG, k10);
            eVar = new g(jB2, u13.b(jB2));
        }
        return eVar == null ? new z(new z.a[0]) : new z(eVar);
    }
}
