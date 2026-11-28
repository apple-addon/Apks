package Id;

import android.content.Context;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse;
import com.apple.android.music.utils.C4184y;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class j implements Jd.b, Dh.e, p408tj.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7606a;

    public /* synthetic */ j(Object obj) {
        this.f7606a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        CarrierSoapResponse result = (CarrierSoapResponse) obj;
        kotlin.jvm.internal.l.g(result, "result");
        int statusCode = result.getStatusCode();
        C4184y c4184y = (C4184y) this.f7606a;
        c4184y.f51477p = statusCode;
        c4184y.f51478q = result.getBody();
        c4184y.c();
    }

    @Override // Zh.a
    public Object get() {
        return new i((Context) ((Jd.c) this.f7606a).f9321a, new B3.h(), new Qd.b(0));
    }

    @Override // p408tj.k
    public void lock() {
        ((ReentrantLock) this.f7606a).lock();
    }

    @Override // p408tj.k
    public void unlock() {
        ((ReentrantLock) this.f7606a).unlock();
    }

    public j(int i10) {
        this.f7606a = new ReentrantLock();
    }
}
