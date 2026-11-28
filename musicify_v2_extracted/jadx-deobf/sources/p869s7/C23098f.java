package p869s7;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23098f {

    /* JADX INFO: renamed from: a */
    public static final C1852h f77089a = new C1852h(1873220227, a.f77090a, false);

    /* JADX INFO: renamed from: s7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f77090a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
            String it = str;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(it, "it");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.search_toplevelcontext_safety_arrow, interfaceC25604n2, 6), "", null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, interfaceC25604n2, 56, 4);
            }
            return Unit.f64582a;
        }
    }
}
