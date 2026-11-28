package com.apple.android.music.widget;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p263mc.AbstractActivityC5495n;
import p439vc.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/widget/RecommendationsWidgetConfigActivity;", "Lmc/n;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendationsWidgetConfigActivity extends AbstractActivityC5495n {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final h f51577f0 = new h();

    @Override // p263mc.AbstractActivityC5495n
    public final ComponentCallbacksC2867o S() {
        return this.f51577f0;
    }

    @Override // p263mc.AbstractActivityC5495n
    public final String T() {
        String string = getResources().getString(R.string.appwidget_name_recommendations);
        l.f(string, "getString(...)");
        return string;
    }
}
