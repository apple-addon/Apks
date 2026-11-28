package Sb;

/* JADX INFO: renamed from: Sb.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2303v4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20516d;

    public /* synthetic */ C2303v4(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f20513a = r4
            r0.f20514b = r1
            r0.f20515c = r2
            r0.f20516d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r0 = r7.f20513a
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            com.apple.android.music.ui.modal.y0 r3 = new com.apple.android.music.ui.modal.y0
            java.lang.Object r0 = r7.f20514b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r3.<init>(r0)
            com.apple.android.music.ui.modal.O0 r1 = new com.apple.android.music.ui.modal.O0
            bi.x r2 = p042bi.x.f36258a
            java.lang.Object r0 = r7.f20515c
            r5 = r0
            com.apple.android.music.ui.modal.b1 r5 = (com.apple.android.music.ui.modal.b1) r5
            r4 = 0
            r6 = 20
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = r7.f20516d
            oi.l r7 = (p308oi.l) r7
            r7.invoke(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L27:
            Sb.w4 r0 = new Sb.w4
            java.lang.Object r1 = r7.f20516d
            O.p r1 = (O.C1768p) r1
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 3
            java.lang.Object r3 = r7.f20514b
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r0, r1)
            java.lang.Object r7 = r7.f20515c
            Sb.m4 r7 = (Sb.C2241m4) r7
            oi.a<kotlin.Unit> r7 = r7.f20317b
            if (r7 == 0) goto L44
            r7.invoke()
        L44:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
