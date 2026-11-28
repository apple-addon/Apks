package Ia;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7564i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z6.f f7565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorDrawable f7566b = new ColorDrawable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f7567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f7568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f7569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f7570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f7571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7572h;

    public f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f7567c = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_delete);
        this.f7568d = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_add);
        this.f7569e = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_download);
        this.f7570f = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_playnext);
        this.f7571g = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_addtoqueue);
        this.f7572h = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.default_padding);
    }
}
