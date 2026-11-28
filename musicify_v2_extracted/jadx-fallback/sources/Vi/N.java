package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24265b;

    public /* synthetic */ N(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24264a = r2
            r0.f24265b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f24265b
            int r1 = r1.f24264a
            switch(r1) {
                case 0: goto L12;
                default: goto L7;
            }
        L7:
            com.apple.android.music.storeapi.model.BagConfig r2 = (com.apple.android.music.storeapi.model.BagConfig) r2
            if (r2 == 0) goto Lf
            com.apple.android.music.common.r r0 = (com.apple.android.music.common.r) r0
            r0.f41703k = r2
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            Vi.Z$a$a r2 = (Vi.Z.a.C0253a) r2
            java.lang.String r1 = "$this$function"
            kotlin.jvm.internal.l.g(r2, r1)
            Vi.h r1 = Vi.Q.f24269b
            Vi.h[] r1 = new Vi.C2611h[]{r1}
            java.lang.String r0 = (java.lang.String) r0
            r2.a(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
