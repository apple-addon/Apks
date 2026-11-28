package J4;

import com.apple.android.music.playback.BR;
import java.util.List;
import java.util.Objects;
import p509z3.C7038a;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends p509z3.M {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o4 f8900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f8901h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uf.E<a> f8902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f8903f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7059w f8904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8906c;

        public a(C7059w c7059w, long j10, long j11) {
            this.f8904a = c7059w;
            this.f8905b = j10;
            this.f8906c = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8905b == aVar.f8905b && this.f8904a.equals(aVar.f8904a) && this.f8906c == aVar.f8906c;
        }

        public final int hashCode() {
            long j10 = this.f8905b;
            int iHashCode = (this.f8904a.hashCode() + ((BR.isDividerVisible + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31;
            long j11 = this.f8906c;
            return iHashCode + ((int) ((j11 >>> 32) ^ j11));
        }
    }

    static {
        Uf.E.b bVar = Uf.E.f22670b;
        f8900g = new o4(Uf.l0.f22820e, null);
        f8901h = new Object();
    }

    public o4(Uf.E<a> e10, a aVar) {
        this.f8902e = e10;
        this.f8903f = aVar;
    }

    @Override // p509z3.M
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p509z3.M
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return Objects.equals(this.f8902e, o4Var.f8902e) && Objects.equals(this.f8903f, o4Var.f8903f);
    }

    @Override // p509z3.M
    public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
        a aVarS = s(i10);
        Long lValueOf = Long.valueOf(aVarS.f8905b);
        long jN = C3.d0.N(aVarS.f8906c);
        bVar.getClass();
        bVar.i(lValueOf, null, i10, jN, 0L, C7038a.f86695f, false);
        return bVar;
    }

    @Override // p509z3.M
    public final int h() {
        return o();
    }

    @Override // p509z3.M
    public final int hashCode() {
        return Objects.hash(this.f8902e, this.f8903f);
    }

    @Override // p509z3.M
    public final Object l(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p509z3.M
    public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
        a aVarS = s(i10);
        dVar.b(f8901h, aVarS.f8904a, null, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, true, false, null, 0L, C3.d0.N(aVarS.f8906c), i10, i10, 0L);
        return dVar;
    }

    @Override // p509z3.M
    public final int o() {
        return this.f8902e.size() + (this.f8903f == null ? 0 : 1);
    }

    public final o4 q(int i10, List<C7059w> list) {
        Uf.E.a aVar = new Uf.E.a();
        Uf.E<a> e10 = this.f8902e;
        aVar.e(e10.subList(0, i10));
        for (int i11 = 0; i11 < list.size(); i11++) {
            aVar.c(new a(list.get(i11), -1L, com.google.android.exoplayer2.C.TIME_UNSET));
        }
        aVar.e(e10.subList(i10, e10.size()));
        return new o4(aVar.g(), this.f8903f);
    }

    public final long r(int i10) {
        if (i10 < 0) {
            return -1L;
        }
        Uf.E<a> e10 = this.f8902e;
        if (i10 < e10.size()) {
            return e10.get(i10).f8905b;
        }
        return -1L;
    }

    public final a s(int i10) {
        a aVar;
        Uf.E<a> e10 = this.f8902e;
        return (i10 != e10.size() || (aVar = this.f8903f) == null) ? e10.get(i10) : aVar;
    }
}
