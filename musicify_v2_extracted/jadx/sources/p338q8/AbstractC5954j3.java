package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: q8.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5954j3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Toolbar f72692X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72693Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72694Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public H<Integer> f72695a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Drawable f72696b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public l<View, Unit> f72697c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f72698d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f72699e0;

    public AbstractC5954j3(f fVar, View view, Toolbar toolbar, ConstraintLayout constraintLayout, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f72692X = toolbar;
        this.f72693Y = constraintLayout;
        this.f72694Z = customTextView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(l<View, Unit> lVar);

    public abstract void q0(Drawable drawable);

    public abstract void r0(H<Integer> h3);

    public abstract void setTitle(String str);
}
