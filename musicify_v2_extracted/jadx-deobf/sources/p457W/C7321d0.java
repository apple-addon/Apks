package p457W;

import p920w0.DialogC24168p2;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: W.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7321d0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24809b;

    public /* synthetic */ C7321d0(Object obj, int i10) {
        this.f24808a = i10;
        this.f24809b = obj;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        switch (this.f24808a) {
            case 0:
                ((C7317b0) this.f24809b).f24793f = true;
                break;
            default:
                DialogC24168p2 dialogC24168p2 = (DialogC24168p2) this.f24809b;
                dialogC24168p2.dismiss();
                dialogC24168p2.f81404h.m28173d();
                break;
        }
    }
}
