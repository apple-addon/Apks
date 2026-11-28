package p220k7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f61884a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType f61885b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType f61886c = null;

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2132020016(0x7f140b30, float:1.9678383E38)
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r0)
            Gj.n r1 = new Gj.n
            java.lang.String r2 = "\\s+"
            r1.<init>(r2)
            r2 = 0
            java.util.List r0 = r1.h(r2, r0)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.apple.android.music.player2.A0 r5 = new com.apple.android.music.player2.A0
            r0 = 6
            r5.<init>(r0)
            r3 = 0
            r4 = 0
            java.lang.String r2 = ""
            r6 = 30
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            p220k7.f.f61884a = r0
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            p220k7.f.f61885b = r0
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            p220k7.f.f61886c = r0
            return
    }

    public static N8.c a() {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = p220k7.f.f61885b
            java.lang.String r2 = r2.getTargetName()
            N8.c r3 = new N8.c
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r4 = "OpenInAppleClassical"
            r3.f13212a = r4
            r4 = 0
            r3.f13213b = r4
            r3.f13214c = r2
            r2 = 0
            r3.f13215d = r2
            r3.f13216e = r4
            r3.f13217f = r0
            r3.f13218g = r2
            r3.f13220i = r2
            r3.f13221j = r2
            r3.f13224n = r2
            r3.f13225o = r2
            r3.f13222k = r1
            r3.f13226p = r2
            r3.f13227q = r2
            r3.f13228r = r4
            r3.f13229s = r4
            r3.l = r2
            r3.f13223m = r2
            r3.f13219h = r2
            r3.f13230t = r2
            return r3
    }
}
