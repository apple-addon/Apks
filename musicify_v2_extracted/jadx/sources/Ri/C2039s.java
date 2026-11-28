package Ri;

import kotlin.Unit;
import p426uj.AbstractC6314f;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Ri.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2039s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18431b;

    public /* synthetic */ C2039s(Object obj, int i10) {
        this.f18430a = i10;
        this.f18431b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18430a) {
            case 0:
                p087dj.f it = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return ((C2042v) this.f18431b).O(it);
            default:
                AbstractC6333z it2 = (AbstractC6333z) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                ((AbstractC6314f) this.f18431b).n(it2);
                return Unit.f62964a;
        }
    }
}
