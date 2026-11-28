package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9710d;

    public /* synthetic */ j1(K.m1 r2, int r3, p252m1.y0 r4) {
            r1 = this;
            r0 = 0
            r1.f9707a = r0
            r1.<init>()
            r1.f9709c = r2
            r1.f9708b = r3
            r1.f9710d = r4
            return
    }

    public /* synthetic */ j1(p308oi.p r2, com.apple.android.music.mediaapi.models.internals.Relationship r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f9707a = r0
            r1.<init>()
            r1.f9709c = r2
            r1.f9710d = r3
            r1.f9708b = r4
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = r4.f9709c
            int r1 = r4.f9708b
            java.lang.Object r2 = r4.f9710d
            int r4 = r4.f9707a
            switch(r4) {
                case 0: goto L35;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.replayinapp.a r5 = (com.apple.android.music.replayinapp.a) r5
            java.lang.String r4 = "assetKind"
            kotlin.jvm.internal.l.g(r5, r4)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L21
            java.lang.String r2 = r2.getTitle()
            if (r2 != 0) goto L23
        L21:
            java.lang.String r2 = ""
        L23:
            java.lang.String r3 = "KEY_RELATIONSHIP_TITLE"
            r4.putString(r3, r2)
            java.lang.String r2 = "KEY_SHELF_INDEX"
            r4.putInt(r2, r1)
            oi.p r0 = (p308oi.p) r0
            r0.invoke(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L35:
            m1.y0$a r5 = (m1.y0.a) r5
            K.m1 r0 = (K.m1) r0
            K.p1 r4 = r0.f9745L
            z0.A0 r4 = r4.f9759a
            int r4 = r4.p()
            r3 = 0
            if (r4 >= 0) goto L45
            r4 = r3
        L45:
            if (r4 <= r1) goto L48
            goto L49
        L48:
            r1 = r4
        L49:
            int r4 = -r1
            boolean r0 = r0.f9746M
            if (r0 == 0) goto L50
            r1 = r3
            goto L51
        L50:
            r1 = r4
        L51:
            if (r0 == 0) goto L54
            goto L55
        L54:
            r4 = r3
        L55:
            m1.y0 r2 = (p252m1.y0) r2
            r0 = 1
            r5.f65024a = r0
            m1.y0.a.l(r5, r2, r1, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r5.f65024a = r3
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
