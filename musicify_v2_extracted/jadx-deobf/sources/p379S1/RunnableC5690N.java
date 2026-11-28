package p379S1;

import com.apple.android.music.social.lightidentity.C15221a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: S1.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5690N implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19271a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19272b;

    public /* synthetic */ RunnableC5690N(Object obj, int i10) {
        this.f19271a = i10;
        this.f19272b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19271a) {
            case 0:
                ((InterfaceC21222a) this.f19272b).invoke();
                break;
            default:
                C15221a c15221a = (C15221a) this.f19272b;
                if (c15221a.isAdded()) {
                    c15221a.m19161h1();
                    c15221a.showLoader(false);
                }
                break;
        }
    }
}
