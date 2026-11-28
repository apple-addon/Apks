package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class C2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f69695X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ViewPager2 f69696Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final TabLayout f69697Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Float f69698a0;

    public C2(f fVar, View view, LinearLayout linearLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(fVar, view, 0);
        this.f69695X = linearLayout;
        this.f69696Y = viewPager2;
        this.f69697Z = tabLayout;
    }

    public abstract void o0(Float f10);
}
