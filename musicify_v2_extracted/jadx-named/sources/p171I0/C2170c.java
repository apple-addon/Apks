package p171I0;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import p731k8.C19795g1;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: I0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2170c implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7020a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7021b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7022c;

    public /* synthetic */ C2170c(Object obj, int i10, Object obj2) {
        this.f7020a = i10;
        this.f7021b = obj;
        this.f7022c = obj2;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        switch (this.f7020a) {
            case 0:
                ((AbstractC9138H) this.f7021b).removeObserver((C2169b) this.f7022c);
                break;
            default:
                ((InterfaceC9131C) this.f7021b).getLifecycle().mo12772d((C19795g1) this.f7022c);
                break;
        }
    }
}
