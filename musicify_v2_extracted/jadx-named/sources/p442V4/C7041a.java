package p442V4;

import android.graphics.Color;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import p771n2.C20727a;

/* JADX INFO: renamed from: V4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7041a {

    /* JADX INFO: renamed from: f */
    public static final a f23758f = new a();

    /* JADX INFO: renamed from: a */
    public final int[] f23759a;

    /* JADX INFO: renamed from: b */
    public final int[] f23760b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f23761c;

    /* JADX INFO: renamed from: d */
    public final C7042b.c[] f23762d;

    /* JADX INFO: renamed from: e */
    public final float[] f23763e = new float[3];

    /* JADX INFO: renamed from: V4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Comparator<b> {
        @Override // java.util.Comparator
        public final int compare(b bVar, b bVar2) {
            return bVar2.m9547b() - bVar.m9547b();
        }
    }

    /* JADX INFO: renamed from: V4.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a */
        public final int f23764a;

        /* JADX INFO: renamed from: b */
        public int f23765b;

        /* JADX INFO: renamed from: c */
        public int f23766c;

        /* JADX INFO: renamed from: d */
        public int f23767d;

        /* JADX INFO: renamed from: e */
        public int f23768e;

        /* JADX INFO: renamed from: f */
        public int f23769f;

        /* JADX INFO: renamed from: g */
        public int f23770g;

        /* JADX INFO: renamed from: h */
        public int f23771h;

        /* JADX INFO: renamed from: i */
        public int f23772i;

        public b(int i10, int i11) {
            this.f23764a = i10;
            this.f23765b = i11;
            m9546a();
        }

        /* JADX INFO: renamed from: a */
        public final void m9546a() {
            C7041a c7041a = C7041a.this;
            int[] iArr = c7041a.f23759a;
            int[] iArr2 = c7041a.f23760b;
            int i10 = Log.LOG_LEVEL_OFF;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE;
            int i14 = 0;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = this.f23764a; i17 <= this.f23765b; i17++) {
                int i18 = iArr[i17];
                i14 += iArr2[i18];
                int i19 = (i18 >> 10) & 31;
                int i20 = (i18 >> 5) & 31;
                int i21 = i18 & 31;
                if (i19 > i11) {
                    i11 = i19;
                }
                if (i19 < i10) {
                    i10 = i19;
                }
                if (i20 > i12) {
                    i12 = i20;
                }
                if (i20 < i15) {
                    i15 = i20;
                }
                if (i21 > i13) {
                    i13 = i21;
                }
                if (i21 < i16) {
                    i16 = i21;
                }
            }
            this.f23767d = i10;
            this.f23768e = i11;
            this.f23769f = i15;
            this.f23770g = i12;
            this.f23771h = i16;
            this.f23772i = i13;
            this.f23766c = i14;
        }

        /* JADX INFO: renamed from: b */
        public final int m9547b() {
            return ((this.f23772i - this.f23771h) + 1) * ((this.f23770g - this.f23769f) + 1) * ((this.f23768e - this.f23767d) + 1);
        }
    }

    public C7041a(int[] iArr, int i10, C7042b.c[] cVarArr) {
        b bVar;
        int i11;
        int i12 = 1;
        this.f23762d = cVarArr;
        int[] iArr2 = new int[32768];
        this.f23760b = iArr2;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            int iM9545b = m9545b(Color.blue(i14), 8, 5) | (m9545b(Color.red(i14), 8, 5) << 10) | (m9545b(Color.green(i14), 8, 5) << 5);
            iArr[i13] = iM9545b;
            iArr2[iM9545b] = iArr2[iM9545b] + 1;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 32768; i16++) {
            if (iArr2[i16] > 0) {
                int iRgb = Color.rgb(m9545b((i16 >> 10) & 31, 5, 8), m9545b((i16 >> 5) & 31, 5, 8), m9545b(i16 & 31, 5, 8));
                ThreadLocal<double[]> threadLocal = C20727a.f67324a;
                int iRed = Color.red(iRgb);
                int iGreen = Color.green(iRgb);
                int iBlue = Color.blue(iRgb);
                float[] fArr = this.f23763e;
                C20727a.m27285a(iRed, iGreen, iBlue, fArr);
                C7042b.c[] cVarArr2 = this.f23762d;
                if (cVarArr2 != null && cVarArr2.length > 0) {
                    for (C7042b.c cVar : cVarArr2) {
                        if (!cVar.mo9548a(fArr)) {
                            iArr2[i16] = 0;
                            break;
                        }
                    }
                }
            }
            if (iArr2[i16] > 0) {
                i15++;
            }
        }
        int[] iArr3 = new int[i15];
        this.f23759a = iArr3;
        int i17 = 0;
        for (int i18 = 0; i18 < 32768; i18++) {
            if (iArr2[i18] > 0) {
                iArr3[i17] = i18;
                i17++;
            }
        }
        if (i15 <= i10) {
            this.f23761c = new ArrayList();
            for (int i19 = 0; i19 < i15; i19++) {
                int i20 = iArr3[i19];
                this.f23761c.add(new C7042b.d(Color.rgb(m9545b((i20 >> 10) & 31, 5, 8), m9545b((i20 >> 5) & 31, 5, 8), m9545b(i20 & 31, 5, 8)), iArr2[i20]));
            }
            return;
        }
        PriorityQueue<b> priorityQueue = new PriorityQueue(i10, f23758f);
        priorityQueue.offer(new b(0, this.f23759a.length - 1));
        while (priorityQueue.size() < i10 && (bVar = (b) priorityQueue.poll()) != null) {
            int i21 = bVar.f23765b;
            int iMin = bVar.f23764a;
            if ((i21 + 1) - iMin <= i12) {
                break;
            }
            if ((i21 + 1) - iMin <= i12) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i22 = bVar.f23768e - bVar.f23767d;
            int i23 = bVar.f23770g - bVar.f23769f;
            int i24 = bVar.f23772i - bVar.f23771h;
            int i25 = (i22 < i23 || i22 < i24) ? (i23 < i22 || i23 < i24) ? -1 : -2 : -3;
            C7041a c7041a = C7041a.this;
            int[] iArr4 = c7041a.f23759a;
            m9544a(i25, iArr4, iMin, i21);
            Arrays.sort(iArr4, iMin, bVar.f23765b + i12);
            m9544a(i25, iArr4, iMin, bVar.f23765b);
            int i26 = bVar.f23766c / 2;
            int i27 = 0;
            int i28 = iMin;
            while (true) {
                int i29 = bVar.f23765b;
                if (i28 > i29) {
                    i11 = i12;
                    break;
                }
                i11 = i12;
                i27 += c7041a.f23760b[iArr4[i28]];
                if (i27 >= i26) {
                    iMin = Math.min(i29 - 1, i28);
                    break;
                } else {
                    i28++;
                    i12 = i11;
                }
            }
            b bVar2 = c7041a.new b(iMin + 1, bVar.f23765b);
            bVar.f23765b = iMin;
            bVar.m9546a();
            priorityQueue.offer(bVar2);
            priorityQueue.offer(bVar);
            i12 = i11;
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (b bVar3 : priorityQueue) {
            C7041a c7041a2 = C7041a.this;
            int[] iArr5 = c7041a2.f23759a;
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            for (int i34 = bVar3.f23764a; i34 <= bVar3.f23765b; i34++) {
                int i35 = iArr5[i34];
                int i36 = c7041a2.f23760b[i35];
                i31 += i36;
                i30 = (((i35 >> 10) & 31) * i36) + i30;
                i32 = (((i35 >> 5) & 31) * i36) + i32;
                i33 += i36 * (i35 & 31);
            }
            float f10 = i31;
            C7042b.d dVar = new C7042b.d(Color.rgb(m9545b(Math.round(i30 / f10), 5, 8), m9545b(Math.round(i32 / f10), 5, 8), m9545b(Math.round(i33 / f10), 5, 8)), i31);
            float[] fArrM9551b = dVar.m9551b();
            C7042b.c[] cVarArr3 = this.f23762d;
            if (cVarArr3 != null && cVarArr3.length > 0) {
                int length = cVarArr3.length;
                int i37 = 0;
                while (true) {
                    if (i37 < length) {
                        if (!cVarArr3[i37].mo9548a(fArrM9551b)) {
                            break;
                        } else {
                            i37++;
                        }
                    }
                }
            }
            arrayList.add(dVar);
        }
        this.f23761c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m9544a(int i10, int[] iArr, int i11, int i12) {
        if (i10 == -2) {
            while (i11 <= i12) {
                int i13 = iArr[i11];
                iArr[i11] = (i13 & 31) | (((i13 >> 5) & 31) << 10) | (((i13 >> 10) & 31) << 5);
                i11++;
            }
            return;
        }
        if (i10 != -1) {
            return;
        }
        while (i11 <= i12) {
            int i14 = iArr[i11];
            iArr[i11] = ((i14 >> 10) & 31) | ((i14 & 31) << 10) | (((i14 >> 5) & 31) << 5);
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m9545b(int i10, int i11, int i12) {
        return (i12 > i11 ? i10 << (i12 - i11) : i10 >> (i11 - i12)) & ((1 << i12) - 1);
    }
}
