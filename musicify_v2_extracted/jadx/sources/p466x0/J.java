package p466x0;

import android.view.KeyEvent;
import p133g1.b;
import p308oi.l;
import p446w0.i6;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements l<b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i6 f82538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f82539b;

    public J(i6 i6Var, InterfaceC7000t0 interfaceC7000t0) {
        this.f82538a = i6Var;
        this.f82539b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Boolean invoke(b bVar) {
        KeyEvent keyEvent = bVar.f58485a;
        if (!this.f82538a.b()) {
            this.f82539b.setValue(Boolean.FALSE);
        }
        return Boolean.FALSE;
    }
}
