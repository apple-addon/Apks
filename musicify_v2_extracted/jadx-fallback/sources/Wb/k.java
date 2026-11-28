package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24914c;

    public /* synthetic */ k(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f24912a = r2
            r0.f24913b = r1
            r0.f24914c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f24912a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f24913b
            la.d r0 = (p242la.C5328d) r0
            Ba.X r0 = r0.f63895d
            java.lang.Object r1 = r1.f24914c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            java.lang.Object r0 = r1.f24913b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r1 = r1.f24914c
            Wb.a r1 = (Wb.C2667a) r1
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
