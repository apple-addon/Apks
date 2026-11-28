package p089E1;

import android.os.Parcel;
import android.os.RemoteException;
import be.C9969Q;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import ge.C18730K;
import ge.C18740j;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ke.C19922c;
import p371Re.C5259c4;
import p371Re.InterfaceC5351s0;
import p452Ve.C7202l;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: E1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0958S implements InterfaceC5351s0, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public Object f3100a;

    public /* synthetic */ C0958S(Object obj) {
        this.f3100a = obj;
    }

    @Override // p371Re.InterfaceC5351s0
    /* JADX INFO: renamed from: a */
    public void mo1682a(String str, int i10, IOException iOException, byte[] bArr, Map map) {
        ((C5259c4) this.f3100a).m7709y(str, i10, iOException, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C18730K c18730k = (C18730K) obj;
        C18740j c18740j = (C18740j) c18730k.m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        C9969Q c9969q = (C9969Q) this.f3100a;
        Parcel parcelM20487s = c18740j.m20487s();
        C16717c0.m20496c(parcelM20487s, c9969q.f36494l);
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18740j.m20485M3(parcelM20487s, 18);
        C18740j c18740j2 = (C18740j) c18730k.m27411z();
        C19922c c19922cM20649a2 = C16863s2.m20649a();
        Parcel parcelM20487s2 = c18740j2.m20487s();
        C16717c0.m20495b(parcelM20487s2, c19922cM20649a2);
        c18740j2.m20485M3(parcelM20487s2, 17);
        ((C7202l) obj2).m9686b(null);
    }

    public C0958S() {
        this.f3100a = new AtomicInteger(0);
    }
}
