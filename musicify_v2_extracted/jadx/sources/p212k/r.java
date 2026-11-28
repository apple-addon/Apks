package p212k;

import Ei.N;
import Jc.a;
import W.K;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import p089e.m;
import p289o.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class r extends m implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f61661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f61662e;

    public r(Context context, int i10) {
        int i11;
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i11 = typedValue.resourceId;
        } else {
            i11 = i10;
        }
        super(context, i11);
        this.f61662e = new q(this);
        f fVarC = c();
        if (i10 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i10 = typedValue2.resourceId;
        }
        ((h) fVarC).f61613w0 = i10;
        fVarC.j();
    }

    @Override // p089e.m, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().c(view, layoutParams);
    }

    public final f c() {
        if (this.f61661d == null) {
            f.c cVar = f.f61551a;
            this.f61661d = new h(getContext(), getWindow(), this, this);
        }
        return this.f61661d;
    }

    public final void d() {
        a.e(getWindow().getDecorView(), this);
        K.h(getWindow().getDecorView(), this);
        N.h(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        c().k();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        q qVar = this.f61662e;
        if (qVar == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i10) {
        return (T) c().e(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().h();
    }

    @Override // p089e.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().g();
        super.onCreate(bundle);
        c().j();
    }

    @Override // p089e.m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        c().l();
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(int i10) {
        d();
        c().o(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().r(charSequence);
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(View view) {
        d();
        c().p(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        c().r(getContext().getString(i10));
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        c().q(view, layoutParams);
    }

    @Override // p212k.e
    public final void g(b bVar) {
    }

    @Override // p212k.e
    public final void p(b bVar) {
    }
}
