package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ef extends ViewDataBinding {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f69887b0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69888X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public R0 f69889Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f69890Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f69891a0;

    public Ef(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f69888X = customTextView;
    }

    public abstract void o0(CollectionItemView collectionItemView);
}
