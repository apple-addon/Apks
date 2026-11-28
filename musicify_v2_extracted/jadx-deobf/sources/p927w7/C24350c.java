package p927w7;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p295O1.C4302p;
import p295O1.C4303q;
import p368Rb.C5068n;
import p438V0.C7017y;
import p488Xb.C7782f;
import p568bc.C9916a;
import p568bc.C9922g;
import p656g8.C18688a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24350c {

    /* JADX INFO: renamed from: a */
    public static final C1852h f82299a = new C1852h(-1452080251, a.f82302a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f82300b = new C1852h(-10872757, b.f82303a, false);

    /* JADX INFO: renamed from: c */
    public static final C1852h f82301c = new C1852h(-1053150300, c.f82304a, false);

    /* JADX INFO: renamed from: w7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f82302a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.actionitem_check, interfaceC25604n2, 6), null, null, C7017y.f23608e, interfaceC25604n2, 3128, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f82303a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.actionitem_delete, interfaceC25604n2, 6), null, null, C7017y.f23608e, interfaceC25604n2, 3128, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w7.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f82304a = new c();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
            String subtitle = str;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(subtitle, "subtitle");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(subtitle) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36162B;
                C18688a c18688aM24820a = C18688a.m24820a(((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36269w, 0L, 0L, 31);
                c18688aM24820a.f60221d = C4303q.m6517p(4294967296L, C4302p.m6500c(c18688aM24820a.f60221d) - 2);
                C7782f.m10248a(null, subtitle, c18688aM24820a.m24823d(interfaceC25604n2), 1, 0, j10, 0L, 0L, false, false, null, interfaceC25604n2, ((iIntValue << 3) & 112) | 3072, 2001);
            }
            return Unit.f64582a;
        }
    }
}
