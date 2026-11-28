package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22095b;

    public /* synthetic */ I(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22094a = r2
            r0.f22095b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "$this$semantics"
            java.lang.String r1 = r2.f22095b
            int r2 = r2.f22094a
            switch(r2) {
                case 0: goto L21;
                case 1: goto L14;
                default: goto L9;
            }
        L9:
            w1.L r3 = (p447w1.L) r3
            kotlin.jvm.internal.l.g(r3, r0)
            p447w1.H.h(r1, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L14:
            w1.L r3 = (p447w1.L) r3
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            kotlin.jvm.internal.l.g(r3, r0)
            p447w1.H.h(r1, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            o5.a r3 = (p295o5.a) r3
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?"
            o5.c r2 = r3.J0(r2)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L41
            r2.H0()     // Catch: java.lang.Throwable -> L41
            int r3 = D0.n.g(r3)     // Catch: java.lang.Throwable -> L41
            r2.close()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
        L41:
            r3 = move-exception
            r2.close()
            throw r3
    }
}
