package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63729c;

    public /* synthetic */ S(p242la.C5328d r1, java.lang.String r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f63727a = r1
            r0.f63728b = r2
            r0.f63729c = r3
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
            r6 = this;
            r5 = r7
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r3 = r8
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r9 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r9
            java.lang.String r7 = "list"
            kotlin.jvm.internal.l.g(r3, r7)
            java.lang.String r7 = "<unused var>"
            kotlin.jvm.internal.l.g(r9, r7)
            la.d r7 = r6.f63727a
            la.b0 r0 = r7.f63899h
            int r7 = r6.f63729c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            java.lang.String r1 = "FEATURED_CONTENT"
            java.lang.String r2 = r6.f63728b
            r0.k(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
