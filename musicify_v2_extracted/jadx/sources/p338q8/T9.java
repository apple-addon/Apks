package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class T9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f71185X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f71186Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Drawable f71187Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f71188a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f71189b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public l<View, Unit> f71190c0;

    public T9(f fVar, View view, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f71185X = customTextView;
    }

    public abstract void o0(Drawable drawable);

    public abstract void p0(boolean z10);

    public abstract void q0(boolean z10);

    public abstract void r0(l<View, Unit> lVar);

    public abstract void setTitle(String str);
}
