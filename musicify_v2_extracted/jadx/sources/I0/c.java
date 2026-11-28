package I0;

import androidx.lifecycle.C;
import androidx.lifecycle.H;
import p221k8.C5190g1;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6954c;

    public /* synthetic */ c(Object obj, int i10, Object obj2) {
        this.f6952a = i10;
        this.f6953b = obj;
        this.f6954c = obj2;
    }

    @Override // p506z0.Q
    public final void dispose() {
        switch (this.f6952a) {
            case 0:
                ((H) this.f6953b).removeObserver((b) this.f6954c);
                break;
            default:
                ((C) this.f6953b).getLifecycle().d((C5190g1) this.f6954c);
                break;
        }
    }
}
