package p311p0;

import J3.C1366x;
import com.apple.android.music.library3.librarypin.p;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f67494d;

    public B(int i10, int i11, int i12, Q q2) {
        this.f67491a = i10;
        this.f67492b = i11;
        this.f67493c = i12;
        this.f67494d = q2;
    }

    public final D.a a(int i10) {
        return new D.a(p.i(this.f67494d, i10), i10, 1L);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=1, range=(");
        int i10 = this.f67491a;
        sb2.append(i10);
        sb2.append('-');
        Q q2 = this.f67494d;
        sb2.append(p.i(q2, i10));
        sb2.append(',');
        int i11 = this.f67492b;
        sb2.append(i11);
        sb2.append('-');
        sb2.append(p.i(q2, i11));
        sb2.append("), prevOffset=");
        return C1366x.d(sb2, this.f67493c, ')');
    }
}
