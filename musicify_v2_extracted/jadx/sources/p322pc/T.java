package p322pc;

import H0.h;
import X2.s;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.D;
import p135g3.z;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Object> f68431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f68432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f68433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68434d;

    public T(List list, int i10, h hVar, float f10) {
        this.f68431a = list;
        this.f68432b = i10;
        this.f68433c = hVar;
        this.f68434d = f10;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        interfaceC6988n2.P(2014529372);
        List<Object> list = this.f68431a;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.f68433c.invoke(it.next(), interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        int size = this.f68432b - list.size();
        for (int i10 = 0; i10 < size; i10++) {
            D.a(B.f(s.a.f25535a, this.f68434d), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
