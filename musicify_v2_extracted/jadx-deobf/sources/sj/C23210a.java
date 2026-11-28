package sj;

import dj.C18164c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p803oi.InterfaceC21222a;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: sj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23210a implements InterfaceC1441g {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f77439b = {C19965G.f64588a.mo26499g(new C19993x(C23210a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    public final InterfaceC23366i f77440a;

    public C23210a(C23360c storageManager, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f77440a = new C23360c.h(storageManager, interfaceC21222a);
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c c18164c) {
        return InterfaceC1441g.b.m2481b(this, c18164c);
    }

    @Override // p127Fi.InterfaceC1441g
    public boolean isEmpty() {
        return ((List) C0767v.m1395f(this.f77440a, f77439b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        return ((List) C0767v.m1395f(this.f77440a, f77439b[0])).iterator();
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c c18164c) {
        return InterfaceC1441g.b.m2480a(this, c18164c);
    }
}
