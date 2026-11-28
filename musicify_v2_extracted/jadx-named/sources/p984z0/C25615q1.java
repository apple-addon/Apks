package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3591x;
import p253M0.AbstractC3592y;
import p253M0.C3581n;
import p253M0.InterfaceC3582o;

/* JADX INFO: renamed from: z0.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25615q1 extends AbstractC3591x implements InterfaceC25617r0, InterfaceC3582o<Integer> {

    /* JADX INFO: renamed from: b */
    public a f88089b;

    /* JADX INFO: renamed from: z0.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3592y {

        /* JADX INFO: renamed from: c */
        public int f88090c;

        public a(long j10, int i10) {
            super(j10);
            this.f88090c = i10;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f88090c = ((a) abstractC3592y).f88090c;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return mo5573c(C3581n.m5537j().mo5487g());
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: c */
        public final AbstractC3592y mo5573c(long j10) {
            return new a(j10, this.f88090c);
        }
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f88089b;
    }

    @Override // p253M0.InterfaceC3582o
    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<Integer> mo5551b() {
        return C25525G1.f87792a;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f88089b = (a) abstractC3592y;
    }

    @Override // p984z0.InterfaceC25617r0
    /* JADX INFO: renamed from: f */
    public final void mo31949f(int i10) {
        AbstractC3574g abstractC3574gM5537j;
        a aVar = (a) C3581n.m5535h(this.f88089b);
        if (aVar.f88090c != i10) {
            a aVar2 = this.f88089b;
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                ((a) C3581n.m5542o(aVar2, this, abstractC3574gM5537j, aVar)).f88090c = i10;
                Unit unit = Unit.f64582a;
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        }
    }

    @Override // p984z0.InterfaceC25617r0
    /* JADX INFO: renamed from: p */
    public final int mo31950p() {
        return ((a) C3581n.m5547t(this.f88089b, this)).f88090c;
    }

    public final String toString() {
        return "MutableIntState(value=" + ((a) C3581n.m5535h(this.f88089b)).f88090c + ")@" + hashCode();
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: u */
    public final AbstractC3592y mo5574u(AbstractC3592y abstractC3592y, AbstractC3592y abstractC3592y2, AbstractC3592y abstractC3592y3) {
        if (((a) abstractC3592y2).f88090c == ((a) abstractC3592y3).f88090c) {
            return abstractC3592y2;
        }
        return null;
    }
}
