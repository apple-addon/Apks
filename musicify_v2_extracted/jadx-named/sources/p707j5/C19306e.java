package p707j5;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19306e implements Comparable<C19306e> {

    /* JADX INFO: renamed from: a */
    public final int f61762a;

    /* JADX INFO: renamed from: b */
    public final int f61763b;

    /* JADX INFO: renamed from: c */
    public final String f61764c;

    /* JADX INFO: renamed from: d */
    public final String f61765d;

    public C19306e(int i10, int i11, String from, String to) {
        C19981l.m26525g(from, "from");
        C19981l.m26525g(to, "to");
        this.f61762a = i10;
        this.f61763b = i11;
        this.f61764c = from;
        this.f61765d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C19306e c19306e) {
        C19306e other = c19306e;
        C19981l.m26525g(other, "other");
        int i10 = this.f61762a - other.f61762a;
        return i10 == 0 ? this.f61763b - other.f61763b : i10;
    }
}
