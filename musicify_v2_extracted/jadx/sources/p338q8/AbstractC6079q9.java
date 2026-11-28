package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.q9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6079q9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73283X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public CharSequence f73284Y;

    public AbstractC6079q9(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f73283X = customTextView;
    }

    public abstract void o0(CharSequence charSequence);
}
