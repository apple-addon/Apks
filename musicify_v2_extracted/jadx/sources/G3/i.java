package G3;

import J3.C;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeSet<s> f4589c = new TreeSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<a> f4590d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f4591e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4593b;

        public a(long j10, long j11) {
            this.f4592a = j10;
            this.f4593b = j11;
        }
    }

    public i(int i10, String str, m mVar) {
        this.f4587a = i10;
        this.f4588b = str;
        this.f4591e = mVar;
    }

    public final boolean a(long j10, long j11) {
        int i10 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f4590d;
            if (i10 >= arrayList.size()) {
                return false;
            }
            a aVar = arrayList.get(i10);
            long j12 = aVar.f4593b;
            long j13 = aVar.f4592a;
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
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f4587a == iVar.f4587a && this.f4588b.equals(iVar.f4588b) && this.f4589c.equals(iVar.f4589c) && this.f4591e.equals(iVar.f4591e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4591e.hashCode() + C.a(this.f4587a * 31, 31, this.f4588b);
    }
}
