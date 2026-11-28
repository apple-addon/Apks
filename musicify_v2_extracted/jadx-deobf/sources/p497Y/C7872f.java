package p497Y;

import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;

/* JADX INFO: renamed from: Y.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7872f extends InterfaceC4280i.c {

    /* JADX INFO: renamed from: L */
    public InterfaceC7867a f26863L;

    public C7872f(InterfaceC7867a interfaceC7867a) {
        this.f26863L = interfaceC7867a;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        m10317r2(this.f26863L);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        InterfaceC7867a interfaceC7867a = this.f26863L;
        if (interfaceC7867a instanceof C7870d) {
            C19981l.m26523e(interfaceC7867a, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C7870d) interfaceC7867a).f26862a.m411s(this);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m10317r2(InterfaceC7867a interfaceC7867a) {
        InterfaceC7867a interfaceC7867a2 = this.f26863L;
        if (interfaceC7867a2 instanceof C7870d) {
            C19981l.m26523e(interfaceC7867a2, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C7870d) interfaceC7867a2).f26862a.m411s(this);
        }
        if (interfaceC7867a instanceof C7870d) {
            ((C7870d) interfaceC7867a).f26862a.m403e(this);
        }
        this.f26863L = interfaceC7867a;
    }
}
