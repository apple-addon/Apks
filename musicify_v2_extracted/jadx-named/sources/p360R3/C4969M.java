package p360R3;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import java.util.Collections;
import java.util.List;
import p035Bd.C0354c;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.AbstractC25712M;
import p987z3.C25722a;
import p987z3.C25735n;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: R3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4969M extends AbstractC25712M {

    /* JADX INFO: renamed from: s */
    public static final Object f16850s = new Object();

    /* JADX INFO: renamed from: e */
    public final long f16851e;

    /* JADX INFO: renamed from: f */
    public final long f16852f;

    /* JADX INFO: renamed from: g */
    public final long f16853g;

    /* JADX INFO: renamed from: h */
    public final long f16854h;

    /* JADX INFO: renamed from: i */
    public final long f16855i;

    /* JADX INFO: renamed from: j */
    public final long f16856j;

    /* JADX INFO: renamed from: k */
    public final long f16857k;

    /* JADX INFO: renamed from: l */
    public final boolean f16858l;

    /* JADX INFO: renamed from: m */
    public final boolean f16859m;

    /* JADX INFO: renamed from: n */
    public final boolean f16860n;

    /* JADX INFO: renamed from: o */
    public final C0354c f16861o;

    /* JADX INFO: renamed from: p */
    public final C25744w f16862p;

    /* JADX INFO: renamed from: q */
    public final C25744w.f f16863q;

    /* JADX INFO: renamed from: r */
    public final AbstractC6765E<C25735n> f16864r;

    static {
        C25744w.c.a aVar = new C25744w.c.a();
        C25744w.e.a aVar2 = new C25744w.e.a();
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l0 = C6809l0.f23112e;
        C25744w.f.a aVar3 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        Uri uri = Uri.EMPTY;
        C1255m.m2211y(aVar2.f88991b == null || aVar2.f88990a != null);
        if (uri != null) {
            new C25744w.g(uri, null, aVar2.f88990a != null ? new C25744w.e(aVar2) : null, null, list, null, c6809l0, C16311C.TIME_UNSET);
        }
        new C25744w.d(aVar);
        new C25744w.f(aVar3);
        C25746y c25746y = C25746y.f89063L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4969M(long j10, boolean z10, boolean z11, C25744w c25744w) {
        C25744w.f fVar = z11 ? c25744w.f88927c : null;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        this(C16311C.TIME_UNSET, C16311C.TIME_UNSET, j10, j10, 0L, 0L, z10, false, false, null, c25744w, fVar, C6809l0.f23112e);
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: b */
    public final int mo3564b(Object obj) {
        return f16850s.equals(obj) ? 0 : -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: f */
    public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
        C1255m.m2205s(i10, 1);
        Object obj = z10 ? f16850s : null;
        long j10 = -this.f16856j;
        bVar.getClass();
        bVar.m32100i(null, obj, 0, this.f16854h, j10, C25722a.f88621f, false);
        return bVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: h */
    public final int mo3617h() {
        return 1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: l */
    public final Object mo3570l(int i10) {
        C1255m.m2205s(i10, 1);
        return f16850s;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: m */
    public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
        long j11;
        C1255m.m2205s(i10, 1);
        long j12 = this.f16857k;
        boolean z10 = this.f16859m;
        if (!z10 || this.f16860n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f16855i;
            if (j13 != C16311C.TIME_UNSET) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        dVar.m32103c(AbstractC25712M.d.f88444r, this.f16862p, this.f16861o, this.f16851e, this.f16852f, this.f16853g, this.f16858l, z10, this.f16863q, j11, this.f16855i, 0, 0, this.f16856j, this.f16864r);
        return dVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: o */
    public final int mo3618o() {
        return 1;
    }

    public C4969M(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10, boolean z11, boolean z12, C0354c c0354c, C25744w c25744w, C25744w.f fVar, AbstractC6765E abstractC6765E) {
        this.f16851e = j10;
        this.f16852f = j11;
        this.f16853g = C16311C.TIME_UNSET;
        this.f16854h = j12;
        this.f16855i = j13;
        this.f16856j = j14;
        this.f16857k = j15;
        this.f16858l = z10;
        this.f16859m = z11;
        this.f16860n = z12;
        this.f16861o = c0354c;
        c25744w.getClass();
        this.f16862p = c25744w;
        this.f16863q = fVar;
        this.f16864r = abstractC6765E;
    }
}
