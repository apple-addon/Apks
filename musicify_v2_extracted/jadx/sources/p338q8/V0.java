package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class V0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextButton f71294X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public CollectionItemView f71295Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R0 f71296Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f71297a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f71298b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f71299c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f71300d0;

    public V0(f fVar, View view, CustomTextButton customTextButton) {
        super(fVar, view, 1);
        this.f71294X = customTextButton;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);

    public abstract void q0(float f10);

    public abstract void setLabel(String str);

    public abstract void setPosition(int i10);
}
