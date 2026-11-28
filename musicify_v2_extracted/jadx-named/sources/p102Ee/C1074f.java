package p102Ee;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.playlist.events.C10508b;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p219K6.EnumC3240a;
import p452Ve.C7202l;
import p490Xd.C7808a;
import p750le.InterfaceC20374n;
import th.C23343a;

/* JADX INFO: renamed from: Ee.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class C1074f implements InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f3379a;

    /* JADX INFO: renamed from: b */
    public static void m1792b(C1074f c1074f, String errorMessage, EnumC3240a errorType, int i10) {
        if ((i10 & 2) != 0) {
            errorType = EnumC3240a.SESSION;
        }
        c1074f.getClass();
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorType, "errorType");
        ((MutableLiveData) c1074f.f3379a).postValue(new C10508b(errorType, ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC1077i binderC1077i = new BinderC1077i((C7202l) obj2);
        C1094z c1094z = (C1094z) ((C1081m) obj).m27411z();
        C7808a c7808a = (C7808a) this.f3379a;
        Parcel parcelM1790s = c1094z.m1790s();
        int i10 = C1085q.f3392a;
        parcelM1790s.writeStrongBinder(binderC1077i);
        C1085q.m1801c(parcelM1790s, c7808a);
        c1094z.m1789A(parcelM1790s, 1);
    }

    public /* synthetic */ C1074f(Object obj) {
        this.f3379a = obj;
    }

    public C1074f(C23343a c23343a) {
        C0953M.m1673n(c23343a, "Base64 argument cannot be null");
        this.f3379a = c23343a;
    }
}
