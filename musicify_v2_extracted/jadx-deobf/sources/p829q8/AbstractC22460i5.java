package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.i5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22460i5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final EmojiBar f74292X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f74293Y;

    /* JADX INFO: renamed from: Z */
    public final ViewPager2 f74294Z;

    /* JADX INFO: renamed from: a0 */
    public final TabLayout f74295a0;

    public AbstractC22460i5(InterfaceC8877f interfaceC8877f, View view, EmojiBar emojiBar, ConstraintLayout constraintLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(interfaceC8877f, view, 0);
        this.f74292X = emojiBar;
        this.f74293Y = constraintLayout;
        this.f74294Z = viewPager2;
        this.f74295a0 = tabLayout;
    }
}
