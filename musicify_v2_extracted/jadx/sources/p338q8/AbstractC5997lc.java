package p338q8;

import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.lc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5997lc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageButton f72906X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageButton f72907Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72908Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RelativeLayout f72909a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final RelativeLayout f72910b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomSearchView f72911c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Float f72912d0;

    public AbstractC5997lc(f fVar, View view, ImageButton imageButton, ImageButton imageButton2, CustomTextView customTextView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, CustomSearchView customSearchView) {
        super(fVar, view, 0);
        this.f72906X = imageButton;
        this.f72907Y = imageButton2;
        this.f72908Z = customTextView;
        this.f72909a0 = relativeLayout;
        this.f72910b0 = relativeLayout2;
        this.f72911c0 = customSearchView;
    }

    public abstract void o0(Float f10);
}
