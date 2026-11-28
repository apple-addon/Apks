package p731k8;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p710j8.C19327A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19702D0 {

    /* JADX INFO: renamed from: k8.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity[] f63542a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set<C19327A> f63543b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<C19327A, Unit> f63544c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC3945q f63545d;

        public a(InterfaceC3945q interfaceC3945q, Set set, InterfaceC21233l interfaceC21233l, MediaEntity[] mediaEntityArr) {
            this.f63542a = mediaEntityArr;
            this.f63543b = set;
            this.f63544c = interfaceC21233l;
            this.f63545d = interfaceC3945q;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                MediaEntity[] mediaEntityArr = this.f63542a;
                if (mediaEntityArr != null) {
                    for (MediaEntity mediaEntity : mediaEntityArr) {
                        String title = mediaEntity.getTitle();
                        interfaceC25604n2.mo31810P(1842896250);
                        if (title != null) {
                            final String id2 = mediaEntity.getId();
                            interfaceC25604n2.mo31810P(-537572669);
                            if (id2 != null) {
                                final C19327A c19327a = new C19327A(id2, title);
                                boolean zContains = this.f63543b.contains(c19327a);
                                interfaceC25604n2.mo31810P(1355919344);
                                final InterfaceC21233l<C19327A, Unit> interfaceC21233l = this.f63544c;
                                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c19327a);
                                final InterfaceC3945q interfaceC3945q = this.f63545d;
                                boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(interfaceC3945q) | interfaceC25604n2.mo31809O(id2);
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    objMo31795A = new InterfaceC21222a() { // from class: k8.C0
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            interfaceC21233l.invoke(c19327a);
                                            C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, "GenrePicker_".concat(id2), null, null, null, null, null, null, 1008);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A);
                                }
                                interfaceC25604n2.mo31804J();
                                C19843u0.m26327a(title, zContains, (InterfaceC21222a) objMo31795A, null, interfaceC25604n2, 0, 8);
                            }
                            interfaceC25604n2.mo31804J();
                        }
                        interfaceC25604n2.mo31804J();
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26278a(final Set<C19327A> selectedOptions, final InterfaceC21233l<? super C19327A, Unit> onSelect, final MediaEntity[] mediaEntityArr, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(selectedOptions, "selectedOptions");
        C19981l.m26525g(onSelect, "onSelect");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1775963102);
        if ((((c25613qMo31819i.mo31797C(selectedOptions) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(mediaEntityArr) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C19852x0.m26330a(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "concert_hub_genre_bottom_sheet_body", c25613qMo31819i), C1853i.m3073c(-2102931080, true, new a((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i), selectedOptions, onSelect, mediaEntityArr), c25613qMo31819i), c25613qMo31819i, 48);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(selectedOptions, onSelect, mediaEntityArr, i10) { // from class: k8.B0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Set f63508a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f63509b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ MediaEntity[] f63510c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(49);
                    InterfaceC21233l interfaceC21233l = this.f63509b;
                    MediaEntity[] mediaEntityArr2 = this.f63510c;
                    C19702D0.m26278a(this.f63508a, interfaceC21233l, mediaEntityArr2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
