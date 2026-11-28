package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.common.views.Loader;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class H4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f70081X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Loader f70082Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f70083Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ViewPager2 f70084a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final TabLayout f70085b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public H<Integer> f70086c0;

    public H4(f fVar, View view, FrameLayout frameLayout, Loader loader, FrameLayout frameLayout2, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(fVar, view, 1);
        this.f70081X = frameLayout;
        this.f70082Y = loader;
        this.f70083Z = frameLayout2;
        this.f70084a0 = viewPager2;
        this.f70085b0 = tabLayout;
    }

    public abstract void o0(H<Integer> h3);
}
