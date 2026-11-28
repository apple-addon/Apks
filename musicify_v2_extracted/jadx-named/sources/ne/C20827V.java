package ne;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;
import je.C19512b;

/* JADX INFO: renamed from: ne.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20827V extends AbstractC20814H {

    /* JADX INFO: renamed from: g */
    public final IBinder f67584g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC20834b f67585h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20827V(AbstractC20834b abstractC20834b, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC20834b, i10, bundle);
        Objects.requireNonNull(abstractC20834b);
        this.f67585h = abstractC20834b;
        this.f67584g = iBinder;
    }

    @Override // ne.AbstractC20814H
    /* JADX INFO: renamed from: b */
    public final boolean mo27387b() {
        IBinder iBinder = this.f67584g;
        try {
            C20856m.m27427h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC20834b abstractC20834b = this.f67585h;
            if (!abstractC20834b.mo1500A().equals(interfaceDescriptor)) {
                new StringBuilder(abstractC20834b.mo1500A().length() + 34 + String.valueOf(interfaceDescriptor).length());
                return false;
            }
            IInterface iInterfaceMo1505s = abstractC20834b.mo1505s(iBinder);
            if (iInterfaceMo1505s != null && (abstractC20834b.m27394G(2, 4, iInterfaceMo1505s) || abstractC20834b.m27394G(3, 4, iInterfaceMo1505s))) {
                abstractC20834b.f67601X = null;
                Bundle bundleMo24849w = abstractC20834b.mo24849w();
                AbstractC20834b.a aVar = abstractC20834b.f67595M;
                if (aVar == null) {
                    return true;
                }
                aVar.mo7802a(bundleMo24849w);
                return true;
            }
            return false;
        } catch (RemoteException unused) {
        }
    }

    @Override // ne.AbstractC20814H
    /* JADX INFO: renamed from: c */
    public final void mo27388c(C19512b c19512b) {
        AbstractC20834b abstractC20834b = this.f67585h;
        AbstractC20834b.b bVar = abstractC20834b.f67596Q;
        if (bVar != null) {
            bVar.mo7803s(c19512b);
        }
        abstractC20834b.mo24844D(c19512b);
    }
}
