package p807p0;

import com.apple.android.music.library3.librarypin.C13018p;
import p195J3.C2533x;
import p985z1.C25659Q;

/* JADX INFO: renamed from: p0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21297B {

    /* JADX INFO: renamed from: a */
    public final int f69171a;

    /* JADX INFO: renamed from: b */
    public final int f69172b;

    /* JADX INFO: renamed from: c */
    public final int f69173c;

    /* JADX INFO: renamed from: d */
    public final C25659Q f69174d;

    public C21297B(int i10, int i11, int i12, C25659Q c25659q) {
        this.f69171a = i10;
        this.f69172b = i11;
        this.f69173c = i12;
        this.f69174d = c25659q;
    }

    /* JADX INFO: renamed from: a */
    public final C21300D.a m28056a(int i10) {
        return new C21300D.a(C13018p.m16746i(this.f69174d, i10), i10, 1L);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=1, range=(");
        int i10 = this.f69171a;
        sb2.append(i10);
        sb2.append('-');
        C25659Q c25659q = this.f69174d;
        sb2.append(C13018p.m16746i(c25659q, i10));
        sb2.append(',');
        int i11 = this.f69172b;
        sb2.append(i11);
        sb2.append('-');
        sb2.append(C13018p.m16746i(c25659q, i11));
        sb2.append("), prevOffset=");
        return C2533x.m4043d(sb2, this.f69173c, ')');
    }
}
