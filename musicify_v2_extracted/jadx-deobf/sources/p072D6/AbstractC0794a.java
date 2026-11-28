package p072D6;

import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: D6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0794a<T> extends AbstractC25927m<T> {

    /* JADX INFO: renamed from: a */
    public final int f2673a;

    /* JADX INFO: renamed from: b */
    public final String f2674b;

    public AbstractC0794a(int i10, String str) {
        this.f2673a = i10;
        this.f2674b = str;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo1452o();

    /* JADX INFO: renamed from: p */
    public final String m1453p() {
        return String.format("id: %d name: %s", Integer.valueOf(this.f2673a), this.f2674b);
    }

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC0136b mo1454q();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m1455r(InterfaceC25929o<? super T> interfaceC25929o, T t9, Runnable runnable) {
        InterfaceC0136b interfaceC0136bMo1454q = mo1454q();
        if (interfaceC0136bMo1454q != null && interfaceC0136bMo1454q.mo318e()) {
            if (runnable != null) {
                runnable.run();
            }
            m1453p();
        } else {
            if (mo1452o()) {
                interfaceC25929o.onSuccess(t9);
                return;
            }
            if (runnable != null) {
                runnable.run();
            }
            interfaceC25929o.onError(new C0076b(m1453p().concat(" cannot notify result")));
        }
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo1456s(InterfaceC0136b interfaceC0136b);
}
