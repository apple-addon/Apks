package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dh.e<java.lang.Throwable> f40435a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Dh.e<java.lang.Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.D0 f40436a;

        @Override // Dh.e
        public final void accept(java.lang.Throwable r1) throws java.lang.Throwable {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.apple.android.music.common.D0 r0 = r0.f40436a
                Dh.e<java.lang.Throwable> r0 = r0.f40435a
                if (r0 == 0) goto Lb
                r0.accept(r1)     // Catch: java.lang.Throwable -> Lb
            Lb:
                return
        }
    }

    public final com.apple.android.music.common.D0.a a() {
            r1 = this;
            com.apple.android.music.common.D0$a r0 = new com.apple.android.music.common.D0$a
            r0.<init>()
            r0.f40436a = r1
            return r0
    }
}
