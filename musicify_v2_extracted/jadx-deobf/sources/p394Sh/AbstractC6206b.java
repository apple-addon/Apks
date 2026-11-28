package p394Sh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kg.C19941b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25920f;
import p1000zh.InterfaceC25929o;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1101b;
import p353Qh.EnumC4810g;

/* JADX INFO: renamed from: Sh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6206b implements InterfaceC25929o, InterfaceC0136b, InterfaceC25920f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20909a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f20910b;

    public AbstractC6206b(int i10) {
        this.f20909a = i10;
        switch (i10) {
            case 1:
                this.f20910b = new AtomicReference();
                break;
            default:
                this.f20910b = new AtomicReference();
                break;
        }
    }

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public void mo1545a(InterfaceC0136b interfaceC0136b) {
        C19941b.m26411d(this.f20910b, interfaceC0136b, getClass());
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public void mo3781d(InterfaceC25951c interfaceC25951c) {
        AtomicReference atomicReference = this.f20910b;
        Class<?> cls = getClass();
        Objects.requireNonNull(interfaceC25951c, "next is null");
        while (!atomicReference.compareAndSet(null, interfaceC25951c)) {
            if (atomicReference.get() != null) {
                interfaceC25951c.cancel();
                if (atomicReference.get() != EnumC4810g.CANCELLED) {
                    C19941b.m26410c(cls);
                    return;
                }
                return;
            }
        }
        ((InterfaceC25951c) atomicReference.get()).mo3783s(Long.MAX_VALUE);
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        switch (this.f20909a) {
            case 0:
                EnumC1101b.m1809a(this.f20910b);
                break;
            default:
                EnumC4810g.m7088a(this.f20910b);
                break;
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        switch (this.f20909a) {
            case 0:
                return this.f20910b.get() == EnumC1101b.DISPOSED;
            default:
                return this.f20910b.get() == EnumC4810g.CANCELLED;
        }
    }
}
