package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: q8.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5940i5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final EmojiBar f72584X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72585Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ViewPager2 f72586Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TabLayout f72587a0;

    public AbstractC5940i5(f fVar, View view, EmojiBar emojiBar, ConstraintLayout constraintLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        super(fVar, view, 0);
        this.f72584X = emojiBar;
        this.f72585Y = constraintLayout;
        this.f72586Z = viewPager2;
        this.f72587a0 = tabLayout;
    }
}
