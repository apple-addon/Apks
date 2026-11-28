package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f67211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f67212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f67213d;

    public /* synthetic */ q(p308oi.p r1, java.io.Serializable r2, java.io.Serializable r3, int r4) {
            r0 = this;
            r0.f67210a = r4
            r0.f67211b = r1
            r0.f67212c = r2
            r0.f67213d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f67210a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            oi.p r0 = r2.f67211b
            java.io.Serializable r1 = r2.f67212c
            java.lang.String r1 = (java.lang.String) r1
            java.io.Serializable r2 = r2.f67213d
            java.lang.String r2 = (java.lang.String) r2
            r0.invoke(r1, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            java.io.Serializable r0 = r2.f67213d
            com.apple.android.music.mediaapi.models.EditorialElement r0 = (com.apple.android.music.mediaapi.models.EditorialElement) r0
            java.lang.String r0 = r0.getDisplayStyle()
            java.lang.String r1 = "expanded"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            oi.p r1 = r2.f67211b
            java.io.Serializable r2 = r2.f67212c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r1.invoke(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
