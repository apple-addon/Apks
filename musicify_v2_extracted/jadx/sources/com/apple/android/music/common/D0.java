package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dh.e<Throwable> f40435a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Dh.e<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D0 f40436a;

        @Override // Dh.e
        public final void accept(Throwable th2) throws Throwable {
            Throwable th3 = th2;
            Dh.e<Throwable> eVar = this.f40436a.f40435a;
            if (eVar != null) {
                try {
                    eVar.accept(th3);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final a a() {
        a aVar = new a();
        aVar.f40436a = this;
        return aVar;
    }
}
