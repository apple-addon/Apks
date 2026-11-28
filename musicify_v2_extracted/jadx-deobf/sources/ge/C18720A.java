package ge;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import ke.C19922c;
import p035Bd.C0372u;
import p452Ve.C7202l;
import p750le.InterfaceC20374n;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;

/* JADX INFO: renamed from: ge.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C18720A implements InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f60280a;

    /* JADX INFO: renamed from: b */
    public final Serializable f60281b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C18720A(C18721B c18721b, String[] strArr) {
        this.f60280a = c18721b;
        this.f60281b = strArr;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC21194l m24838a(Class cls) {
        AbstractC21194l abstractC21194l;
        synchronized (this) {
            abstractC21194l = (AbstractC21194l) ((HashMap) this.f60280a).get(new C0372u(cls, false));
        }
        return abstractC21194l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC18754x binderC18754x = new BinderC18754x((C18721B) this.f60280a, (C7202l) obj2);
        C18743m c18743m = (C18743m) ((C18722C) obj).m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        Parcel parcelM20487s = c18743m.m20487s();
        C16717c0.m20496c(parcelM20487s, binderC18754x);
        parcelM20487s.writeStringArray((String[]) this.f60281b);
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18743m.m20485M3(parcelM20487s, 5);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC21194l m24839b(AbstractC21189g abstractC21189g) {
        AbstractC21194l abstractC21194l;
        synchronized (this) {
            abstractC21194l = (AbstractC21194l) ((HashMap) this.f60280a).get(new C0372u(abstractC21189g));
        }
        return abstractC21194l;
    }

    public C18720A() {
        this.f60280a = new HashMap(64);
        this.f60281b = new AtomicReference();
    }
}
