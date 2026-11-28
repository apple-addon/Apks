package p338q8;

import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6120t0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73497X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public SpannableStringBuilder f73498Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Boolean f73499Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Integer f73500a0;

    public AbstractC6120t0(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f73497X = customTextView;
    }

    public abstract void o0(Integer num);

    public abstract void p0(Boolean bool);

    public abstract void q0(SpannableStringBuilder spannableStringBuilder);
}
