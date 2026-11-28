package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

/* JADX INFO: renamed from: q8.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5988l3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ViewPager2 f72842X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final TabLayout f72843Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f72844Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f72845a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String[] f72846b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public List<String> f72847c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f72848d0;

    public AbstractC5988l3(f fVar, View view, ViewPager2 viewPager2, TabLayout tabLayout, ConstraintLayout constraintLayout) {
        super(fVar, view, 0);
        this.f72842X = viewPager2;
        this.f72843Y = tabLayout;
        this.f72844Z = constraintLayout;
    }
}
