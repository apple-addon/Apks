package p132g0;

import J4.C1443o3;
import M0.t;
import android.view.ActionMode;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4984b f58418a;

    public g(C4984b c4984b) {
        this.f58418a = c4984b;
    }

    @Override // p506z0.Q
    public final void dispose() {
        C4984b c4984b = this.f58418a;
        t tVar = c4984b.f58396e;
        C1443o3 c1443o3 = tVar.f11931h;
        if (c1443o3 != null) {
            c1443o3.dispose();
        }
        tVar.a();
        ActionMode actionMode = c4984b.f58399h;
        if (actionMode != null) {
            actionMode.finish();
        }
        c4984b.f58399h = null;
    }
}
