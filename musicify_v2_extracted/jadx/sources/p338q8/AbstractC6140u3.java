package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.common.views.CustomSearchView;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6140u3 extends ViewDataBinding {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f73603b0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f73604X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomSearchView f73605Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final TabLayout f73606Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ViewPager2 f73607a0;

    public AbstractC6140u3(f fVar, View view, ConstraintLayout constraintLayout, CustomSearchView customSearchView, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(fVar, view, 0);
        this.f73604X = constraintLayout;
        this.f73605Y = customSearchView;
        this.f73606Z = tabLayout;
        this.f73607a0 = viewPager2;
    }
}
