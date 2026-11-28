package androidx.paging;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9310c extends AbstractC9299T.e {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9306a<Object> f33200d;

    public C9310c(C9306a<Object> c9306a) {
        this.f33200d = c9306a;
    }

    @Override // androidx.paging.AbstractC9299T.e
    /* JADX INFO: renamed from: a */
    public final void mo13180a(EnumC6285D type, AbstractC9345x state) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(state, "state");
        Iterator it = this.f33200d.f33179i.iterator();
        while (it.hasNext()) {
            ((InterfaceC21237p) it.next()).invoke(type, state);
        }
    }
}
