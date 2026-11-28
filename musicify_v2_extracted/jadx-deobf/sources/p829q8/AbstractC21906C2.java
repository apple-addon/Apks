package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.C2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21906C2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final LinearLayout f71403X;

    /* JADX INFO: renamed from: Y */
    public final ViewPager2 f71404Y;

    /* JADX INFO: renamed from: Z */
    public final TabLayout f71405Z;

    /* JADX INFO: renamed from: a0 */
    public Float f71406a0;

    public AbstractC21906C2(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(interfaceC8877f, view, 0);
        this.f71403X = linearLayout;
        this.f71404Y = viewPager2;
        this.f71405Z = tabLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28583o0(Float f10);
}
