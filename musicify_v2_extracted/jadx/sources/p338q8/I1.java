package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.Monogram;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class I1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Monogram f70136X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomImageView f70137Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f70138Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f70139a0;

    public I1(f fVar, View view, Monogram monogram, CustomImageView customImageView) {
        super(fVar, view, 0);
        this.f70136X = monogram;
        this.f70137Y = customImageView;
    }

    public abstract void setImageUrl(String str);

    public abstract void setTitle(String str);
}
