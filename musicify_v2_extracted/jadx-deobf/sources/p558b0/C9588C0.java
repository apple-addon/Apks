package p558b0;

import android.view.KeyEvent;
import p649g1.C18622b;
import p649g1.C18623c;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;

/* JADX INFO: renamed from: b0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9588C0 implements InterfaceC21233l<C18622b, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9641U0 f34704a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21353p0 f34705b;

    public C9588C0(C9641U0 c9641u0, C21353p0 c21353p0) {
        this.f34704a = c9641u0;
        this.f34705b = c21353p0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18622b c18622b) {
        boolean z10;
        KeyEvent keyEvent = c18622b.f60038a;
        if (this.f34704a.m14001a() == EnumC9600G0.Selection && keyEvent.getKeyCode() == 4) {
            z10 = true;
            if (C18623c.m24755j(keyEvent) == 1) {
                this.f34705b.m28114g(null);
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
