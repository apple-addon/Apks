package p104Eg;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import com.google.android.gms.internal.measurement.C17204m2;
import com.google.android.gms.internal.measurement.InterfaceC17007L;
import com.google.android.gms.internal.measurement.InterfaceC17229q;
import ge.BinderC18755y;
import ge.C18721B;
import ge.C18722C;
import ge.C18743m;
import java.io.Serializable;
import ke.C19922c;
import p067D1.C0748c;
import p452Ve.C7202l;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: Eg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1096a implements InterfaceC1098c, InterfaceC17007L, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f3396a;

    /* JADX INFO: renamed from: b */
    public final Object f3397b;

    public /* synthetic */ C1096a(Serializable serializable, Object obj) {
        this.f3396a = obj;
        this.f3397b = serializable;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17007L
    /* JADX INFO: renamed from: a */
    public C17204m2 mo1802a(InterfaceC17229q interfaceC17229q) {
        C17204m2 c17204m2M21602d = ((C17204m2) this.f3396a).m21602d();
        String str = (String) this.f3397b;
        c17204m2M21602d.m21603e(str, interfaceC17229q);
        c17204m2M21602d.f55263d.put(str, Boolean.TRUE);
        return c17204m2M21602d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC18755y binderC18755y = new BinderC18755y((C18721B) this.f3396a, (C7202l) obj2);
        C18743m c18743m = (C18743m) ((C18722C) obj).m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        Parcel parcelM20487s = c18743m.m20487s();
        C16717c0.m20496c(parcelM20487s, binderC18755y);
        parcelM20487s.writeStringArray((String[]) this.f3397b);
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18743m.m20485M3(parcelM20487s, 6);
    }

    @Override // p104Eg.InterfaceC1098c
    /* JADX INFO: renamed from: b */
    public StackTraceElement[] mo1386b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        InterfaceC1098c[] interfaceC1098cArr = (InterfaceC1098c[]) this.f3396a;
        StackTraceElement[] stackTraceElementArrMo1386b = stackTraceElementArr;
        for (int i10 = 0; i10 < 1; i10++) {
            InterfaceC1098c interfaceC1098c = interfaceC1098cArr[i10];
            if (stackTraceElementArrMo1386b.length <= 1024) {
                break;
            }
            stackTraceElementArrMo1386b = interfaceC1098c.mo1386b(stackTraceElementArr);
        }
        return stackTraceElementArrMo1386b.length > 1024 ? ((C0748c) this.f3397b).mo1386b(stackTraceElementArrMo1386b) : stackTraceElementArrMo1386b;
    }

    public C1096a(InterfaceC1098c... interfaceC1098cArr) {
        this.f3396a = interfaceC1098cArr;
        this.f3397b = new C0748c();
    }
}
