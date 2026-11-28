package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class H3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f70071X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70072Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70073Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70074a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f70075b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f70076c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Integer f70077d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f70078e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f70079f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f70080g0;

    public H3(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(fVar, view, 0);
        this.f70071X = customTextView;
        this.f70072Y = customTextView2;
        this.f70073Z = customTextView3;
        this.f70074a0 = customTextView4;
    }

    public abstract void o0(Integer num);

    public abstract void p0(String str);

    public abstract void q0(Boolean bool);

    public abstract void r0(boolean z10);

    public abstract void s0(String str);

    public abstract void setCopyright(String str);
}
