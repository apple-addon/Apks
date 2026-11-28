package p145Gf;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.apple.android.music.R;
import com.google.android.material.textfield.C17690a;

/* JADX INFO: renamed from: Gf.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1697y extends AbstractC1690r {

    /* JADX INFO: renamed from: e */
    public final int f5540e;

    /* JADX INFO: renamed from: f */
    public EditText f5541f;

    /* JADX INFO: renamed from: g */
    public final ViewOnClickListenerC1696x f5542g;

    public C1697y(C17690a c17690a, int i10) {
        super(c17690a);
        this.f5540e = R.drawable.design_password_eye;
        this.f5542g = new ViewOnClickListenerC1696x(this, 0);
        if (i10 != 0) {
            this.f5540e = i10;
        }
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: b */
    public final void mo2821b() {
        m2823q();
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: c */
    public final int mo2801c() {
        return R.string.password_toggle_content_description;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: d */
    public final int mo2802d() {
        return this.f5540e;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo2804f() {
        return this.f5542g;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: k */
    public final boolean mo2822k() {
        return true;
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: l */
    public final boolean mo2816l() {
        EditText editText = this.f5541f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: m */
    public final void mo2806m(EditText editText) {
        this.f5541f = editText;
        m2823q();
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: r */
    public final void mo2808r() {
        EditText editText = this.f5541f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f5541f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p145Gf.AbstractC1690r
    /* JADX INFO: renamed from: s */
    public final void mo2809s() {
        EditText editText = this.f5541f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
