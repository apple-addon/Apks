package p970y7;

import ai.C8537n;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0798d;
import p295O1.C4303q;
import p368Rb.C5068n;
import p438V0.C7017y;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25317k implements InterfaceC21238q<InterfaceC0798d, InterfaceC25604n, Integer, C25328v> {

    /* JADX INFO: renamed from: a */
    public static final C25317k f86895a = new C25317k();

    @Override // p803oi.InterfaceC21238q
    public final C25328v invoke(InterfaceC0798d interfaceC0798d, InterfaceC25604n interfaceC25604n, Integer num) {
        C25328v c25328v;
        InterfaceC0798d kind = interfaceC0798d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(kind, "kind");
        interfaceC25604n2.mo31810P(47099019);
        interfaceC25604n2.mo31810P(-940755304);
        if (kind.equals(InterfaceC0798d.a.f2683a)) {
            interfaceC25604n2.mo31810P(294262970);
            c25328v = new C25328v(R.drawable.ic_swipe_add, C23396a.m29690a(interfaceC25604n2, R.color.swipe_add_action_bg), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J, C4303q.m6520s(interfaceC25604n2, R.string.ax_add_to_library));
            interfaceC25604n2.mo31804J();
        } else if (kind.equals(InterfaceC0798d.b.f2684a)) {
            interfaceC25604n2.mo31810P(294272458);
            c25328v = new C25328v(R.drawable.ic_swipe_download, C23396a.m29690a(interfaceC25604n2, R.color.swipe_download_action_bg), C7017y.f23608e, C4303q.m6520s(interfaceC25604n2, R.string.ax_download_song));
            interfaceC25604n2.mo31804J();
        } else {
            if (!kind.equals(InterfaceC0798d.d.f2686a) && !kind.equals(InterfaceC0798d.c.f2685a)) {
                interfaceC25604n2.mo31810P(294262028);
                interfaceC25604n2.mo31804J();
                throw new C8537n();
            }
            interfaceC25604n2.mo31810P(294282889);
            c25328v = new C25328v(R.drawable.ic_swipe_delete, C23396a.m29690a(interfaceC25604n2, R.color.swipe_delete_action_bg), C7017y.f23608e, C4303q.m6520s(interfaceC25604n2, R.string.delete_from_library));
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31804J();
        return c25328v;
    }
}
