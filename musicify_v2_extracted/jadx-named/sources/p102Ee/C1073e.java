package p102Ee;

import android.os.Parcel;
import android.os.RemoteException;
import ke.AbstractC19925f;
import p329Pe.C4617a;
import p329Pe.C4623g;
import p452Ve.C7202l;
import p452Ve.InterfaceC7198h;
import p490Xd.C7810c;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: Ee.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1073e implements InterfaceC20374n, InterfaceC7198h {

    /* JADX INFO: renamed from: a */
    public final AbstractC19925f f3377a;

    /* JADX INFO: renamed from: b */
    public final Object f3378b;

    public /* synthetic */ C1073e(AbstractC19925f abstractC19925f, Object obj) {
        this.f3377a = abstractC19925f;
        this.f3378b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C1080l c1080l = (C1080l) this.f3377a;
        BinderC1079k binderC1079k = new BinderC1079k((C7202l) obj2);
        C1094z c1094z = (C1094z) ((C1081m) obj).m27411z();
        Parcel parcelM1790s = c1094z.m1790s();
        int i10 = C1085q.f3392a;
        parcelM1790s.writeStrongBinder(binderC1079k);
        C1085q.m1801c(parcelM1790s, (C7810c) this.f3378b);
        parcelM1790s.writeString(c1080l.f3385l);
        c1094z.m1789A(parcelM1790s, 4);
    }

    @Override // p452Ve.InterfaceC7198h
    public void onCanceled() {
        ((C4617a) this.f3377a).m6910f((C4623g) this.f3378b);
    }
}
