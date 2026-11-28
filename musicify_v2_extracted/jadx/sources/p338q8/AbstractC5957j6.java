package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5957j6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72707X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72708Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final RelativeLayout f72709Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AutosizeTextView f72710a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f72711b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f72712c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f72713d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f72714e0;

    public AbstractC5957j6(f fVar, View view, CustomTextView customTextView, ImageView imageView, RelativeLayout relativeLayout, AutosizeTextView autosizeTextView) {
        super(fVar, view, 0);
        this.f72707X = customTextView;
        this.f72708Y = imageView;
        this.f72709Z = relativeLayout;
        this.f72710a0 = autosizeTextView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(boolean z10);

    public abstract void setDescription(String str);

    public abstract void setTitle(String str);
}
