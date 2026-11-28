package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18841c;

    public /* synthetic */ r(com.apple.android.music.library3.LibraryComposeContentFragment r1, java.util.List r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f18839a = r3
            r0.<init>()
            r0.f18840b = r1
            r0.f18841c = r2
            return
    }

    public /* synthetic */ r(p252m1.InterfaceC5434a0 r2, H0.h r3) {
            r1 = this;
            r0 = 0
            r1.f18839a = r0
            r1.<init>()
            r1.f18840b = r2
            r1.f18841c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Object r0 = r5.f18841c
            java.lang.Object r1 = r5.f18840b
            r2 = 1
            int r5 = r5.f18839a
            switch(r5) {
                case 0: goto L21;
                default: goto La;
            }
        La:
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            int r5 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            int r5 = com.apple.android.music.library3.librarypin.o.m(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            java.util.List r0 = (java.util.List) r0
            r1.v1(r0, r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L21:
            m1.N0 r6 = (p252m1.N0) r6
            O1.a r7 = (O1.a) r7
            S.w r5 = new S.w
            long r3 = r7.f14391a
            r5.<init>(r6, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            S.t r4 = new S.t
            H0.h r0 = (H0.h) r0
            r4.<init>(r0, r5)
            H0.h r5 = new H0.h
            r0 = -431986394(0xffffffffe6406926, float:-2.271585E23)
            r5.<init>(r0, r4, r2)
            java.util.List r5 = r6.S(r3, r5)
            m1.a0 r1 = (p252m1.InterfaceC5434a0) r1
            long r2 = r7.f14391a
            m1.b0 r5 = r1.h(r6, r5, r2)
            return r5
    }
}
