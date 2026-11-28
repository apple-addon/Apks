package p102Ee;

import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import p371Re.C5198R0;
import p371Re.C5315m0;
import p452Ve.C7202l;
import p490Xd.C7811d;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: Ee.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1075g implements InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f3380a;

    /* JADX INFO: renamed from: a */
    public boolean m1793a() {
        C5198R0 c5198r0 = (C5198R0) this.f3380a;
        if (!TextUtils.isEmpty(c5198r0.f17813b)) {
            return false;
        }
        C5315m0 c5315m0 = c5198r0.f17828j;
        C5198R0.m7584h(c5315m0);
        return c5315m0.m7793q(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC1078j binderC1078j = new BinderC1078j((C7202l) obj2);
        C1094z c1094z = (C1094z) ((C1081m) obj).m27411z();
        C7811d c7811d = (C7811d) this.f3380a;
        Parcel parcelM1790s = c1094z.m1790s();
        int i10 = C1085q.f3392a;
        parcelM1790s.writeStrongBinder(binderC1078j);
        C1085q.m1801c(parcelM1790s, c7811d);
        c1094z.m1789A(parcelM1790s, 3);
    }

    public /* synthetic */ C1075g(Object obj) {
        this.f3380a = obj;
    }
}
