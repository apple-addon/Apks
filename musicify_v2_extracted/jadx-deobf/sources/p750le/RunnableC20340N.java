package p750le;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.api.Scope;
import java.util.Objects;
import java.util.Set;
import je.C19512b;
import ne.C20812F;
import ne.C20849i0;
import ne.C20856m;
import ne.InterfaceC20848i;
import p412Te.C6457k;

/* JADX INFO: renamed from: le.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20340N implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6457k f66006a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC20341O f66007b;

    public RunnableC20340N(BinderC20341O binderC20341O, C6457k c6457k) {
        this.f66006a = c6457k;
        Objects.requireNonNull(binderC20341O);
        this.f66007b = binderC20341O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC20848i c20849i0;
        Set<Scope> set;
        BinderC20341O binderC20341O = this.f66007b;
        binderC20341O.getClass();
        C6457k c6457k = this.f66006a;
        C19512b c19512b = c6457k.f21733b;
        if (c19512b.m25882a0()) {
            C20812F c20812f = c6457k.f21734c;
            C20856m.m27427h(c20812f);
            C19512b c19512b2 = c20812f.f67563c;
            if (!c19512b2.m25882a0()) {
                String strValueOf = String.valueOf(c19512b2);
                new Exception();
                "Sign-in succeeded with resolve account failure: ".concat(strValueOf);
                binderC20341O.f66015l.m26801b(c19512b2);
                binderC20341O.f66014k.mo5455j();
                return;
            }
            C20328B c20328b = binderC20341O.f66015l;
            IBinder iBinder = c20812f.f67562b;
            if (iBinder == null) {
                c20849i0 = null;
            } else {
                int i10 = InterfaceC20848i.a.f67680f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c20849i0 = iInterfaceQueryLocalInterface instanceof InterfaceC20848i ? (InterfaceC20848i) iInterfaceQueryLocalInterface : new C20849i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }
            c20328b.getClass();
            if (c20849i0 == null || (set = binderC20341O.f66012i) == null) {
                new Exception();
                c20328b.m26801b(new C19512b(4, null, null));
            } else {
                c20328b.f65981c = c20849i0;
                c20328b.f65982d = set;
                if (c20328b.f65983e) {
                    c20328b.f65979a.mo26394h(c20849i0, set);
                }
            }
        } else {
            binderC20341O.f66015l.m26801b(c19512b);
        }
        binderC20341O.f66014k.mo5455j();
    }
}
