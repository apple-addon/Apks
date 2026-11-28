package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3591x;
import p253M0.AbstractC3592y;
import p253M0.C3581n;
import p253M0.InterfaceC3582o;

/* JADX INFO: renamed from: z0.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25612p1 extends AbstractC3591x implements InterfaceC25614q0, InterfaceC3582o<Float> {

    /* JADX INFO: renamed from: b */
    public a f88032b;

    /* JADX INFO: renamed from: z0.p1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3592y {

        /* JADX INFO: renamed from: c */
        public float f88033c;

        public a(long j10, float f10) {
            super(j10);
            this.f88033c = f10;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f88033c = ((a) abstractC3592y).f88033c;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return mo5573c(C3581n.m5537j().mo5487g());
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: c */
        public final AbstractC3592y mo5573c(long j10) {
            return new a(j10, this.f88033c);
        }
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f88032b;
    }

    @Override // p984z0.InterfaceC25614q0, p984z0.InterfaceC25557W
    /* JADX INFO: renamed from: a */
    public final float mo31756a() {
        return ((a) C3581n.m5547t(this.f88032b, this)).f88033c;
    }

    @Override // p253M0.InterfaceC3582o
    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<Float> mo5551b() {
        return C25525G1.f87792a;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f88032b = (a) abstractC3592y;
    }

    @Override // p984z0.InterfaceC25614q0
    /* JADX INFO: renamed from: o */
    public final void mo31896o(float f10) {
        AbstractC3574g abstractC3574gM5537j;
        a aVar = (a) C3581n.m5535h(this.f88032b);
        if (aVar.f88033c == f10) {
            return;
        }
        a aVar2 = this.f88032b;
        synchronized (C3581n.f12048c) {
            abstractC3574gM5537j = C3581n.m5537j();
            ((a) C3581n.m5542o(aVar2, this, abstractC3574gM5537j, aVar)).f88033c = f10;
            Unit unit = Unit.f64582a;
        }
        C3581n.m5541n(abstractC3574gM5537j, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((a) C3581n.m5535h(this.f88032b)).f88033c + ")@" + hashCode();
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: u */
    public final AbstractC3592y mo5574u(AbstractC3592y abstractC3592y, AbstractC3592y abstractC3592y2, AbstractC3592y abstractC3592y3) {
        if (((a) abstractC3592y2).f88033c == ((a) abstractC3592y3).f88033c) {
            return abstractC3592y2;
        }
        return null;
    }
}
