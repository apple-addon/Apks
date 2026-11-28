package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.fc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5896fc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72347X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72348Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Float f72349Z;

    public AbstractC5896fc(f fVar, View view, LinearLayout linearLayout, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f72347X = linearLayout;
        this.f72348Y = customTextView;
    }

    public abstract void o0(Float f10);
}
