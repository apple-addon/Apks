package p069D3;

import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;

/* JADX INFO: renamed from: D3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0776d {

    /* JADX INFO: renamed from: a */
    public final int f2546a;

    /* JADX INFO: renamed from: D3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0776d {

        /* JADX INFO: renamed from: b */
        public final long f2547b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f2548c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f2549d;

        public a(int i10, long j10) {
            super(i10);
            this.f2547b = j10;
            this.f2548c = new ArrayList();
            this.f2549d = new ArrayList();
        }

        /* JADX INFO: renamed from: b */
        public final a m1408b(int i10) {
            ArrayList arrayList = this.f2549d;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) arrayList.get(i11);
                if (aVar.f2546a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final b m1409c(int i10) {
            ArrayList arrayList = this.f2548c;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) arrayList.get(i11);
                if (bVar.f2546a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p069D3.AbstractC0776d
        public final String toString() {
            return AbstractC0776d.m1407a(this.f2546a) + " leaves: " + Arrays.toString(this.f2548c.toArray()) + " containers: " + Arrays.toString(this.f2549d.toArray());
        }
    }

    /* JADX INFO: renamed from: D3.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0776d {

        /* JADX INFO: renamed from: b */
        public final C0497K f2550b;

        public b(int i10, C0497K c0497k) {
            super(i10);
            this.f2550b = c0497k;
        }
    }

    public AbstractC0776d(int i10) {
        this.f2546a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m1407a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return m1407a(this.f2546a);
    }
}
