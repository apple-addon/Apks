package p648g0;

import android.view.ActionMode;
import p196J4.C2756o3;
import p253M0.C3587t;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: g0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18601g implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18596b f59969a;

    public C18601g(C18596b c18596b) {
        this.f59969a = c18596b;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C18596b c18596b = this.f59969a;
        C3587t c3587t = c18596b.f59947e;
        C2756o3 c2756o3 = c3587t.f12071h;
        if (c2756o3 != null) {
            c2756o3.dispose();
        }
        c3587t.m5561a();
        ActionMode actionMode = c18596b.f59950h;
        if (actionMode != null) {
            actionMode.finish();
        }
        c18596b.f59950h = null;
    }
}
