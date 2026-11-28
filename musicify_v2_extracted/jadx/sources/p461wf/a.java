package p461wf;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p365rf.x;
import p480xf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f82327g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f82328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82329f;

    public a(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f82328e == null) {
            int iG = F2.a.g(this, com.apple.android.music.R.attr.colorControlActivated);
            int iG2 = F2.a.g(this, com.apple.android.music.R.attr.colorOnSurface);
            int iG3 = F2.a.g(this, com.apple.android.music.R.attr.colorSurface);
            this.f82328e = new ColorStateList(f82327g, new int[]{F2.a.j(1.0f, iG3, iG), F2.a.j(0.54f, iG3, iG2), F2.a.j(0.38f, iG3, iG2), F2.a.j(0.38f, iG3, iG2)});
        }
        return this.f82328e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f82329f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f82329f = z10;
        if (z10) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.radioButtonStyle);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25009E, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.a(context2, typedArrayD, 0));
        }
        this.f82329f = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }
}
