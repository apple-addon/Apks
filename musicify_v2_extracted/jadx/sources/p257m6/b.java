package p257m6;

import p178i6.e;
import p178i6.h;
import p178i6.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f65109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f65110b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c.a {
        @Override // m6.c.a
        public final c a(d dVar, h hVar) {
            return new b(dVar, hVar);
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }

        public final int hashCode() {
            return a.class.hashCode();
        }
    }

    public b(d dVar, h hVar) {
        this.f65109a = dVar;
        this.f65110b = hVar;
    }

    @Override // p257m6.c
    public final void a() {
        h hVar = this.f65110b;
        boolean z10 = hVar instanceof o;
        d dVar = this.f65109a;
        if (z10) {
            dVar.a(((o) hVar).f59657a);
        } else if (hVar instanceof e) {
            hVar.getClass();
            dVar.getClass();
        }
    }
}
