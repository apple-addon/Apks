package p338q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.common.R0;

/* JADX INFO: renamed from: q8.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5952j1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f72680X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72681Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Drawable f72682Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public EnumC3347a f72683a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f72684b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72685c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Boolean f72686d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f72687e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Boolean f72688f0;

    public AbstractC5952j1(f fVar, View view, FrameLayout frameLayout, ImageView imageView) {
        super(fVar, view, 0);
        this.f72680X = frameLayout;
        this.f72681Y = imageView;
    }

    public abstract void o0(String str);

    public abstract void p0(Boolean bool);

    public abstract void q0(Drawable drawable);

    public abstract void r0(EnumC3347a enumC3347a);

    public abstract void s0(R0 r10);

    public abstract void t0(Boolean bool);

    public abstract void u0(Boolean bool);
}
