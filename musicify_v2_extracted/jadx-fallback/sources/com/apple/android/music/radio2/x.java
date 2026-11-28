package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.radio2.w f48252a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p073d5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio2.w f48253a;

        public a(com.apple.android.music.radio2.w r1) {
                r0 = this;
                r0.<init>()
                r0.f48253a = r1
                return
        }

        @Override // p073d5.b
        public final void a(int r1, int r2) {
                r0 = this;
                if (r1 != 0) goto La
                r1 = 1
                if (r2 != r1) goto La
                com.apple.android.music.radio2.w r0 = r0.f48253a
                r0.scrollToTop()
            La:
                return
        }

        @Override // p073d5.b
        public final void b(int r1, int r2) {
                r0 = this;
                return
        }

        @Override // p073d5.b
        public final void d(int r1, int r2, java.lang.Object r3) {
                r0 = this;
                return
        }

        @Override // p073d5.b
        public final void e(int r1, int r2) {
                r0 = this;
                return
        }
    }

    public x(com.apple.android.music.radio2.w r1) {
            r0 = this;
            r0.<init>()
            r0.f48252a = r1
            return
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(com.airbnb.epoxy.C3238o r3) {
            r2 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.radio2.w r0 = r2.f48252a
            com.apple.android.music.radio2.RadioEpoxyController r1 = r0.f48236h
            if (r1 == 0) goto Le
            r1.removeModelBuildListener(r2)
        Le:
            com.apple.android.music.radio2.x$a r2 = new com.apple.android.music.radio2.x$a
            r2.<init>(r0)
            r3.a(r2)
            return
    }
}
