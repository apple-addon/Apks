package p927w7;

import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p212K.C3058w;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24352d {

    /* JADX INFO: renamed from: a */
    public static final C1852h f82305a = new C1852h(-165173477, a.f82306a, false);

    /* JADX INFO: renamed from: w7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f82306a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.playlist_editing_imagepicker, interfaceC25604n2, 6), null, C3058w.m4886b(InterfaceC4280i.a.f14547a, C7017y.f23611h, C8365h.f29043a), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, interfaceC25604n2, 56, 0);
            }
            return Unit.f64582a;
        }
    }
}
