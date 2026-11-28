package p927w7;

import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0713r0;
import p201J9.InterfaceC2854a;
import p231Ki.C3369n;
import p294O0.InterfaceC4280i;
import p375Ri.C5465h;
import p375Ri.C5467j;
import p418U.InterfaceC6518d;
import p592d1.InterfaceC18030a;
import p757m1.C20534n0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p828q7.C21866j;
import p828q7.C21867k;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w7.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24321A implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f82169a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditViewModel f82170b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21867k f82171c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f82172d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21866j f82173e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0713r0 f82174f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21222a f82175g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a f82176h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC18030a f82177j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC25623t0 f82178k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC21233l f82179l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC25614q0 f82180x;

    public C24321A(List list, PlaylistEditViewModel playlistEditViewModel, C21867k c21867k, InterfaceC25623t0 interfaceC25623t0, C21866j c21866j, C0713r0 c0713r0, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC18030a interfaceC18030a, InterfaceC25623t0 interfaceC25623t1, InterfaceC21233l interfaceC21233l, InterfaceC25614q0 interfaceC25614q0) {
        this.f82169a = list;
        this.f82170b = playlistEditViewModel;
        this.f82171c = c21867k;
        this.f82172d = interfaceC25623t0;
        this.f82173e = c21866j;
        this.f82174f = c0713r0;
        this.f82175g = interfaceC21222a;
        this.f82176h = interfaceC21222a2;
        this.f82177j = interfaceC18030a;
        this.f82178k = interfaceC25623t1;
        this.f82179l = interfaceC21233l;
        this.f82180x = interfaceC25614q0;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            int i11 = i10 & 126;
            int iIntValue3 = ((Number) this.f82169a.get(iIntValue)).intValue();
            interfaceC25604n2.mo31810P(-1327379251);
            InterfaceC2854a playlistEditSession = this.f82170b.getPlaylistEditSession();
            MediaEntity mediaEntityMo3686k = playlistEditSession != null ? playlistEditSession.mo3686k(iIntValue3) : null;
            interfaceC25604n2.mo31810P(-458456373);
            if (mediaEntityMo3686k != null) {
                interfaceC25604n2.mo31810P(-458454333);
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                InterfaceC4280i interfaceC4280iM27074a = InterfaceC4280i.a.f14547a;
                if (iIntValue == 0) {
                    interfaceC25604n2.mo31810P(-458452073);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C3369n(this.f82180x, 4);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM27074a, (InterfaceC21233l) objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                int i12 = i10;
                C21867k c21867k = this.f82171c;
                InterfaceC25623t0 interfaceC25623t0 = this.f82172d;
                boolean z10 = c21867k.f71218a;
                boolean z11 = z10 || interfaceC25623t0.getValue() == EnumC11156j.REFINING;
                boolean z12 = z10 || interfaceC25623t0.getValue() == EnumC11156j.REFINING;
                interfaceC25604n2.mo31810P(-458430012);
                InterfaceC21222a interfaceC21222a = this.f82176h;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C5465h(interfaceC21222a, 1);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-458424279);
                InterfaceC25623t0 interfaceC25623t1 = this.f82178k;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25623t1);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5467j(interfaceC25623t1, 2);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280i = interfaceC4280iM27074a;
                C24342W.m30543c(interfaceC6518d2, interfaceC4280i, this.f82173e, c21867k, this.f82174f, iIntValue3, iIntValue, mediaEntityMo3686k, this.f82175g, interfaceC21222a2, this.f82177j, (InterfaceC21222a) objMo31795A3, z11, z12, this.f82179l, interfaceC25604n2, (i12 & 14) | ((i11 << 15) & 3670016));
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
