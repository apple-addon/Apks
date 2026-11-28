package tf;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p609e.C18191b;

/* JADX INFO: renamed from: tf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23328a<V extends View> {

    /* JADX INFO: renamed from: a */
    public final TimeInterpolator f77995a;

    /* JADX INFO: renamed from: b */
    public final V f77996b;

    /* JADX INFO: renamed from: c */
    public final int f77997c;

    /* JADX INFO: renamed from: d */
    public final int f77998d;

    /* JADX INFO: renamed from: e */
    public final int f77999e;

    /* JADX INFO: renamed from: f */
    public C18191b f78000f;

    public AbstractC23328a(V v9) {
        this.f77996b = v9;
        Context context = v9.getContext();
        this.f77995a = C23338k.m29647d(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        this.f77997c = C23338k.m29646c(context, R.attr.motionDurationMedium2, C13449BR.negativeOptionDrawable);
        this.f77998d = C23338k.m29646c(context, R.attr.motionDurationShort3, C13449BR.friendsSetting);
        this.f77999e = C23338k.m29646c(context, R.attr.motionDurationShort2, 100);
    }
}
