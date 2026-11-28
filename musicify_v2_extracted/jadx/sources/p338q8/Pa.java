package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pa extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70836X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f70837Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Serializable f70838Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Object f70839a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pa(f fVar, View view, CustomTextView customTextView, int i10) {
        super(fVar, view, 0);
        switch (i10) {
            case 1:
                super(fVar, view, 1);
                this.f70836X = customTextView;
                break;
            default:
                this.f70836X = customTextView;
                break;
        }
    }
}
