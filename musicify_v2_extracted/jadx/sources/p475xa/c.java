package p475xa;

import Nj.D;
import android.accounts.NetworkErrorException;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import p108ei.a;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f83710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f83711b;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, boolean z10, b bVar) {
        D.a aVar = D.a.f13561a;
        this.f83710a = z10;
        this.f83711b = bVar;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(e eVar, Throwable th2) throws Throwable {
        if (!this.f83710a) {
            throw th2;
        }
        boolean z10 = th2 instanceof SocketTimeoutException;
        b bVar = this.f83711b;
        if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
            bVar.f83694e.postValue(new T0<>(U0.FAIL_RETRY_SUGGESTED, Unit.f62964a, th2));
            return;
        }
        if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
            bVar.f83694e.postValue(new T0<>(U0.NETWORK_FAIL, Unit.f62964a, th2));
        } else {
            bVar.f83694e.postValue(new T0<>(U0.FAIL, Unit.f62964a, th2));
        }
    }
}
