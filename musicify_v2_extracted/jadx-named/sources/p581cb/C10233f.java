package p581cb;

import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10233f {

    /* JADX INFO: renamed from: a */
    public static final C1852h f37555a = new C1852h(-40917671, a.f37556a, false);

    /* JADX INFO: renamed from: cb.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f37556a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.actionitem_close, interfaceC25604n2, 6), null, null, C23396a.m29690a(interfaceC25604n2, R.color.color_primary), interfaceC25604n2, 56, 4);
            }
            return Unit.f64582a;
        }
    }
}
