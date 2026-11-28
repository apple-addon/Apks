package Sb;

/* JADX INFO: renamed from: Sb.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2260p2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20376d;

    public /* synthetic */ C2260p2(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f20373a = r4
            r0.f20374b = r1
            r0.f20375c = r2
            r0.f20376d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f20373a
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f20374b
            kotlin.jvm.internal.B r0 = (kotlin.jvm.internal.B) r0
            boolean r1 = r0.f62965a
            if (r1 != 0) goto L17
            r1 = 1
            r0.f62965a = r1
            java.lang.Object r0 = r4.f20375c
            if (r5 != r0) goto L17
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L20
        L17:
            java.lang.Object r4 = r4.f20376d
            Ba.X r4 = (Ba.X) r4
            r4.invoke(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L20:
            return r4
        L21:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            Sb.r2$a r0 = new Sb.r2$a
            java.lang.Object r1 = r4.f20375c
            ja.E0 r1 = (p202ja.E0) r1
            java.lang.Object r2 = r4.f20376d
            com.apple.android.music.settings2.model.b$b r2 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r2
            r3 = 0
            r0.<init>(r1, r2, r5, r3)
            r5 = 3
            java.lang.Object r4 = r4.f20374b
            Nj.G r4 = (Nj.G) r4
            Nj.C1699g.c(r4, r3, r3, r0, r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
