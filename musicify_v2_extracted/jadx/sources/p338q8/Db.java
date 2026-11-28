package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Db extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f69777X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f69778Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f69779Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f69780a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f69781b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f69782c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Integer f69783d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Integer f69784e0;

    public Db(f fVar, View view, LinearLayout linearLayout, ImageView imageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 0);
        this.f69777X = linearLayout;
        this.f69778Y = imageView;
        this.f69779Z = customTextView;
        this.f69780a0 = customTextView2;
        this.f69781b0 = customTextView3;
    }

    public abstract void o0(Integer num);

    public abstract void p0(Integer num);

    public abstract void q0(Boolean bool);
}
