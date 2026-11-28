package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f13995b;

    public /* synthetic */ f1(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f13994a = r2
            r0.f13995b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            z0.t0 r0 = r1.f13995b
            int r1 = r1.f13994a
            switch(r1) {
                case 0: goto L44;
                case 1: goto L35;
                default: goto L7;
            }
        L7:
            j8.A r2 = (p200j8.A) r2
            java.lang.String r1 = "option"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r1 = p042bi.L.r(r1, r2)
            goto L2f
        L25:
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r2)
        L2f:
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L35:
            q7.l r2 = (p337q7.l) r2
            java.lang.String r1 = "mode"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r0.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L44:
            java.lang.Float r2 = (java.lang.Float) r2
            r2.getClass()
            java.lang.Object r1 = r0.getValue()
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r1 = r1.invoke(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
    }
}
