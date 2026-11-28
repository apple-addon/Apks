package p804oj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p106Ei.InterfaceC1138e;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: oj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21245a extends AbstractC0144C implements InterfaceC21249e {

    /* JADX INFO: renamed from: c */
    public final InterfaceC1138e f69101c;

    /* JADX INFO: renamed from: d */
    public final C18167f f69102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21245a(InterfaceC1138e interfaceC1138e, AbstractC23607z receiverType, C18167f c18167f) {
        super(receiverType, null);
        C19981l.m26525g(receiverType, "receiverType");
        this.f69101c = interfaceC1138e;
        this.f69102d = c18167f;
    }

    @Override // p804oj.InterfaceC21249e
    /* JADX INFO: renamed from: a */
    public final C18167f mo28022a() {
        return this.f69102d;
    }

    public final String toString() {
        return getType() + ": Ctx { " + this.f69101c + " }";
    }
}
