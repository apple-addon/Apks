package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.nio.ByteBuffer f36568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36569b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<java.nio.ByteBuffer> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r1, p178i6.k r2) {
                r0 = this;
                java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
                c6.c r0 = new c6.c
                r0.<init>(r1, r2)
                return r0
        }
    }

    public c(java.nio.ByteBuffer r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36568a = r1
            r0.f36569b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r4) {
            r3 = this;
            java.nio.ByteBuffer r4 = r3.f36568a
            r0 = 0
            wk.f r1 = new wk.f     // Catch: java.lang.Throwable -> L25
            r1.<init>()     // Catch: java.lang.Throwable -> L25
            r1.write(r4)     // Catch: java.lang.Throwable -> L25
            r4.position(r0)
            c6.m r4 = new c6.m
            i6.k r3 = r3.f36569b
            android.content.Context r3 = r3.f59636a
            Z5.t r0 = new Z5.t
            Z5.q r2 = new Z5.q
            r2.<init>(r3)
            r3 = 0
            r0.<init>(r1, r2, r3)
            Z5.f r1 = Z5.f.MEMORY
            r4.<init>(r0, r3, r1)
            return r4
        L25:
            r3 = move-exception
            r4.position(r0)
            throw r3
    }
}
