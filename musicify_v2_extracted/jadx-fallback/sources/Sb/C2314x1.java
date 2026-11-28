package Sb;

/* JADX INFO: renamed from: Sb.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2314x1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f20556b;

    public /* synthetic */ C2314x1(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f20555a = r2
            r0.f20556b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            r0 = 1
            z0.t0 r1 = r2.f20556b
            int r2 = r2.f20555a
            switch(r2) {
                case 0: goto L21;
                case 1: goto L10;
                default: goto L8;
            }
        L8:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.setValue(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L10:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Object r2 = r1.getValue()
            K6.b r2 = (K6.b) r2
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        L21:
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r2 = r2 ^ r0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
