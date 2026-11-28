package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class D3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69756X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f69757Y;

    public D3(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f69756X = customTextView;
    }

    public abstract void o0(String str);
}
