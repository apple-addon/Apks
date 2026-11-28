package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 implements p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f36696a;

    public F0(p308oi.l<? super java.lang.String, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f36696a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.Integer r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r4) {
            r1 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r4
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r2 = p042bi.v.e0(r2, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto L27
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto L27
            oi.l<java.lang.String, kotlin.Unit> r1 = r1.f36696a
            r1.invoke(r2)
        L27:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
