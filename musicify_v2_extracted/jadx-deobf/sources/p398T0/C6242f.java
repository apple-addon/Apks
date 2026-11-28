package p398T0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6242f extends InterfaceC4280i.c implements InterfaceC6246j {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super InterfaceC6225G, Unit> f20977L;

    /* JADX INFO: renamed from: M */
    public EnumC6226H f20978M;

    public C6242f() {
        throw null;
    }

    @Override // p398T0.InterfaceC6246j
    /* JADX INFO: renamed from: d */
    public final void mo8547d(EnumC6226H enumC6226H) {
        if (C19981l.m26521c(this.f20978M, enumC6226H)) {
            return;
        }
        this.f20978M = enumC6226H;
        this.f20977L.invoke(enumC6226H);
    }
}
