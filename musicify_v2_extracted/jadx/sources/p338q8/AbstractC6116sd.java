package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.sd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6116sd extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73486X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public CollectionItemView f73487Y;

    public AbstractC6116sd(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f73486X = customTextView;
    }

    public abstract void o0(CollectionItemView collectionItemView);
}
