package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3591x;
import p253M0.AbstractC3592y;
import p253M0.C3581n;
import p253M0.InterfaceC3582o;

/* JADX INFO: renamed from: z0.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25618r1 extends AbstractC3591x implements InterfaceC25620s0, InterfaceC3582o<Long> {

    /* JADX INFO: renamed from: b */
    public a f88092b;

    /* JADX INFO: renamed from: z0.r1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3592y {

        /* JADX INFO: renamed from: c */
        public long f88093c;

        public a(long j10, long j11) {
            super(j10);
            this.f88093c = j11;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.f88093c = ((a) abstractC3592y).f88093c;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return mo5573c(C3581n.m5537j().mo5487g());
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: c */
        public final AbstractC3592y mo5573c(long j10) {
            return new a(j10, this.f88093c);
        }
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f88092b;
    }

    @Override // p253M0.InterfaceC3582o
    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<Long> mo5551b() {
        return C25525G1.f87792a;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f88092b = (a) abstractC3592y;
    }

    @Override // p984z0.InterfaceC25620s0
    /* JADX INFO: renamed from: m */
    public final long mo31952m() {
        return ((a) C3581n.m5547t(this.f88092b, this)).f88093c;
    }

    @Override // p984z0.InterfaceC25620s0
    /* JADX INFO: renamed from: r */
    public final void mo31953r(long j10) {
        AbstractC3574g abstractC3574gM5537j;
        a aVar = (a) C3581n.m5535h(this.f88092b);
        if (aVar.f88093c != j10) {
            a aVar2 = this.f88092b;
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                ((a) C3581n.m5542o(aVar2, this, abstractC3574gM5537j, aVar)).f88093c = j10;
                Unit unit = Unit.f64582a;
            }
            C3581n.m5541n(abstractC3574gM5537j, this);
        }
    }

    public final String toString() {
        return "MutableLongState(value=" + ((a) C3581n.m5535h(this.f88092b)).f88093c + ")@" + hashCode();
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: u */
    public final AbstractC3592y mo5574u(AbstractC3592y abstractC3592y, AbstractC3592y abstractC3592y2, AbstractC3592y abstractC3592y3) {
        if (((a) abstractC3592y2).f88093c == ((a) abstractC3592y3).f88093c) {
            return abstractC3592y2;
        }
        return null;
    }
}
