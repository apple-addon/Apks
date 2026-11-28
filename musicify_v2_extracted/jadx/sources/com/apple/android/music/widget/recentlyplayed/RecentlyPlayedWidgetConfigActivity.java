package com.apple.android.music.widget.recentlyplayed;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p263mc.AbstractActivityC5495n;
import p421uc.C6298f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;", "Lmc/n;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedWidgetConfigActivity extends AbstractActivityC5495n {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C6298f f51658f0 = new C6298f();

    @Override // p263mc.AbstractActivityC5495n
    public final ComponentCallbacksC2867o S() {
        return this.f51658f0;
    }

    @Override // p263mc.AbstractActivityC5495n
    public final String T() {
        String string = getResources().getString(R.string.appwidget_name_recently_played);
        l.f(string, "getString(...)");
        return string;
    }
}
