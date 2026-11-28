package com.apple.android.music.connect.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42931b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f42930a = r2
            r0.f42931b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            r0 = 0
            java.lang.Object r1 = r9.f42931b
            int r9 = r9.f42930a
            switch(r9) {
                case 0: goto L63;
                case 1: goto L23;
                default: goto L8;
            }
        L8:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            java.util.List r11 = (java.util.List) r11
            int r10 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            java.lang.String r10 = "entities"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.radio3.RadioScheduleFragment r1 = (com.apple.android.music.radio3.RadioScheduleFragment) r1
            java.util.ArrayList r10 = r1.w1(r11)
            r1.onLockupLongClicked(r9, r10, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L23:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r11 = (java.lang.String) r11
            int r9 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            java.lang.String r9 = "songId"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.songcredits2.SongCreditsFragment r1 = (com.apple.android.music.songcredits2.SongCreditsFragment) r1
            r2 = 1
            Yb.f.dismissModalBottomSheet$default(r1, r0, r2, r0)
            r1.getClass()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r5)
            l8.a r0 = p240l8.a.CONCERN_TYPE_CREDIT_ARTIST
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "concern_type"
            r5.putString(r2, r0)
            r5.putString(r9, r10)
            java.lang.String r9 = "artistId"
            r5.putString(r9, r11)
            O4.w r3 = E1.M.g(r1)
            r4 = 2131364164(0x7f0a0944, float:1.8348157E38)
            r8 = 12
            r6 = 0
            r7 = 0
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L63:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            Nj.G r11 = (Nj.G) r11
            com.apple.android.music.connect.activity.ReportConcernViewModel r1 = (com.apple.android.music.connect.activity.ReportConcernViewModel) r1
            kotlin.Unit r9 = com.apple.android.music.connect.activity.ReportConcernViewModel.a(r1, r10, r11)
            return r9
    }
}
