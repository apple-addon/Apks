package p133G3;

import java.util.ArrayList;
import java.util.TreeSet;
import p195J3.C2448C;

/* JADX INFO: renamed from: G3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1494i {

    /* JADX INFO: renamed from: a */
    public final int f4608a;

    /* JADX INFO: renamed from: b */
    public final String f4609b;

    /* JADX INFO: renamed from: c */
    public final TreeSet<C1504s> f4610c = new TreeSet<>();

    /* JADX INFO: renamed from: d */
    public final ArrayList<a> f4611d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public C1498m f4612e;

    /* JADX INFO: renamed from: G3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f4613a;

        /* JADX INFO: renamed from: b */
        public final long f4614b;

        public a(long j10, long j11) {
            this.f4613a = j10;
            this.f4614b = j11;
        }
    }

    public C1494i(int i10, String str, C1498m c1498m) {
        this.f4608a = i10;
        this.f4609b = str;
        this.f4612e = c1498m;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2564a(long j10, long j11) {
        int i10 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f4611d;
            if (i10 >= arrayList.size()) {
                return false;
            }
            a aVar = arrayList.get(i10);
            long j12 = aVar.f4614b;
            long j13 = aVar.f4613a;
            if (j12 == -1) {
                if (j10 >= j13) {
                    return true;
                }
            } else if (j11 != -1 && j13 <= j10 && j10 + j11 <= j13 + j12) {
                return true;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1494i.class == obj.getClass()) {
            C1494i c1494i = (C1494i) obj;
            if (this.f4608a == c1494i.f4608a && this.f4609b.equals(c1494i.f4609b) && this.f4610c.equals(c1494i.f4610c) && this.f4612e.equals(c1494i.f4612e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4612e.hashCode() + C2448C.m3853a(this.f4608a * 31, 31, this.f4609b);
    }
}
