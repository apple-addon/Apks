package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ca extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69719X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public H<String> f69720Y;

    public Ca(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f69719X = customTextView;
    }

    public abstract void o0(H<String> h3);
}
