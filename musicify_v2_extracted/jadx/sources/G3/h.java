package G3;

import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements Comparable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f4585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4586f;

    public h(String str, long j10, long j11, long j12, File file) {
        this.f4581a = str;
        this.f4582b = j10;
        this.f4583c = j11;
        this.f4584d = file != null;
        this.f4585e = file;
        this.f4586f = j12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        String str = hVar.f4581a;
        String str2 = this.f4581a;
        if (!str2.equals(str)) {
            return str2.compareTo(hVar.f4581a);
        }
        long j10 = this.f4582b - hVar.f4582b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(this.f4582b);
        sb2.append(", ");
        return F9.k.b(this.f4583c, "]", sb2);
    }
}
