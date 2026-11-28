package p375Ri;

import dj.C18167f;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23575f;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Ri.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5476s implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18670a;

    /* JADX INFO: renamed from: b */
    public final Object f18671b;

    public /* synthetic */ C5476s(Object obj, int i10) {
        this.f18670a = i10;
        this.f18671b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18670a) {
            case 0:
                C18167f it = (C18167f) obj;
                C19981l.m26525g(it, "it");
                return ((C5479v) this.f18671b).m8107O(it);
            default:
                AbstractC23607z it2 = (AbstractC23607z) obj;
                C19981l.m26525g(it2, "it");
                ((AbstractC23575f) this.f18671b).mo3346n(it2);
                return Unit.f64582a;
        }
    }
}
