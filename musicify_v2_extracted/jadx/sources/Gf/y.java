package Gf;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f5495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f5496g;

    public y(com.google.android.material.textfield.a aVar, int i10) {
        super(aVar);
        this.f5494e = R.drawable.design_password_eye;
        this.f5496g = new x(this, 0);
        if (i10 != 0) {
            this.f5494e = i10;
        }
    }

    @Override // Gf.r
    public final void b() {
        q();
    }

    @Override // Gf.r
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // Gf.r
    public final int d() {
        return this.f5494e;
    }

    @Override // Gf.r
    public final View.OnClickListener f() {
        return this.f5496g;
    }

    @Override // Gf.r
    public final boolean k() {
        return true;
    }

    @Override // Gf.r
    public final boolean l() {
        EditText editText = this.f5495f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // Gf.r
    public final void m(EditText editText) {
        this.f5495f = editText;
        q();
    }

    @Override // Gf.r
    public final void r() {
        EditText editText = this.f5495f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f5495f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // Gf.r
    public final void s() {
        EditText editText = this.f5495f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
