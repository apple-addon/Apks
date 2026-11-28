package com.apple.android.music.widget.recentlyplayed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;", "Lmc/n;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedWidgetConfigActivity extends p263mc.AbstractActivityC5495n {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p421uc.C6298f f51658f0;

    public RecentlyPlayedWidgetConfigActivity() {
            r1 = this;
            r1.<init>()
            uc.f r0 = new uc.f
            r0.<init>()
            r1.f51658f0 = r0
            return
    }

    @Override // p263mc.AbstractActivityC5495n
    public final androidx.fragment.app.ComponentCallbacksC2867o S() {
            r0 = this;
            uc.f r0 = r0.f51658f0
            return r0
    }

    @Override // p263mc.AbstractActivityC5495n
    public final java.lang.String T() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2132017653(0x7f1401f5, float:1.967359E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
