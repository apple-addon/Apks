package Ia;

import android.graphics.drawable.ColorDrawable;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends b.AbstractC0068b<AbstractC3245w<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorDrawable f7553a = new ColorDrawable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ha.a f7556d;

    public c(Ha.a aVar) {
        this.f7556d = aVar;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f7554b = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.default_padding);
        this.f7555c = true;
    }
}
