package androidx.navigation;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9167f0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1710a;
import p298O4.C4392y;
import p298O4.InterfaceC4359P;
import p865s3.AbstractC23015a;
import p865s3.C23016b;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m26487d2 = {"Landroidx/navigation/NavControllerViewModel;", "Landroidx/lifecycle/b0;", "LO4/P;", "<init>", "()V", "", "backStackEntryId", "", "clear", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/f0;", "getViewModelStore", "(Ljava/lang/String;)Landroidx/lifecycle/f0;", "toString", "()Ljava/lang/String;", "", "viewModelStores", "Ljava/util/Map;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "navigation-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class NavControllerViewModel extends AbstractC9159b0 implements InterfaceC4359P {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final Map<String, C9167f0> viewModelStores = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.navigation.NavControllerViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static NavControllerViewModel m13106a(C9167f0 c9167f0) {
            C23016b factory = C4392y.f14934a;
            AbstractC23015a.a extras = AbstractC23015a.a.f76903b;
            C19981l.m26525g(factory, "factory");
            C19981l.m26525g(extras, "extras");
            C23411d c23411d = new C23411d(c9167f0, factory, extras);
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(NavControllerViewModel.class);
            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
            if (strMo26514h != null) {
                return (NavControllerViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }

    public final void clear(String backStackEntryId) {
        C19981l.m26525g(backStackEntryId, "backStackEntryId");
        C9167f0 c9167f0Remove = this.viewModelStores.remove(backStackEntryId);
        if (c9167f0Remove != null) {
            c9167f0Remove.m12816a();
        }
    }

    @Override // p298O4.InterfaceC4359P
    public C9167f0 getViewModelStore(String backStackEntryId) {
        C19981l.m26525g(backStackEntryId, "backStackEntryId");
        C9167f0 c9167f0 = this.viewModelStores.get(backStackEntryId);
        if (c9167f0 != null) {
            return c9167f0;
        }
        C9167f0 c9167f1 = new C9167f0();
        this.viewModelStores.put(backStackEntryId, c9167f1);
        return c9167f1;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        Iterator<C9167f0> it = this.viewModelStores.values().iterator();
        while (it.hasNext()) {
            it.next().m12816a();
        }
        this.viewModelStores.clear();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        int iIdentityHashCode = System.identityHashCode(this);
        C1710a.m2894h(16);
        sb2.append(C0953M.m1680u(16, ((long) iIdentityHashCode) & 4294967295L));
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
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
