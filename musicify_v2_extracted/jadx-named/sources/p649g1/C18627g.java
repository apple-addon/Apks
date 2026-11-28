package p649g1;

import android.view.KeyEvent;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: g1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18627g extends InterfaceC4280i.c implements InterfaceC18626f {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super C18622b, Boolean> f60042L;

    /* JADX INFO: renamed from: M */
    public InterfaceC21233l<? super C18622b, Boolean> f60043M;

    public C18627g() {
        throw null;
    }

    @Override // p649g1.InterfaceC18626f
    /* JADX INFO: renamed from: O0 */
    public final boolean mo4826O0(KeyEvent keyEvent) {
        InterfaceC21233l<? super C18622b, Boolean> interfaceC21233l = this.f60043M;
        if (interfaceC21233l != null) {
            return interfaceC21233l.invoke(new C18622b(keyEvent)).booleanValue();
        }
        return false;
    }

    @Override // p649g1.InterfaceC18626f
    /* JADX INFO: renamed from: g1 */
    public final boolean mo4829g1(KeyEvent keyEvent) {
        InterfaceC21233l<? super C18622b, Boolean> interfaceC21233l = this.f60042L;
        if (interfaceC21233l != null) {
            return interfaceC21233l.invoke(new C18622b(keyEvent)).booleanValue();
        }
        return false;
    }
}
