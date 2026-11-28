package W;

import p446w0.DialogC6473p2;

/* JADX INFO: renamed from: W.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2636d0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24489b;

    public /* synthetic */ C2636d0(Object obj, int i10) {
        this.f24488a = i10;
        this.f24489b = obj;
    }

    @Override // p506z0.Q
    public final void dispose() {
        switch (this.f24488a) {
            case 0:
                ((C2632b0) this.f24489b).f24473f = true;
                break;
            default:
                DialogC6473p2 dialogC6473p2 = (DialogC6473p2) this.f24489b;
                dialogC6473p2.dismiss();
                dialogC6473p2.f79593h.d();
                break;
        }
    }
}
