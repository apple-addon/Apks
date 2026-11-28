package p811p4;

import com.google.android.exoplayer2.C16311C;
import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0506U;
import p686i4.C19090a;
import p987z3.C25747z;

/* JADX INFO: renamed from: p4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21512c extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C0497K f69772b;

    /* JADX INFO: renamed from: c */
    public final C0495I f69773c;

    /* JADX INFO: renamed from: d */
    public C0506U f69774d;

    public C21512c() {
        super(19);
        this.f69772b = new C0497K();
        this.f69773c = new C0495I();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: K0 */
    public final C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer) {
        C25747z.a c21514e;
        long j10;
        long j11;
        C0506U c0506u = this.f69774d;
        if (c0506u != null) {
            long j12 = c19090a.f61123j;
            synchronized (c0506u) {
                j11 = c0506u.f1688b;
            }
            if (j12 != j11) {
                C0506U c0506u2 = new C0506U(c19090a.f6120f);
                this.f69774d = c0506u2;
                c0506u2.m929a(c19090a.f6120f - c19090a.f61123j);
            }
        } else {
            C0506U c0506u3 = new C0506U(c19090a.f6120f);
            this.f69774d = c0506u3;
            c0506u3.m929a(c19090a.f6120f - c19090a.f61123j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C0497K c0497k = this.f69772b;
        c0497k.m881L(bArrArray, iLimit);
        C0495I c0495i = this.f69773c;
        c0495i.m860l(bArrArray, iLimit);
        c0495i.m863o(39);
        long jM855g = (((long) c0495i.m855g(1)) << 32) | ((long) c0495i.m855g(32));
        c0495i.m863o(20);
        int iM855g = c0495i.m855g(12);
        int iM855g2 = c0495i.m855g(8);
        c0497k.m884O(14);
        if (iM855g2 == 0) {
            c21514e = new C21514e();
        } else if (iM855g2 == 255) {
            long jM872C = c0497k.m872C();
            int i10 = iM855g - 4;
            c0497k.m892k(new byte[i10], 0, i10);
            c21514e = new C21510a(jM872C, jM855g);
        } else if (iM855g2 == 4) {
            int iM870A = c0497k.m870A();
            ArrayList arrayList = new ArrayList(iM870A);
            for (int i11 = 0; i11 < iM870A; i11++) {
                c0497k.m872C();
                boolean z10 = (c0497k.m870A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z10) {
                    int iM870A2 = c0497k.m870A();
                    boolean z11 = (iM870A2 & 64) != 0;
                    boolean z12 = (iM870A2 & 32) != 0;
                    if (z11) {
                        c0497k.m872C();
                    }
                    if (!z11) {
                        int iM870A3 = c0497k.m870A();
                        ArrayList arrayList3 = new ArrayList(iM870A3);
                        for (int i12 = 0; i12 < iM870A3; i12++) {
                            c0497k.m870A();
                            c0497k.m872C();
                            arrayList3.add(new C21515f.a());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z12) {
                        c0497k.m870A();
                        c0497k.m872C();
                    }
                    c0497k.m877H();
                    c0497k.m870A();
                    c0497k.m870A();
                }
                arrayList.add(new C21515f.b(arrayList2));
            }
            c21514e = new C21515f(arrayList);
        } else if (iM855g2 == 5) {
            C0506U c0506u4 = this.f69774d;
            c0497k.m872C();
            boolean z13 = (c0497k.m870A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z13) {
                j10 = C16311C.TIME_UNSET;
            } else {
                int iM870A4 = c0497k.m870A();
                boolean z14 = (iM870A4 & 64) != 0;
                boolean z15 = (32 & iM870A4) != 0;
                boolean z16 = (iM870A4 & 16) != 0;
                long jM28206b = (!z14 || z16) ? C16311C.TIME_UNSET : C21516g.m28206b(jM855g, c0497k);
                if (!z14) {
                    int iM870A5 = c0497k.m870A();
                    ArrayList arrayList4 = new ArrayList(iM870A5);
                    for (int i13 = 0; i13 < iM870A5; i13++) {
                        c0497k.m870A();
                        c0506u4.m930b(!z16 ? C21516g.m28206b(jM855g, c0497k) : C16311C.TIME_UNSET);
                        arrayList4.add(new C21513d.a());
                    }
                    list = arrayList4;
                }
                if (z15) {
                    c0497k.m870A();
                    c0497k.m872C();
                }
                c0497k.m877H();
                c0497k.m870A();
                c0497k.m870A();
                j10 = jM28206b;
            }
            c21514e = new C21513d(list, j10, c0506u4.m930b(j10));
        } else if (iM855g2 != 6) {
            c21514e = null;
        } else {
            C0506U c0506u5 = this.f69774d;
            long jM28206b2 = C21516g.m28206b(jM855g, c0497k);
            c21514e = new C21516g(jM28206b2, c0506u5.m930b(jM28206b2));
        }
        return c21514e == null ? new C25747z(new C25747z.a[0]) : new C25747z(c21514e);
    }
}
