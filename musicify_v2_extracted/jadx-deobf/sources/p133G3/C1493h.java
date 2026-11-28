package p133G3;

import java.io.File;
import p118F9.C1365k;

/* JADX INFO: renamed from: G3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1493h implements Comparable<C1493h> {

    /* JADX INFO: renamed from: a */
    public final String f4602a;

    /* JADX INFO: renamed from: b */
    public final long f4603b;

    /* JADX INFO: renamed from: c */
    public final long f4604c;

    /* JADX INFO: renamed from: d */
    public final boolean f4605d;

    /* JADX INFO: renamed from: e */
    public final File f4606e;

    /* JADX INFO: renamed from: f */
    public final long f4607f;

    public C1493h(String str, long j10, long j11, long j12, File file) {
        this.f4602a = str;
        this.f4603b = j10;
        this.f4604c = j11;
        this.f4605d = file != null;
        this.f4606e = file;
        this.f4607f = j12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1493h c1493h) {
        String str = c1493h.f4602a;
        String str2 = this.f4602a;
        if (!str2.equals(str)) {
            return str2.compareTo(c1493h.f4602a);
        }
        long j10 = this.f4603b - c1493h.f4603b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(this.f4603b);
        sb2.append(", ");
        return C1365k.m2298b(this.f4604c, "]", sb2);
    }
}
