package p970y7;

import ai.C8537n;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0801g;
import p295O1.C4303q;
import p438V0.C7017y;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25318l implements InterfaceC21238q<InterfaceC0801g, InterfaceC25604n, Integer, C25328v> {

    /* JADX INFO: renamed from: a */
    public static final C25318l f86896a = new C25318l();

    @Override // p803oi.InterfaceC21238q
    public final C25328v invoke(InterfaceC0801g interfaceC0801g, InterfaceC25604n interfaceC25604n, Integer num) {
        C25328v c25328v;
        InterfaceC0801g kind = interfaceC0801g;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(kind, "kind");
        interfaceC25604n2.mo31810P(1779539087);
        interfaceC25604n2.mo31810P(497263832);
        if (kind.equals(InterfaceC0801g.a.f2691a)) {
            interfaceC25604n2.mo31810P(-1984509357);
            c25328v = new C25328v(R.drawable.ic_swipe_addtoqueue, C23396a.m29690a(interfaceC25604n2, R.color.swipe_play_last_action_bg), C7017y.f23608e, C4303q.m6520s(interfaceC25604n2, R.string.add_to_queue));
            interfaceC25604n2.mo31804J();
        } else {
            if (!kind.equals(InterfaceC0801g.b.f2692a)) {
                interfaceC25604n2.mo31810P(-1984510508);
                interfaceC25604n2.mo31804J();
                throw new C8537n();
            }
            interfaceC25604n2.mo31810P(-1984500466);
            c25328v = new C25328v(R.drawable.ic_swipe_playnext, C23396a.m29690a(interfaceC25604n2, R.color.swipe_play_next_action_bg), C7017y.f23608e, C4303q.m6520s(interfaceC25604n2, R.string.play_next));
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31804J();
        return c25328v;
    }
}
