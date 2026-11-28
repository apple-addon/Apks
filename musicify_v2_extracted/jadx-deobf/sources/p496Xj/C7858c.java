package p496Xj;

import p129G.C1477b;
import p292Nj.AbstractC4044C;

/* JADX INFO: renamed from: Xj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7858c extends C7861f {

    /* JADX INFO: renamed from: c */
    public static final C7858c f26836c;

    static {
        int i10 = C7864i.f26844c;
        int i11 = C7864i.f26845d;
        long j10 = C7864i.f26846e;
        String str = C7864i.f26842a;
        C7858c c7858c = new C7858c();
        c7858c.f26838b = new ExecutorC7856a(i10, j10, str, i11);
        f26836c = c7858c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        return i10 >= C7864i.f26844c ? this : super.mo6127v0(i10, null);
    }
}
