package p400T2;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import p359R2.C4948h;

/* JADX INFO: renamed from: T2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6273e implements KeyListener {

    /* JADX INFO: renamed from: a */
    public final KeyListener f21064a;

    /* JADX INFO: renamed from: b */
    public final a f21065b;

    /* JADX INFO: renamed from: T2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public C6273e(KeyListener keyListener) {
        a aVar = new a();
        this.f21064a = keyListener;
        this.f21065b = aVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f21064a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f21064a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        boolean zM7182a;
        boolean z10;
        this.f21065b.getClass();
        if (i10 != 67) {
            zM7182a = i10 != 112 ? false : C4948h.m7182a(editable, keyEvent, true);
        } else {
            zM7182a = C4948h.m7182a(editable, keyEvent, false);
        }
        if (zM7182a) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || this.f21064a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f21064a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f21064a.onKeyUp(view, editable, i10, keyEvent);
    }
}
