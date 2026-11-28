package p033b9;

/* JADX INFO: renamed from: b9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3089c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f35486c;

    public /* synthetic */ C3089c(int r1, p308oi.l r2, boolean r3) {
            r0 = this;
            r0.f35484a = r1
            r0.f35486c = r2
            r0.f35485b = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            oi.l r0 = r2.f35486c
            boolean r1 = r2.f35485b
            int r2 = r2.f35484a
            switch(r2) {
                case 0: goto L15;
                default: goto L9;
            }
        L9:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            D0.g r0 = (D0.g) r0
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
