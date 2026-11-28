package V4;

import android.graphics.Color;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0243a f23454f = new C0243a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f23455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f23456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f23457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V4.b.c[] f23458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f23459e = new float[3];

    /* JADX INFO: renamed from: V4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0243a implements Comparator<b> {
        @Override // java.util.Comparator
        public final int compare(b bVar, b bVar2) {
            return bVar2.b() - bVar.b();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f23463d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23464e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23465f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23466g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23467h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23468i;

        public b(int i10, int i11) {
            this.f23460a = i10;
            this.f23461b = i11;
            a();
        }

        public final void a() {
            a aVar = a.this;
            int[] iArr = aVar.f23455a;
            int[] iArr2 = aVar.f23456b;
            int i10 = Log.LOG_LEVEL_OFF;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE;
            int i14 = 0;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = this.f23460a; i17 <= this.f23461b; i17++) {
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
            this.f23463d = i10;
            this.f23464e = i11;
            this.f23465f = i15;
            this.f23466g = i12;
            this.f23467h = i16;
            this.f23468i = i13;
            this.f23462c = i14;
        }

        public final int b() {
            return ((this.f23468i - this.f23467h) + 1) * ((this.f23466g - this.f23465f) + 1) * ((this.f23464e - this.f23463d) + 1);
        }
    }

    public a(int[] iArr, int i10, V4.b.c[] cVarArr) {
        b bVar;
        int i11;
        int i12 = 1;
        this.f23458d = cVarArr;
        int[] iArr2 = new int[32768];
        this.f23456b = iArr2;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            int iB = b(Color.blue(i14), 8, 5) | (b(Color.red(i14), 8, 5) << 10) | (b(Color.green(i14), 8, 5) << 5);
            iArr[i13] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 32768; i16++) {
            if (iArr2[i16] > 0) {
                int iRgb = Color.rgb(b((i16 >> 10) & 31, 5, 8), b((i16 >> 5) & 31, 5, 8), b(i16 & 31, 5, 8));
                ThreadLocal<double[]> threadLocal = p272n2.a.f65668a;
                int iRed = Color.red(iRgb);
                int iGreen = Color.green(iRgb);
                int iBlue = Color.blue(iRgb);
                float[] fArr = this.f23459e;
                p272n2.a.a(iRed, iGreen, iBlue, fArr);
                V4.b.c[] cVarArr2 = this.f23458d;
                if (cVarArr2 != null && cVarArr2.length > 0) {
                    for (V4.b.c cVar : cVarArr2) {
                        if (!cVar.a(fArr)) {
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
        this.f23455a = iArr3;
        int i17 = 0;
        for (int i18 = 0; i18 < 32768; i18++) {
            if (iArr2[i18] > 0) {
                iArr3[i17] = i18;
                i17++;
            }
        }
        if (i15 <= i10) {
            this.f23457c = new ArrayList();
            for (int i19 = 0; i19 < i15; i19++) {
                int i20 = iArr3[i19];
                this.f23457c.add(new V4.b.d(Color.rgb(b((i20 >> 10) & 31, 5, 8), b((i20 >> 5) & 31, 5, 8), b(i20 & 31, 5, 8)), iArr2[i20]));
            }
            return;
        }
        PriorityQueue<b> priorityQueue = new PriorityQueue(i10, f23454f);
        priorityQueue.offer(new b(0, this.f23455a.length - 1));
        while (priorityQueue.size() < i10 && (bVar = (b) priorityQueue.poll()) != null) {
            int i21 = bVar.f23461b;
            int iMin = bVar.f23460a;
            if ((i21 + 1) - iMin <= i12) {
                break;
            }
            if ((i21 + 1) - iMin <= i12) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i22 = bVar.f23464e - bVar.f23463d;
            int i23 = bVar.f23466g - bVar.f23465f;
            int i24 = bVar.f23468i - bVar.f23467h;
            int i25 = (i22 < i23 || i22 < i24) ? (i23 < i22 || i23 < i24) ? -1 : -2 : -3;
            a aVar = a.this;
            int[] iArr4 = aVar.f23455a;
            a(i25, iArr4, iMin, i21);
            Arrays.sort(iArr4, iMin, bVar.f23461b + i12);
            a(i25, iArr4, iMin, bVar.f23461b);
            int i26 = bVar.f23462c / 2;
            int i27 = 0;
            int i28 = iMin;
            while (true) {
                int i29 = bVar.f23461b;
                if (i28 > i29) {
                    i11 = i12;
                    break;
                }
                i11 = i12;
                i27 += aVar.f23456b[iArr4[i28]];
                if (i27 >= i26) {
                    iMin = Math.min(i29 - 1, i28);
                    break;
                } else {
                    i28++;
                    i12 = i11;
                }
            }
            b bVar2 = aVar.new b(iMin + 1, bVar.f23461b);
            bVar.f23461b = iMin;
            bVar.a();
            priorityQueue.offer(bVar2);
            priorityQueue.offer(bVar);
            i12 = i11;
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (b bVar3 : priorityQueue) {
            a aVar2 = a.this;
            int[] iArr5 = aVar2.f23455a;
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            for (int i34 = bVar3.f23460a; i34 <= bVar3.f23461b; i34++) {
                int i35 = iArr5[i34];
                int i36 = aVar2.f23456b[i35];
                i31 += i36;
                i30 = (((i35 >> 10) & 31) * i36) + i30;
                i32 = (((i35 >> 5) & 31) * i36) + i32;
                i33 += i36 * (i35 & 31);
            }
            float f10 = i31;
            V4.b.d dVar = new V4.b.d(Color.rgb(b(Math.round(i30 / f10), 5, 8), b(Math.round(i32 / f10), 5, 8), b(Math.round(i33 / f10), 5, 8)), i31);
            float[] fArrB = dVar.b();
            V4.b.c[] cVarArr3 = this.f23458d;
            if (cVarArr3 != null && cVarArr3.length > 0) {
                int length = cVarArr3.length;
                int i37 = 0;
                while (true) {
                    if (i37 < length) {
                        if (!cVarArr3[i37].a(fArrB)) {
                            break;
                        } else {
                            i37++;
                        }
                    }
                }
            }
            arrayList.add(dVar);
        }
        this.f23457c = arrayList;
    }

    public static void a(int i10, int[] iArr, int i11, int i12) {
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

    public static int b(int i10, int i11, int i12) {
        return (i12 > i11 ? i10 << (i12 - i11) : i10 >> (i11 - i12)) & ((1 << i12) - 1);
    }
}
