package D3;

import C3.K;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2547a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f2549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f2550d;

        public a(int i10, long j10) {
            super(i10);
            this.f2548b = j10;
            this.f2549c = new ArrayList();
            this.f2550d = new ArrayList();
        }

        public final a b(int i10) {
            ArrayList arrayList = this.f2550d;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) arrayList.get(i11);
                if (aVar.f2547a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        public final b c(int i10) {
            ArrayList arrayList = this.f2549c;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) arrayList.get(i11);
                if (bVar.f2547a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // D3.d
        public final String toString() {
            return d.a(this.f2547a) + " leaves: " + Arrays.toString(this.f2549c.toArray()) + " containers: " + Arrays.toString(this.f2550d.toArray());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f2551b;

        public b(int i10, K k10) {
            super(i10);
            this.f2551b = k10;
        }
    }

    public d(int i10) {
        this.f2547a = i10;
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return a(this.f2547a);
    }
}
