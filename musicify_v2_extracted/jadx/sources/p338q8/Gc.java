package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Gc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomImageView f70027X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f70028Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f70029Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f70030a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f70031b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f70032c0;

    public Gc(View view, View view2, f fVar, CustomImageView customImageView) {
        super(fVar, view, 1);
        this.f70027X = customImageView;
        this.f70028Y = view2;
    }
}
