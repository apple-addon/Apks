package p196J4;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.Objects;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.AbstractC25712M;
import p987z3.C25722a;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.o4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2757o4 extends AbstractC25712M {

    /* JADX INFO: renamed from: g */
    public static final C2757o4 f9007g;

    /* JADX INFO: renamed from: h */
    public static final Object f9008h;

    /* JADX INFO: renamed from: e */
    public final AbstractC6765E<a> f9009e;

    /* JADX INFO: renamed from: f */
    public final a f9010f;

    /* JADX INFO: renamed from: J4.o4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C25744w f9011a;

        /* JADX INFO: renamed from: b */
        public final long f9012b;

        /* JADX INFO: renamed from: c */
        public final long f9013c;

        public a(C25744w c25744w, long j10, long j11) {
            this.f9011a = c25744w;
            this.f9012b = j10;
            this.f9013c = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9012b == aVar.f9012b && this.f9011a.equals(aVar.f9011a) && this.f9013c == aVar.f9013c;
        }

        public final int hashCode() {
            long j10 = this.f9012b;
            int iHashCode = (this.f9011a.hashCode() + ((C13449BR.isDividerVisible + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31;
            long j11 = this.f9013c;
            return iHashCode + ((int) ((j11 >>> 32) ^ j11));
        }
    }

    static {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        f9007g = new C2757o4(C6809l0.f23112e, null);
        f9008h = new Object();
    }

    public C2757o4(AbstractC6765E<a> abstractC6765E, a aVar) {
        this.f9009e = abstractC6765E;
        this.f9010f = aVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: b */
    public final int mo3564b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p987z3.AbstractC25712M
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2757o4)) {
            return false;
        }
        C2757o4 c2757o4 = (C2757o4) obj;
        return Objects.equals(this.f9009e, c2757o4.f9009e) && Objects.equals(this.f9010f, c2757o4.f9010f);
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: f */
    public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
        a aVarM4562s = m4562s(i10);
        Long lValueOf = Long.valueOf(aVarM4562s.f9012b);
        long jM969N = C0519d0.m969N(aVarM4562s.f9013c);
        bVar.getClass();
        bVar.m32100i(lValueOf, null, i10, jM969N, 0L, C25722a.f88621f, false);
        return bVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: h */
    public final int mo3617h() {
        return mo3618o();
    }

    @Override // p987z3.AbstractC25712M
    public final int hashCode() {
        return Objects.hash(this.f9009e, this.f9010f);
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: l */
    public final Object mo3570l(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: m */
    public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
        a aVarM4562s = m4562s(i10);
        dVar.m32102b(f9008h, aVarM4562s.f9011a, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C16311C.TIME_UNSET, true, false, null, 0L, C0519d0.m969N(aVarM4562s.f9013c), i10, i10, 0L);
        return dVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: o */
    public final int mo3618o() {
        return this.f9009e.size() + (this.f9010f == null ? 0 : 1);
    }

    /* JADX INFO: renamed from: q */
    public final C2757o4 m4560q(int i10, List<C25744w> list) {
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        AbstractC6765E<a> abstractC6765E = this.f9009e;
        aVar.m9113e(abstractC6765E.subList(0, i10));
        for (int i11 = 0; i11 < list.size(); i11++) {
            aVar.m9111c(new a(list.get(i11), -1L, C16311C.TIME_UNSET));
        }
        aVar.m9113e(abstractC6765E.subList(i10, abstractC6765E.size()));
        return new C2757o4(aVar.m9128g(), this.f9010f);
    }

    /* JADX INFO: renamed from: r */
    public final long m4561r(int i10) {
        if (i10 < 0) {
            return -1L;
        }
        AbstractC6765E<a> abstractC6765E = this.f9009e;
        if (i10 < abstractC6765E.size()) {
            return abstractC6765E.get(i10).f9012b;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: s */
    public final a m4562s(int i10) {
        a aVar;
        AbstractC6765E<a> abstractC6765E = this.f9009e;
        return (i10 != abstractC6765E.size() || (aVar = this.f9010f) == null) ? abstractC6765E.get(i10) : aVar;
    }
}
