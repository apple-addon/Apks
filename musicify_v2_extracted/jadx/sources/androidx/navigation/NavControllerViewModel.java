package androidx.navigation;

import E1.M;
import Gj.C1149a;
import O4.C1814y;
import O4.P;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p374s3.a;
import p374s3.b;
import p413u3.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/navigation/NavControllerViewModel;", "Landroidx/lifecycle/b0;", "LO4/P;", "<init>", "()V", "", "backStackEntryId", "", "clear", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/f0;", "getViewModelStore", "(Ljava/lang/String;)Landroidx/lifecycle/f0;", "toString", "()Ljava/lang/String;", "", "viewModelStores", "Ljava/util/Map;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavControllerViewModel extends b0 implements P {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final Map<String, f0> viewModelStores = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.navigation.NavControllerViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public static NavControllerViewModel a(f0 f0Var) {
            b factory = C1814y.f14746a;
            a.C0822a extras = a.C0822a.f75177b;
            l.g(factory, "factory");
            l.g(extras, "extras");
            d dVar = new d(f0Var, factory, extras);
            p445vi.d dVarB = G.f62970a.b(NavControllerViewModel.class);
            String strH = dVarB.h();
            if (strH != null) {
                return (NavControllerViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB);
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }

    public final void clear(String backStackEntryId) {
        l.g(backStackEntryId, "backStackEntryId");
        f0 f0VarRemove = this.viewModelStores.remove(backStackEntryId);
        if (f0VarRemove != null) {
            f0VarRemove.a();
        }
    }

    @Override // O4.P
    public f0 getViewModelStore(String backStackEntryId) {
        l.g(backStackEntryId, "backStackEntryId");
        f0 f0Var = this.viewModelStores.get(backStackEntryId);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0();
        this.viewModelStores.put(backStackEntryId, f0Var2);
        return f0Var2;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        Iterator<f0> it = this.viewModelStores.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.viewModelStores.clear();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        int iIdentityHashCode = System.identityHashCode(this);
        C1149a.h(16);
        sb2.append(M.u(16, ((long) iIdentityHashCode) & 4294967295L));
        sb2.append("} ViewModelStores (");
        Iterator<String> it = this.viewModelStores.keySet().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
