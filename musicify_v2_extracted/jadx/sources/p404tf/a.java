package p404tf;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p089e.C4946b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f76250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f76251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4946b f76255f;

    public a(V v9) {
        this.f76251b = v9;
        Context context = v9.getContext();
        this.f76250a = k.d(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        this.f76252c = k.c(context, R.attr.motionDurationMedium2, BR.negativeOptionDrawable);
        this.f76253d = k.c(context, R.attr.motionDurationShort3, BR.friendsSetting);
        this.f76254e = k.c(context, R.attr.motionDurationShort2, 100);
    }
}
