package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f407b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f406a = r2
            r0.f407b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13) {
            r10 = this;
            java.lang.String r0 = "entities"
            java.lang.String r1 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            java.lang.String r2 = "targetType"
            java.lang.Object r3 = r10.f407b
            int r10 = r10.f406a
            switch(r10) {
                case 0: goto L9a;
                case 1: goto L58;
                case 2: goto L32;
                default: goto Ld;
            }
        Ld:
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.intValue()
            java.util.List r12 = (java.util.List) r12
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r13
            java.lang.String r10 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r12, r10)
            kotlin.jvm.internal.l.g(r13, r2)
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            int r13 = r13.ordinal()
            r10.putInt(r1, r13)
            oi.q r3 = (p308oi.q) r3
            r3.invoke(r11, r12, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L32:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            java.util.List r12 = (java.util.List) r12
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r13
            int r11 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            kotlin.jvm.internal.l.g(r12, r0)
            kotlin.jvm.internal.l.g(r13, r2)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            int r13 = r13.ordinal()
            r11.putInt(r1, r13)
            com.apple.android.music.concerts.ConcertHubRoomFragment r3 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r3
            r3.onLockupClicked(r10, r12, r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L58:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r13 = (java.lang.String) r13
            int r10 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            java.lang.String r10 = "title"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "url"
            kotlin.jvm.internal.l.g(r12, r10)
            com.apple.android.music.settings2.fragment.SettingsFragment r3 = (com.apple.android.music.settings2.fragment.SettingsFragment) r3
            O4.w r4 = E1.M.g(r3)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r0 = "webpage_title"
            r10.<init>(r0, r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r0 = "webpage_url"
            r11.<init>(r0, r12)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r0 = "webpage_javascript"
            r12.<init>(r0, r13)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r11, r12}
            android.os.Bundle r6 = p352r2.c.a(r10)
            r7 = 0
            r8 = 0
            r5 = 2131364717(0x7f0a0b6d, float:1.8349279E38)
            r9 = 12
            M9.p.p(r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L9a:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            java.util.List r12 = (java.util.List) r12
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r13
            kotlin.jvm.internal.l.g(r12, r0)
            kotlin.jvm.internal.l.g(r13, r2)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            int r13 = r13.ordinal()
            r11.putInt(r1, r13)
            com.apple.android.music.room2.PathRoomFragment r3 = (com.apple.android.music.room2.PathRoomFragment) r3
            com.apple.android.music.room2.PathRoomFragment.access$onLockupClicked(r3, r10, r12, r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
