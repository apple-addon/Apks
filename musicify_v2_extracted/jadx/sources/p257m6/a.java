package p257m6;

import Z5.f;
import p178i6.e;
import p178i6.h;
import p178i6.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f65105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f65106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65107c;

    /* JADX INFO: renamed from: m6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0771a implements c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65108b;

        public C0771a() {
            this(0, 3);
        }

        @Override // m6.c.a
        public final c a(d dVar, h hVar) {
            if (hVar instanceof o) {
                return ((o) hVar).f59659c == f.MEMORY_CACHE ? new b(dVar, hVar) : new a(dVar, hVar, this.f65108b);
            }
            return new b(dVar, hVar);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0771a) {
                return this.f65108b == ((C0771a) obj).f65108b;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(false) + (this.f65108b * 31);
        }

        public C0771a(int i10, int i11) {
            i10 = (i11 & 1) != 0 ? 100 : i10;
            this.f65108b = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }
    }

    public a(d dVar, h hVar, int i10) {
        this.f65105a = dVar;
        this.f65106b = hVar;
        this.f65107c = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p257m6.c
    public final void a() {
        d dVar = this.f65105a;
        dVar.getClass();
        h hVar = this.f65106b;
        boolean z10 = hVar instanceof o;
        p030b6.a aVar = new p030b6.a(null, hVar.a(), hVar.b().f59611x, this.f65107c, (z10 && ((o) hVar).f59663g) ? false : true);
        if (z10) {
            dVar.a(aVar);
        } else {
            boolean z11 = hVar instanceof e;
        }
    }
}
