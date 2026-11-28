package p008a6;

import wk.C6719i;
import wk.l;
import wk.t;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p008a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f28818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a6.b f28819b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a6.b.a f28820a;

        public a(a6.b.a aVar) {
            this.f28820a = aVar;
        }

        public final b a() {
            a6.b.c cVarC;
            a6.b.a aVar = this.f28820a;
            p008a6.b bVar = p008a6.b.this;
            synchronized (bVar) {
                aVar.a(true);
                cVarC = bVar.c(aVar.f28796a.f28800a);
            }
            if (cVarC != null) {
                return new b(cVarC);
            }
            return null;
        }

        public final z b() {
            return this.f28820a.b(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a6.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a6.b.c f28821a;

        public b(a6.b.c cVar) {
            this.f28821a = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f28821a.close();
        }

        @Override // a6.a.b
        public final z getData() {
            a6.b.c cVar = this.f28821a;
            if (cVar.f28810b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return cVar.f28809a.f28802c.get(1);
        }

        @Override // a6.a.b
        public final z getMetadata() {
            a6.b.c cVar = this.f28821a;
            if (cVar.f28810b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return cVar.f28809a.f28802c.get(0);
        }

        @Override // a6.a.b
        public final a r0() {
            a6.b.a aVarB;
            a6.b.c cVar = this.f28821a;
            p008a6.b bVar = p008a6.b.this;
            synchronized (bVar) {
                cVar.close();
                aVarB = bVar.b(cVar.f28809a.f28800a);
            }
            if (aVarB != null) {
                return new a(aVarB);
            }
            return null;
        }
    }

    public f(long j10, Xj.b bVar, t tVar, z zVar) {
        this.f28818a = tVar;
        this.f28819b = new p008a6.b(j10, bVar, tVar, zVar);
    }

    @Override // p008a6.a
    public final a a(String str) {
        C6719i c6719i = C6719i.f82416d;
        a6.b.a aVarB = this.f28819b.b(C6719i.a.c(str).g("SHA-256").o());
        if (aVarB != null) {
            return new a(aVarB);
        }
        return null;
    }

    @Override // p008a6.a
    public final b b(String str) {
        C6719i c6719i = C6719i.f82416d;
        a6.b.c cVarC = this.f28819b.c(C6719i.a.c(str).g("SHA-256").o());
        if (cVarC != null) {
            return new b(cVarC);
        }
        return null;
    }

    @Override // p008a6.a
    public final l c() {
        return this.f28818a;
    }
}
