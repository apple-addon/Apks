package p941x0;

import android.view.KeyEvent;
import p649g1.C18622b;
import p803oi.InterfaceC21233l;
import p920w0.C24116i6;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: x0.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24782J implements InterfaceC21233l<C18622b, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24116i6 f84383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f84384b;

    public C24782J(C24116i6 c24116i6, InterfaceC25623t0 interfaceC25623t0) {
        this.f84383a = c24116i6;
        this.f84384b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18622b c18622b) {
        KeyEvent keyEvent = c18622b.f60038a;
        if (!this.f84383a.m30380b()) {
            this.f84384b.setValue(Boolean.FALSE);
        }
        return Boolean.FALSE;
    }
}
