package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

/* JADX INFO: renamed from: q8.l3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22512l3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ViewPager2 f74550X;

    /* JADX INFO: renamed from: Y */
    public final TabLayout f74551Y;

    /* JADX INFO: renamed from: Z */
    public final ConstraintLayout f74552Z;

    /* JADX INFO: renamed from: a0 */
    public String f74553a0;

    /* JADX INFO: renamed from: b0 */
    public String[] f74554b0;

    /* JADX INFO: renamed from: c0 */
    public List<String> f74555c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f74556d0;

    public AbstractC22512l3(InterfaceC8877f interfaceC8877f, View view, ViewPager2 viewPager2, TabLayout tabLayout, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 0);
        this.f74550X = viewPager2;
        this.f74551Y = tabLayout;
        this.f74552Z = constraintLayout;
    }
}
