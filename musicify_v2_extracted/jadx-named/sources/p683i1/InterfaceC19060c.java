package p683i1;

import gi.AbstractC18773a;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: i1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19060c extends InterfaceC4289c {
    /* JADX INFO: renamed from: H1 */
    Object mo25269H1(EnumC19073p enumC19073p, AbstractC18773a abstractC18773a);

    /* JADX INFO: renamed from: J */
    default Object mo25270J(long j10, InterfaceC21237p interfaceC21237p, AbstractC18773a abstractC18773a) {
        return interfaceC21237p.invoke(this, abstractC18773a);
    }

    /* JADX INFO: renamed from: R0 */
    C19072o mo25271R0();

    /* JADX INFO: renamed from: a */
    long mo25272a();

    /* JADX INFO: renamed from: c1 */
    default Object mo25273c1(long j10, InterfaceC21237p interfaceC21237p, AbstractC18773a abstractC18773a) {
        return interfaceC21237p.invoke(this, abstractC18773a);
    }

    InterfaceC21475p1 getViewConfiguration();

    /* JADX INFO: renamed from: s0 */
    default long mo25274s0() {
        return 0L;
    }
}
