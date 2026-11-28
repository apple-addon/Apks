package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Aa extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f69559X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f69560Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AbstractC5949ie f69561Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f69562a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f69563b0;

    public Aa(f fVar, View view, ImageView imageView, FrameLayout frameLayout, AbstractC5949ie abstractC5949ie) {
        super(fVar, view, 1);
        this.f69559X = imageView;
        this.f69560Y = frameLayout;
        this.f69561Z = abstractC5949ie;
    }

    public abstract void o0(String str);

    public abstract void p0(int i10);
}
