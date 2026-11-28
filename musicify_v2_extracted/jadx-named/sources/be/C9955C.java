package be;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import ge.C18730K;
import ge.C18740j;
import java.util.HashMap;
import ke.C19922c;
import p108F.C1228w;
import p452Ve.C7202l;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: be.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C9955C implements InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f36455a;

    /* JADX INFO: renamed from: b */
    public Object f36456b;

    /* JADX INFO: renamed from: c */
    public Object f36457c;

    public /* synthetic */ C9955C(C9969Q c9969q, String str, String str2) {
        this.f36455a = c9969q;
        this.f36456b = str;
        this.f36457c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) {
        C7202l c7202l = (C7202l) obj2;
        String str = (String) this.f36456b;
        String str2 = (String) this.f36457c;
        C18730K c18730k = (C18730K) obj;
        C9969Q c9969q = (C9969Q) this.f36455a;
        HashMap map = c9969q.f36489C;
        long jIncrementAndGet = c9969q.f36500r.incrementAndGet();
        c9969q.m14222i();
        try {
            map.put(Long.valueOf(jIncrementAndGet), c7202l);
            Context context = c18730k.f67607c;
            C19922c c19922cM20649a = C16863s2.m20649a();
            C18740j c18740j = (C18740j) c18730k.m27411z();
            Parcel parcelM20487s = c18740j.m20487s();
            parcelM20487s.writeString(str);
            parcelM20487s.writeString(str2);
            parcelM20487s.writeLong(jIncrementAndGet);
            C16717c0.m20495b(parcelM20487s, c19922cM20649a);
            c18740j.m20485M3(parcelM20487s, 9);
        } catch (RemoteException e10) {
            map.remove(Long.valueOf(jIncrementAndGet));
            c7202l.m9685a(e10);
        }
    }

    public C9955C(int i10) {
        this.f36455a = i10 != 1 ? new C1228w(i10) : null;
    }
}
