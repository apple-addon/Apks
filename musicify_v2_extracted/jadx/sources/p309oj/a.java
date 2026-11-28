package p309oj;

import Aj.C;
import Ei.InterfaceC1072e;
import kotlin.jvm.internal.l;
import p087dj.f;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends C implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1072e f67423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f67424d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC1072e interfaceC1072e, AbstractC6333z receiverType, f fVar) {
        super(receiverType, null);
        l.g(receiverType, "receiverType");
        this.f67423c = interfaceC1072e;
        this.f67424d = fVar;
    }

    @Override // p309oj.e
    public final f a() {
        return this.f67424d;
    }

    public final String toString() {
        return getType() + ": Ctx { " + this.f67423c + " }";
    }
}
