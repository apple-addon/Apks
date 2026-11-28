package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3591x;
import p253M0.AbstractC3592y;
import p253M0.C3568a;
import p253M0.C3581n;
import p253M0.InterfaceC3582o;

/* JADX INFO: renamed from: z0.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25621s1<T> extends AbstractC3591x implements InterfaceC3582o<T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<T> f88094b;

    /* JADX INFO: renamed from: c */
    public a<T> f88095c;

    /* JADX INFO: renamed from: z0.s1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC3592y {

        /* JADX INFO: renamed from: c */
        public T f88096c;

        public a(long j10, T t9) {
            super(j10);
            this.f88096c = t9;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f88096c = ((a) abstractC3592y).f88096c;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return new a(C3581n.m5537j().mo5487g(), this.f88096c);
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: c */
        public final AbstractC3592y mo5573c(long j10) {
            return new a(C3581n.m5537j().mo5487g(), this.f88096c);
        }
    }

    public C25621s1(T t9, InterfaceC25624t1<T> interfaceC25624t1) {
        this.f88094b = interfaceC25624t1;
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        a<T> aVar = new a<>(abstractC3574gM5537j.mo5487g(), t9);
        if (!(abstractC3574gM5537j instanceof C3568a)) {
            aVar.f12097b = new a(1, t9);
        }
        this.f88095c = aVar;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f88095c;
    }

    @Override // p253M0.InterfaceC3582o
    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<T> mo5551b() {
        return this.f88094b;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f88095c = (a) abstractC3592y;
    }

    @Override // p984z0.InterfaceC25516D1
    public final T getValue() {
        return ((a) C3581n.m5547t(this.f88095c, this)).f88096c;
    }

    @Override // p984z0.InterfaceC25623t0
    public final void setValue(T t9) {
        AbstractC3574g abstractC3574gM5537j;
        a aVar = (a) C3581n.m5535h(this.f88095c);
        if (this.f88094b.mo26594a(aVar.f88096c, t9)) {
            return;
        }
        a<T> aVar2 = this.f88095c;
        synchronized (C3581n.f12048c) {
            abstractC3574gM5537j = C3581n.m5537j();
            ((a) C3581n.m5542o(aVar2, this, abstractC3574gM5537j, aVar)).f88096c = t9;
            Unit unit = Unit.f64582a;
        }
        C3581n.m5541n(abstractC3574gM5537j, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((a) C3581n.m5535h(this.f88095c)).f88096c + ")@" + hashCode();
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: u */
    public final AbstractC3592y mo5574u(AbstractC3592y abstractC3592y, AbstractC3592y abstractC3592y2, AbstractC3592y abstractC3592y3) {
        if (this.f88094b.mo26594a(((a) abstractC3592y2).f88096c, ((a) abstractC3592y3).f88096c)) {
            return abstractC3592y2;
        }
        return null;
    }
}
