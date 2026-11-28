package p221k8;

import H0.h;
import S.A;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5240x1 implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f62553a;

    public C5240x1(h hVar) {
        this.f62553a = hVar;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f62553a.invoke(interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
