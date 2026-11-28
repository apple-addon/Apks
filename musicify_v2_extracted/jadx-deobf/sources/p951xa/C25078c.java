package p951xa;

import android.accounts.NetworkErrorException;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: xa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25078c extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f85564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25077b f85565b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C25078c(String str, boolean z10, C25077b c25077b) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f85564a = z10;
        this.f85565b = c25077b;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) throws Throwable {
        if (!this.f85564a) {
            throw th2;
        }
        boolean z10 = th2 instanceof SocketTimeoutException;
        C25077b c25077b = this.f85565b;
        if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
            c25077b.f85548e.postValue(new C11590T0<>(EnumC11592U0.FAIL_RETRY_SUGGESTED, Unit.f64582a, th2));
            return;
        }
        if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
            c25077b.f85548e.postValue(new C11590T0<>(EnumC11592U0.NETWORK_FAIL, Unit.f64582a, th2));
        } else {
            c25077b.f85548e.postValue(new C11590T0<>(EnumC11592U0.FAIL, Unit.f64582a, th2));
        }
    }
}
