package wf;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p111F2.C1236a;
import p186If.C2395a;
import p472We.C7477a;
import p855rf.C22984x;
import p956xf.C25116c;

/* JADX INFO: renamed from: wf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24696a extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g */
    public static final int[][] f84171g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f84172e;

    /* JADX INFO: renamed from: f */
    public boolean f84173f;

    public C24696a(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f84172e == null) {
            int iM2155g = C1236a.m2155g(this, com.apple.android.music.R.attr.colorControlActivated);
            int iM2155g2 = C1236a.m2155g(this, com.apple.android.music.R.attr.colorOnSurface);
            int iM2155g3 = C1236a.m2155g(this, com.apple.android.music.R.attr.colorSurface);
            this.f84172e = new ColorStateList(f84171g, new int[]{C1236a.m2158j(1.0f, iM2155g3, iM2155g), C1236a.m2158j(0.54f, iM2155g3, iM2155g2), C1236a.m2158j(0.38f, iM2155g3, iM2155g2), C1236a.m2158j(0.38f, iM2155g3, iM2155g2)});
        }
        return this.f84172e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f84173f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f84173f = z10;
        if (z10) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    public C24696a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.radioButtonStyle);
    }

    public C24696a(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25344E, i10, com.apple.android.music.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayM29318d.hasValue(0)) {
            setButtonTintList(C25116c.m31232a(context2, typedArrayM29318d, 0));
        }
        this.f84173f = typedArrayM29318d.getBoolean(1, false);
        typedArrayM29318d.recycle();
    }
}
