package p817pc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21605g implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f70179a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70180b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f70181c;

    public C21605g(boolean z10, String str, C1852h c1852h) {
        this.f70179a = z10;
        this.f70180b = str;
        this.f70181c = c1852h;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        interfaceC25604n2.mo31810P(571733789);
        if (this.f70179a) {
            String str = this.f70180b;
            if (str == null) {
                str = " ";
            }
            C21602d0.m28288a(str, interfaceC25604n2, 0);
        }
        interfaceC25604n2.mo31804J();
        this.f70181c.invoke(interfaceC25604n2, 0);
        return Unit.f64582a;
    }
}
