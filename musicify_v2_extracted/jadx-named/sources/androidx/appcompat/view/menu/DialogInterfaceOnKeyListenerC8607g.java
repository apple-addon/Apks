package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.appcompat.view.menu.C8604d.a;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC8607g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC8610j.a {

    /* JADX INFO: renamed from: a */
    public SubMenuC8613m f29876a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC8598d f29877b;

    /* JADX INFO: renamed from: c */
    public C8604d f29878c;

    @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
    /* JADX INFO: renamed from: c */
    public final void mo11260c(C8606f c8606f, boolean z10) {
        DialogInterfaceC8598d dialogInterfaceC8598d;
        if ((z10 || c8606f == this.f29876a) && (dialogInterfaceC8598d = this.f29877b) != null) {
            dialogInterfaceC8598d.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
    /* JADX INFO: renamed from: d */
    public final boolean mo11261d(C8606f c8606f) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        C8604d c8604d = this.f29878c;
        if (c8604d.f29842f == null) {
            c8604d.f29842f = c8604d.new a();
        }
        this.f29876a.m11249q(c8604d.f29842f.getItem(i10), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f29878c.mo11209c(this.f29876a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC8613m subMenuC8613m = this.f29876a;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f29877b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f29877b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC8613m.m11235c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC8613m.performShortcut(i10, keyEvent, 0);
    }
}
