package p722k;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import p106Ei.C1118N;
import p204Jc.C2859a;
import p457W.C7296K;
import p609e.DialogC18202m;
import p784o.AbstractC20923b;

/* JADX INFO: renamed from: k.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DialogC19623r extends DialogC18202m implements InterfaceC19610e {

    /* JADX INFO: renamed from: d */
    public LayoutInflaterFactory2C19613h f63261d;

    /* JADX INFO: renamed from: e */
    public final C19622q f63262e;

    public DialogC19623r(Context context, int i10) {
        int i11;
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i11 = typedValue.resourceId;
        } else {
            i11 = i10;
        }
        super(context, i11);
        this.f63262e = new C19622q(this);
        AbstractC19611f abstractC19611fM26168c = m26168c();
        if (i10 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i10 = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C19613h) abstractC19611fM26168c).f63212w0 = i10;
        abstractC19611fM26168c.mo26112j();
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26168c().mo26106c(view, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC19611f m26168c() {
        if (this.f63261d == null) {
            AbstractC19611f.c cVar = AbstractC19611f.f63149a;
            this.f63261d = new LayoutInflaterFactory2C19613h(getContext(), getWindow(), this, this);
        }
        return this.f63261d;
    }

    /* JADX INFO: renamed from: d */
    public final void m26169d() {
        C2859a.m4707e(getWindow().getDecorView(), this);
        C7296K.m9765h(getWindow().getDecorView(), this);
        C1118N.m1835h(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m26168c().mo26113k();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        C19622q c19622q = this.f63262e;
        if (c19622q == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i10) {
        return (T) m26168c().mo26108e(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        m26168c().mo26111h();
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m26168c().mo26110g();
        super.onCreate(bundle);
        m26168c().mo26112j();
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        m26168c().mo26114l();
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public void setContentView(int i10) {
        m26169d();
        m26168c().mo26116o(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m26168c().mo26119r(charSequence);
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public void setContentView(View view) {
        m26169d();
        m26168c().mo26117p(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        m26168c().mo26119r(getContext().getString(i10));
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26169d();
        m26168c().mo26118q(view, layoutParams);
    }

    @Override // p722k.InterfaceC19610e
    /* JADX INFO: renamed from: g */
    public final void mo15813g(AbstractC20923b abstractC20923b) {
    }

    @Override // p722k.InterfaceC19610e
    /* JADX INFO: renamed from: p */
    public final void mo15816p(AbstractC20923b abstractC20923b) {
    }
}
