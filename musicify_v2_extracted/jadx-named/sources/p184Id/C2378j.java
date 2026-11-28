package p184Id;

import android.content.Context;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse;
import com.apple.android.music.utils.C15597y;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p083Dh.InterfaceC0873e;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p349Qd.C4787b;
import tj.InterfaceC23368k;

/* JADX INFO: renamed from: Id.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C2378j implements InterfaceC2864b, InterfaceC0873e, InterfaceC23368k {

    /* JADX INFO: renamed from: a */
    public final Object f7687a;

    public /* synthetic */ C2378j(Object obj) {
        this.f7687a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        CarrierSoapResponse result = (CarrierSoapResponse) obj;
        C19981l.m26525g(result, "result");
        int statusCode = result.getStatusCode();
        C15597y c15597y = (C15597y) this.f7687a;
        c15597y.f52861p = statusCode;
        c15597y.f52862q = result.getBody();
        c15597y.m19489c();
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        return new C2377i((Context) ((C2865c) this.f7687a).f9433a, new C0236h(), new C4787b(0));
    }

    @Override // tj.InterfaceC23368k
    public void lock() {
        ((ReentrantLock) this.f7687a).lock();
    }

    @Override // tj.InterfaceC23368k
    public void unlock() {
        ((ReentrantLock) this.f7687a).unlock();
    }

    public C2378j(int i10) {
        this.f7687a = new ReentrantLock();
    }
}
