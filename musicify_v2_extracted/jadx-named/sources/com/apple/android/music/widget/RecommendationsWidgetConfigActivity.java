package com.apple.android.music.widget;

import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import mc.AbstractActivityC20639n;
import vc.C23729h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/widget/RecommendationsWidgetConfigActivity;", "Lmc/n;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecommendationsWidgetConfigActivity extends AbstractActivityC20639n {

    /* JADX INFO: renamed from: f0 */
    public final C23729h f52965f0 = new C23729h();

    @Override // mc.AbstractActivityC20639n
    /* JADX INFO: renamed from: S */
    public final ComponentCallbacksC9028o mo19504S() {
        return this.f52965f0;
    }

    @Override // mc.AbstractActivityC20639n
    /* JADX INFO: renamed from: T */
    public final String mo19505T() {
        String string = getResources().getString(R.string.appwidget_name_recommendations);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }
}
