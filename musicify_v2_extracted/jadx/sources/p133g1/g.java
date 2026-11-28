package p133g1;

import O0.i;
import android.view.KeyEvent;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i.c implements f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public l<? super b, Boolean> f58489L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public l<? super b, Boolean> f58490M;

    public g() {
        throw null;
    }

    @Override // p133g1.f
    public final boolean O0(KeyEvent keyEvent) {
        l<? super b, Boolean> lVar = this.f58490M;
        if (lVar != null) {
            return lVar.invoke(new b(keyEvent)).booleanValue();
        }
        return false;
    }

    @Override // p133g1.f
    public final boolean g1(KeyEvent keyEvent) {
        l<? super b, Boolean> lVar = this.f58489L;
        if (lVar != null) {
            return lVar.invoke(new b(keyEvent)).booleanValue();
        }
        return false;
    }
}
