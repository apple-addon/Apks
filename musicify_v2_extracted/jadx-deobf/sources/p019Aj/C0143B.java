package p019Aj;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p040Bi.EnumC0425p;
import p106Ei.InterfaceC1108D;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Aj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0143B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f469a;

    /* JADX INFO: renamed from: b */
    public final Object f470b;

    public /* synthetic */ C0143B(Object obj, int i10) {
        this.f469a = i10;
        this.f470b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f469a) {
            case 0:
                C19981l.m26525g((String) obj, "it");
                return Integer.valueOf(((AtomicInteger) ((AbstractC0144C) this.f470b).f472b).getAndIncrement());
            case 1:
                InterfaceC1108D it = (InterfaceC1108D) obj;
                C19981l.m26525g(it, "it");
                return it.mo1816j().m786r((EnumC0425p) this.f470b);
            default:
                ((ArrayList) this.f470b).get(((Number) obj).intValue());
                return Long.MIN_VALUE;
        }
    }
}
