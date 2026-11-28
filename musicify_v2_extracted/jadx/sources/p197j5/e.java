package p197j5;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60194d;

    public e(int i10, int i11, String from, String to) {
        l.g(from, "from");
        l.g(to, "to");
        this.f60191a = i10;
        this.f60192b = i11;
        this.f60193c = from;
        this.f60194d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(e eVar) {
        e other = eVar;
        l.g(other, "other");
        int i10 = this.f60191a - other.f60191a;
        return i10 == 0 ? this.f60192b - other.f60192b : i10;
    }
}
