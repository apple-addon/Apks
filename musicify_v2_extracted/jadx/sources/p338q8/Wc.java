package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Wc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f71452X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f71453Y;

    public Wc(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f71452X = customTextView;
    }

    public abstract void setTitle(String str);
}
