package p421uc;

import X2.j;
import X2.s;
import android.content.Context;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.k;
import p135g3.t;
import p236l3.e;
import p263mc.O;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p322pc.c0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76552c;

    public D(ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f76550a = arrayList;
        this.f76551b = interfaceC7000t0;
        this.f76552c = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        String string = ((Context) interfaceC6988n2.y(j.f25517b)).getString(R.string.appwidget_recently_played_title);
        l.f(string, "getString(...)");
        s.a aVar = s.a.f25535a;
        float f10 = b.f67341j;
        e.a(string, t.c(aVar, f10, b.f67329Y, b.f67348r + f10, b.f67330Z), c.a(c.f67363h, ((a) interfaceC6988n2.y(j.f25520e)).f57849e, interfaceC6988n2, 4), 1, interfaceC6988n2, 3072, 0);
        ArrayList arrayList = this.f76550a;
        if (arrayList != null) {
            c0.a(G.j(arrayList, ((Boolean) this.f76551b.getValue()).booleanValue(), ((O.d) this.f76552c.getValue()).f65286c), null, null, C6293a.f76582c, interfaceC6988n2, 24576);
        }
        return Unit.f62964a;
    }
}
