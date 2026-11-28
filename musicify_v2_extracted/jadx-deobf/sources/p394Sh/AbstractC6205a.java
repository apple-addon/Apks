package p394Sh;

import java.util.concurrent.atomic.AtomicReference;
import kg.C19941b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;

/* JADX INFO: renamed from: Sh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6205a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<InterfaceC0136b> f20908a = new AtomicReference<>();

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        C19941b.m26411d(this.f20908a, interfaceC0136b, getClass());
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        EnumC1101b.m1809a(this.f20908a);
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f20908a.get() == EnumC1101b.DISPOSED;
    }
}
