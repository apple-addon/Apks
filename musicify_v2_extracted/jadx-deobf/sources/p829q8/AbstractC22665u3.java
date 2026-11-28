package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.common.views.CustomSearchView;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.u3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22665u3 extends ViewDataBinding {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f75311b0 = 0;

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f75312X;

    /* JADX INFO: renamed from: Y */
    public final CustomSearchView f75313Y;

    /* JADX INFO: renamed from: Z */
    public final TabLayout f75314Z;

    /* JADX INFO: renamed from: a0 */
    public final ViewPager2 f75315a0;

    public AbstractC22665u3(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, CustomSearchView customSearchView, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(interfaceC8877f, view, 0);
        this.f75312X = constraintLayout;
        this.f75313Y = customSearchView;
        this.f75314Z = tabLayout;
        this.f75315a0 = viewPager2;
    }
}
