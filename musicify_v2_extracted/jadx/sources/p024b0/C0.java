package p024b0;

import android.view.KeyEvent;
import p133g1.b;
import p133g1.c;
import p308oi.l;
import p311p0.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements l<b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U0 f34182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f34183b;

    public C0(U0 u9, p0 p0Var) {
        this.f34182a = u9;
        this.f34183b = p0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // p308oi.l
    public final Boolean invoke(b bVar) {
        boolean z10;
        KeyEvent keyEvent = bVar.f58485a;
        if (this.f34182a.a() == G0.Selection && keyEvent.getKeyCode() == 4) {
            z10 = true;
            if (c.j(keyEvent) == 1) {
                this.f34183b.g(null);
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
