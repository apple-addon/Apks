package p307Od;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import com.google.android.gms.internal.measurement.C17204m2;
import com.google.android.gms.internal.measurement.InterfaceC17007L;
import com.google.android.gms.internal.measurement.InterfaceC17229q;
import ge.BinderC18756z;
import ge.C18721B;
import ge.C18722C;
import ge.C18743m;
import ke.C19922c;
import p025B3.C0236h;
import p205Jd.InterfaceC2864b;
import p349Qd.C4787b;
import p452Ve.C7202l;
import p535Zh.InterfaceC8343a;
import p750le.InterfaceC20374n;
import sa.C23136d;

/* JADX INFO: renamed from: Od.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4483n implements InterfaceC2864b, InterfaceC17007L, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f15234a;

    /* JADX INFO: renamed from: b */
    public final Object f15235b;

    public /* synthetic */ C4483n(Object obj, Object obj2) {
        this.f15234a = obj;
        this.f15235b = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17007L
    /* JADX INFO: renamed from: a */
    public C17204m2 mo1802a(InterfaceC17229q interfaceC17229q) {
        C17204m2 c17204m2M21602d = ((C17204m2) this.f15234a).m21602d();
        c17204m2M21602d.m21603e((String) this.f15235b, interfaceC17229q);
        return c17204m2M21602d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC18756z binderC18756z = new BinderC18756z((C18721B) this.f15234a, (C7202l) obj2);
        C18743m c18743m = (C18743m) ((C18722C) obj).m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        Parcel parcelM20487s = c18743m.m20487s();
        C16717c0.m20496c(parcelM20487s, binderC18756z);
        parcelM20487s.writeStringArray((String[]) this.f15235b);
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18743m.m20485M3(parcelM20487s, 7);
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        C0236h c0236h = new C0236h();
        C4787b c4787b = new C4787b(0);
        C4470a c4470a = AbstractC4474e.f15208a;
        if (c4470a != null) {
            return new C4482m(c0236h, c4787b, c4470a, (C4491v) ((C23136d) this.f15234a).get(), (InterfaceC8343a) this.f15235b);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
