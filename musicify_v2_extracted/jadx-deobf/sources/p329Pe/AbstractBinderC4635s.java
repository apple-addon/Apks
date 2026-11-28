package p329Pe;

import android.os.Parcel;
import android.os.RemoteException;
import p247Le.BinderC3516m;
import p247Le.BinderC3519p;

/* JADX INFO: renamed from: Pe.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4635s extends BinderC3519p implements InterfaceC4636t {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f15618f = 0;

    @Override // p247Le.BinderC3519p
    /* JADX INFO: renamed from: s */
    public final boolean mo5444s(Parcel parcel, int i10) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        synchronized (((BinderC3516m) this)) {
            throw null;
        }
    }
}
