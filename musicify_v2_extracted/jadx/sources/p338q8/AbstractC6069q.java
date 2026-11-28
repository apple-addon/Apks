package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import java.io.Serializable;

/* JADX INFO: renamed from: q8.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6069q extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f73226X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Serializable f73227Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Object f73228Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f73229a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f73230b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f73231c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Object f73232d0;

    public AbstractC6069q(f fVar, View view, Monogram monogram, CustomImageView customImageView, AutosizeTextView autosizeTextView, AutosizeTextView autosizeTextView2) {
        super(fVar, view, 0);
        this.f73229a0 = monogram;
        this.f73230b0 = customImageView;
        this.f73226X = autosizeTextView;
        this.f73231c0 = autosizeTextView2;
    }

    public AbstractC6069q(f fVar, View view, LinearLayout linearLayout, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f73226X = linearLayout;
        this.f73229a0 = customTextView;
        this.f73230b0 = customTextView2;
        this.f73231c0 = customTextView3;
    }

    public AbstractC6069q(f fVar, View view, View view2, LinearLayout linearLayout, FrameLayout frameLayout, View view3, AbstractC6093r7 abstractC6093r7) {
        super(fVar, view, 2);
        this.f73229a0 = view2;
        this.f73226X = linearLayout;
        this.f73231c0 = frameLayout;
        this.f73230b0 = view3;
        this.f73232d0 = abstractC6093r7;
    }
}
