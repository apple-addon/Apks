package p579c8;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.InterfaceC9131C;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: c8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10157h<T extends AbstractC10467u> extends AbstractC10382D<T> implements InterfaceC9131C {

    /* JADX INFO: renamed from: k */
    public final C9134D f37198k = new C9134D(this);

    /* JADX INFO: renamed from: l */
    public InterfaceC9131C f37199l;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: C */
    public void mo2334i(T holder) {
        C19981l.m26525g(holder, "holder");
        this.f37198k.m12777i(AbstractC9187u.b.CREATED);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: E */
    public final void mo2366u(T holder) {
        C19981l.m26525g(holder, "holder");
        this.f37198k.m12777i(AbstractC9187u.b.STARTED);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: F */
    public final void mo10216v(T holder) {
        C19981l.m26525g(holder, "holder");
        this.f37198k.m12777i(AbstractC9187u.b.CREATED);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: H */
    public void mo2348x(int i10, T holder) {
        C19981l.m26525g(holder, "holder");
        C9134D c9134d = this.f37198k;
        if (i10 == 0) {
            c9134d.m12777i(AbstractC9187u.b.RESUMED);
        } else {
            if (i10 != 1) {
                return;
            }
            c9134d.m12777i(AbstractC9187u.b.STARTED);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: I */
    public void mo2337A(T holder) {
        C19981l.m26525g(holder, "holder");
        this.f37198k.m12777i(AbstractC9187u.b.INITIALIZED);
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        AbstractC9187u lifecycle;
        InterfaceC9131C interfaceC9131C = this.f37199l;
        return (interfaceC9131C == null || (lifecycle = interfaceC9131C.getLifecycle()) == null) ? this.f37198k : lifecycle;
    }
}
