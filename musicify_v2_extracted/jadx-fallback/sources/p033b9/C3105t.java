package p033b9;

/* JADX INFO: renamed from: b9.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3105t implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35563c;

    public /* synthetic */ C3105t(int r2, p252m1.y0 r3) {
            r1 = this;
            r0 = 1
            r1.f35561a = r0
            r1.<init>()
            r1.f35562b = r2
            r1.f35563c = r3
            return
    }

    public /* synthetic */ C3105t(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r2, int r3) {
            r1 = this;
            r0 = 0
            r1.f35561a = r0
            r1.<init>()
            r1.f35563c = r2
            r1.f35562b = r3
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f35562b
            java.lang.Object r1 = r4.f35563c
            int r4 = r4.f35561a
            switch(r4) {
                case 0: goto L27;
                default: goto L9;
            }
        L9:
            m1.y0$a r5 = (m1.y0.a) r5
            java.lang.String r4 = "$this$layout"
            kotlin.jvm.internal.l.g(r5, r4)
            m1.y0 r1 = (p252m1.y0) r1
            int r4 = r1.f65019a
            int r4 = r0 - r4
            float r4 = (float) r4
            r2 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 * r2
            int r4 = (int) r4
            int r3 = r1.f65020b
            int r0 = r0 - r3
            float r0 = (float) r0
            float r0 = r0 * r2
            int r0 = (int) r0
            m1.y0.a.k(r5, r1, r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L27:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            int r4 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.f43347f
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment) r1
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r4 = r1.z1()
            r4.setAnswer(r0, r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
