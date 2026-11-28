package p054c8;

import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T extends AbstractC3243u> extends D<T> implements C {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.D f36628k = new androidx.lifecycle.D(this);
    public C l;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: C */
    public void i(T holder) {
        l.g(holder, "holder");
        this.f36628k.i(AbstractC2922u.b.CREATED);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: E */
    public final void u(T holder) {
        l.g(holder, "holder");
        this.f36628k.i(AbstractC2922u.b.STARTED);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: F */
    public final void v(T holder) {
        l.g(holder, "holder");
        this.f36628k.i(AbstractC2922u.b.CREATED);
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: H */
    public void x(int i10, T holder) {
        l.g(holder, "holder");
        androidx.lifecycle.D d10 = this.f36628k;
        if (i10 == 0) {
            d10.i(AbstractC2922u.b.RESUMED);
        } else {
            if (i10 != 1) {
                return;
            }
            d10.i(AbstractC2922u.b.STARTED);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: I */
    public void A(T holder) {
        l.g(holder, "holder");
        this.f36628k.i(AbstractC2922u.b.INITIALIZED);
    }

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        AbstractC2922u lifecycle;
        C c10 = this.l;
        return (c10 == null || (lifecycle = c10.getLifecycle()) == null) ? this.f36628k : lifecycle;
    }
}
