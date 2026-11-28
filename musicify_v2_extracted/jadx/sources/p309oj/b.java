package p309oj;

import Aj.C;
import Ei.InterfaceC1068a;
import Hi.AbstractC1220t;
import kotlin.jvm.internal.l;
import p087dj.f;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends C implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1220t f67425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f67426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC1068a interfaceC1068a, AbstractC6333z receiverType, f fVar, f fVar2) {
        super(receiverType, fVar2);
        l.g(receiverType, "receiverType");
        this.f67425c = (AbstractC1220t) interfaceC1068a;
        this.f67426d = fVar;
    }

    @Override // p309oj.e
    public final f a() {
        return this.f67426d;
    }

    public final String toString() {
        return "Cxt { " + this.f67425c + " }";
    }
}
