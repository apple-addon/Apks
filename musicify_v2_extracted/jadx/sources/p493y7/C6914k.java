package p493y7;

import D7.d;
import Rb.n;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.jvm.internal.l;
import p308oi.q;
import p411u1.a;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6914k implements q<d, InterfaceC6988n, Integer, v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6914k f85007a = new C6914k();

    @Override // p308oi.q
    public final v invoke(d dVar, InterfaceC6988n interfaceC6988n, Integer num) {
        v vVar;
        d kind = dVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(kind, "kind");
        interfaceC6988n2.P(47099019);
        interfaceC6988n2.P(-940755304);
        if (kind.equals(d.a.f2681a)) {
            interfaceC6988n2.P(294262970);
            vVar = new v(R.drawable.ic_swipe_add, a.a(interfaceC6988n2, R.color.swipe_add_action_bg), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35623J, O1.q.s(interfaceC6988n2, R.string.ax_add_to_library));
            interfaceC6988n2.J();
        } else if (kind.equals(d.b.f2682a)) {
            interfaceC6988n2.P(294272458);
            vVar = new v(R.drawable.ic_swipe_download, a.a(interfaceC6988n2, R.color.swipe_download_action_bg), C2558y.f23307e, O1.q.s(interfaceC6988n2, R.string.ax_download_song));
            interfaceC6988n2.J();
        } else {
            if (!kind.equals(d.C0028d.f2684a) && !kind.equals(d.c.f2683a)) {
                interfaceC6988n2.P(294262028);
                interfaceC6988n2.J();
                throw new p020ai.n();
            }
            interfaceC6988n2.P(294282889);
            vVar = new v(R.drawable.ic_swipe_delete, a.a(interfaceC6988n2, R.color.swipe_delete_action_bg), C2558y.f23307e, O1.q.s(interfaceC6988n2, R.string.delete_from_library));
            interfaceC6988n2.J();
        }
        interfaceC6988n2.J();
        interfaceC6988n2.J();
        return vVar;
    }
}
