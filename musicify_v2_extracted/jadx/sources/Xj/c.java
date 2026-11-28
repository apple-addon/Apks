package Xj;

import Nj.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f26482c;

    static {
        int i10 = i.f26490c;
        int i11 = i.f26491d;
        long j10 = i.f26492e;
        String str = i.f26488a;
        c cVar = new c();
        cVar.f26484b = new a(i10, j10, str, i11);
        f26482c = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // Nj.C
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // Nj.C
    public final C v0(int i10, String str) {
        G.b.f(i10);
        return i10 >= i.f26490c ? this : super.v0(i10, null);
    }
}
