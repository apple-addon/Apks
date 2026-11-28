package p493y7;

import D7.g;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.jvm.internal.l;
import p020ai.n;
import p308oi.q;
import p411u1.a;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6915l implements q<g, InterfaceC6988n, Integer, v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6915l f85008a = new C6915l();

    @Override // p308oi.q
    public final v invoke(g gVar, InterfaceC6988n interfaceC6988n, Integer num) {
        v vVar;
        g kind = gVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(kind, "kind");
        interfaceC6988n2.P(1779539087);
        interfaceC6988n2.P(497263832);
        if (kind.equals(g.a.f2689a)) {
            interfaceC6988n2.P(-1984509357);
            vVar = new v(R.drawable.ic_swipe_addtoqueue, a.a(interfaceC6988n2, R.color.swipe_play_last_action_bg), C2558y.f23307e, O1.q.s(interfaceC6988n2, R.string.add_to_queue));
            interfaceC6988n2.J();
        } else {
            if (!kind.equals(g.b.f2690a)) {
                interfaceC6988n2.P(-1984510508);
                interfaceC6988n2.J();
                throw new n();
            }
            interfaceC6988n2.P(-1984500466);
            vVar = new v(R.drawable.ic_swipe_playnext, a.a(interfaceC6988n2, R.color.swipe_play_next_action_bg), C2558y.f23307e, O1.q.s(interfaceC6988n2, R.string.play_next));
            interfaceC6988n2.J();
        }
        interfaceC6988n2.J();
        interfaceC6988n2.J();
        return vVar;
    }
}
