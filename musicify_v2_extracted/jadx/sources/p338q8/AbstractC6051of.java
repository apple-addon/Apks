package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.TintableImageView;

/* JADX INFO: renamed from: q8.of, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6051of extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final TintableImageView f73156X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f73157Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f73158Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f73159a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f73160b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73161c0;

    public AbstractC6051of(f fVar, View view, TintableImageView tintableImageView) {
        super(fVar, view, 0);
        this.f73156X = tintableImageView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(int i10);

    public abstract void q0(boolean z10);

    public abstract void setPersistentId(long j10);

    public abstract void setProgress(float f10);
}
