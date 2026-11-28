package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.common.views.Loader;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.H4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21993H4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final FrameLayout f71789X;

    /* JADX INFO: renamed from: Y */
    public final Loader f71790Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f71791Z;

    /* JADX INFO: renamed from: a0 */
    public final ViewPager2 f71792a0;

    /* JADX INFO: renamed from: b0 */
    public final TabLayout f71793b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC9138H<Integer> f71794c0;

    public AbstractC21993H4(InterfaceC8877f interfaceC8877f, View view, FrameLayout frameLayout, Loader loader, FrameLayout frameLayout2, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(interfaceC8877f, view, 1);
        this.f71789X = frameLayout;
        this.f71790Y = loader;
        this.f71791Z = frameLayout2;
        this.f71792a0 = viewPager2;
        this.f71793b0 = tabLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28644o0(AbstractC9138H<Integer> abstractC9138H);
}
