package p283ne;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;
import p206je.C5155b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f65928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65929h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(AbstractC5527b abstractC5527b, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC5527b, i10, bundle);
        Objects.requireNonNull(abstractC5527b);
        this.f65929h = abstractC5527b;
        this.f65928g = iBinder;
    }

    @Override // p283ne.H
    public final boolean b() {
        IBinder iBinder = this.f65928g;
        try {
            C5538m.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC5527b abstractC5527b = this.f65929h;
            if (!abstractC5527b.A().equals(interfaceDescriptor)) {
                new StringBuilder(abstractC5527b.A().length() + 34 + String.valueOf(interfaceDescriptor).length());
                return false;
            }
            IInterface iInterfaceS = abstractC5527b.s(iBinder);
            if (iInterfaceS != null && (abstractC5527b.G(2, 4, iInterfaceS) || abstractC5527b.G(3, 4, iInterfaceS))) {
                abstractC5527b.f65945X = null;
                Bundle bundleW = abstractC5527b.w();
                AbstractC5527b.a aVar = abstractC5527b.f65939M;
                if (aVar == null) {
                    return true;
                }
                aVar.a(bundleW);
                return true;
            }
            return false;
        } catch (RemoteException unused) {
        }
    }

    @Override // p283ne.H
    public final void c(C5155b c5155b) {
        AbstractC5527b abstractC5527b = this.f65929h;
        AbstractC5527b.InterfaceC0779b interfaceC0779b = abstractC5527b.f65940Q;
        if (interfaceC0779b != null) {
            interfaceC0779b.s(c5155b);
        }
        abstractC5527b.D(c5155b);
    }
}
