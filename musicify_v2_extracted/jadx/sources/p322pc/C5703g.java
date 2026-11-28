package p322pc;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.k;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5703g implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f68491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f68492c;

    public C5703g(boolean z10, String str, h hVar) {
        this.f68490a = z10;
        this.f68491b = str;
        this.f68492c = hVar;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        interfaceC6988n2.P(571733789);
        if (this.f68490a) {
            String str = this.f68491b;
            if (str == null) {
                str = " ";
            }
            d0.a(str, interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        this.f68492c.invoke(interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
