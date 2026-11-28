package p648g0;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import p419U0.C6544d;

/* JADX INFO: renamed from: g0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ActionModeCallbackC18610p extends ActionMode.Callback2 implements ActionMode.Callback {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18616v f59983a;

    public ActionModeCallbackC18610p(InterfaceC18616v interfaceC18616v) {
        this.f59983a = interfaceC18616v;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        this.f59983a.getClass();
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f59983a.mo24730b(menu);
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.f59983a.onDestroyActionMode();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C6544d c6544dMo24729a = this.f59983a.mo24729a();
        rect.set(Math.round(c6544dMo24729a.f22021a), Math.round(c6544dMo24729a.f22022b), Math.round(c6544dMo24729a.f22023c), Math.round(c6544dMo24729a.f22024d));
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f59983a.mo24731c(menu);
    }
}
