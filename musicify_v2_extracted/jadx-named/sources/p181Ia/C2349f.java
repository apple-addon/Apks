package p181Ia;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: Ia.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2349f {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f7644i = 0;

    /* JADX INFO: renamed from: a */
    public InterfaceC8239f f7645a;

    /* JADX INFO: renamed from: b */
    public final ColorDrawable f7646b = new ColorDrawable();

    /* JADX INFO: renamed from: c */
    public final Drawable f7647c;

    /* JADX INFO: renamed from: d */
    public final Drawable f7648d;

    /* JADX INFO: renamed from: e */
    public final Drawable f7649e;

    /* JADX INFO: renamed from: f */
    public final Drawable f7650f;

    /* JADX INFO: renamed from: g */
    public final Drawable f7651g;

    /* JADX INFO: renamed from: h */
    public final int f7652h;

    public C2349f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f7647c = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_delete);
        this.f7648d = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_add);
        this.f7649e = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_download);
        this.f7650f = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_playnext);
        this.f7651g = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_addtoqueue);
        this.f7652h = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.default_padding);
    }
}
