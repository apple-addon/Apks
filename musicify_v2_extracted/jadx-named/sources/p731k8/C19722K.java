package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11021s0;
import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.library3.librarypin.C13005c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1853i;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C6010a6;
import p418U.InterfaceC6518d;
import p487Xa.C7752a;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p656g8.C18688a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C23958N2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19722K implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Ticket> f63634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f63635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f63636c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3945q f63637d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f63638e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63639f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MediaEntity f63640g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC12265l f63641h;

    /* JADX WARN: Multi-variable type inference failed */
    public C19722K(List<Ticket> list, MediaEntity mediaEntity, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l2, MediaEntity mediaEntity2, InterfaceC12265l interfaceC12265l) {
        this.f63634a = list;
        this.f63635b = mediaEntity;
        this.f63636c = interfaceC25623t0;
        this.f63637d = interfaceC3945q;
        this.f63638e = interfaceC21233l;
        this.f63639f = interfaceC21233l2;
        this.f63640g = mediaEntity2;
        this.f63641h = interfaceC12265l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            List<Ticket> list = this.f63634a;
            final MediaEntity mediaEntity = this.f63640g;
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l = this.f63639f;
            final MediaEntity mediaEntity2 = this.f63635b;
            if (list != null && mediaEntity2 != null) {
                interfaceC25604n2.mo31810P(-1019544514);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36188a0;
                C18688a c18688a = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n;
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.get_tickets);
                String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.play_button);
                interfaceC25604n2.mo31810P(798414535);
                boolean zMo31797C = interfaceC25604n2.mo31797C(list);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f63636c;
                boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC25623t0);
                InterfaceC3945q interfaceC3945q = this.f63637d;
                boolean zMo31797C2 = zMo31809O | interfaceC25604n2.mo31797C(interfaceC3945q);
                InterfaceC21233l<String, Unit> interfaceC21233l2 = this.f63638e;
                boolean zMo31809O2 = zMo31797C2 | interfaceC25604n2.mo31809O(interfaceC21233l2);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == c26305a) {
                    objMo31795A = new C11021s0(list, interfaceC25623t0, interfaceC3945q, interfaceC21233l2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(798469316);
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31797C(mediaEntity2);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: k8.H
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            MediaEntity mediaEntity3 = mediaEntity;
                            if (mediaEntity3 == null) {
                                mediaEntity3 = mediaEntity2;
                            }
                            interfaceC21233l.invoke(mediaEntity3);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C6010a6.m8389b(null, j10, c18688a, strM6520s, strM6520s2, R.drawable.concert_ticket_icon, R.drawable.button_icon_play_no_horizontal_padding, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 1769472, 1);
                if (interfaceC25623t0.getValue().booleanValue()) {
                    interfaceC25604n2.mo31810P(798480824);
                    boolean zMo31809O4 = interfaceC25604n2.mo31809O(interfaceC25623t0) | interfaceC25604n2.mo31797C(interfaceC3945q);
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C7752a(interfaceC25623t0, 2, interfaceC3945q);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n2.mo31804J();
                    C23958N2.m30303a((InterfaceC21222a) objMo31795A3, null, C23958N2.m30308f(true, interfaceC25604n2, 6, 2), 0.0f, false, null, 0L, 0L, 0.0f, 0L, null, null, null, C1853i.m3073c(-554873237, true, new C19719J(this.f63634a, this.f63641h, this.f63638e, this.f63636c, interfaceC3945q), interfaceC25604n2), interfaceC25604n2, 0, 3072, 8186);
                    interfaceC25604n2 = interfaceC25604n2;
                }
                interfaceC25604n2.mo31804J();
            } else if (mediaEntity2 != null) {
                interfaceC25604n2.mo31810P(-1014723518);
                long j11 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36188a0;
                C18688a c18688a2 = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n;
                String strM6520s3 = C4303q.m6520s(interfaceC25604n2, R.string.play_button);
                interfaceC25604n2.mo31810P(798565699);
                boolean zMo31809O5 = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31797C(mediaEntity2);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O5 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C13005c(interfaceC21233l, mediaEntity, mediaEntity2);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C6010a6.m8388a(null, j11, c18688a2, strM6520s3, R.drawable.button_icon_play, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, 24576);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1014080609);
                interfaceC25604n2.mo31804J();
            }
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
