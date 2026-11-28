package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5809aa extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f71843X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71844Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Toolbar f71845Z;

    public AbstractC5809aa(f fVar, View view, FrameLayout frameLayout, CustomTextView customTextView, Toolbar toolbar) {
        super(fVar, view, 0);
        this.f71843X = frameLayout;
        this.f71844Y = customTextView;
        this.f71845Z = toolbar;
    }
}
