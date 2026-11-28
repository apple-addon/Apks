package p567b9;

import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4303q;
import p548a9.C8464u;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9850B {

    /* JADX INFO: renamed from: a */
    public static final C1852h f35949a = new C1852h(-982247325, a.f35950a, false);

    /* JADX INFO: renamed from: b9.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f35950a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8464u.m10972a(0, null, C4303q.m6520s(interfaceC25604n2, R.string.create_id_get_birthday_description), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }
}
