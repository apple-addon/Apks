package p804oj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p106Ei.InterfaceC1130a;
import p168Hi.AbstractC2028t;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: oj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21246b extends AbstractC0144C implements InterfaceC21249e {

    /* JADX INFO: renamed from: c */
    public final AbstractC2028t f69103c;

    /* JADX INFO: renamed from: d */
    public final C18167f f69104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21246b(InterfaceC1130a interfaceC1130a, AbstractC23607z receiverType, C18167f c18167f, InterfaceC21250f interfaceC21250f) {
        super(receiverType, interfaceC21250f);
        C19981l.m26525g(receiverType, "receiverType");
        this.f69103c = (AbstractC2028t) interfaceC1130a;
        this.f69104d = c18167f;
    }

    @Override // p804oj.InterfaceC21249e
    /* JADX INFO: renamed from: a */
    public final C18167f mo28022a() {
        return this.f69104d;
    }

    public final String toString() {
        return "Cxt { " + this.f69103c + " }";
    }
}
