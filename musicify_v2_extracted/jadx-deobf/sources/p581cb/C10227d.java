package p581cb;

import ac.C8478e;
import ac.C8480g;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p295O1.C4303q;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10227d {

    /* JADX INFO: renamed from: a */
    public static final C1852h f37524a = new C1852h(807316501, a.f37529a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f37525b = new C1852h(189346584, b.f37530a, false);

    /* JADX INFO: renamed from: c */
    public static final C1852h f37526c = new C1852h(1415012377, c.f37531a, false);

    /* JADX INFO: renamed from: d */
    public static final C1852h f37527d = new C1852h(-656904199, d.f37532a, false);

    /* JADX INFO: renamed from: e */
    public static final C1852h f37528e = new C1852h(833664506, e.f37533a, false);

    /* JADX INFO: renamed from: cb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f37529a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C10222b0.m14729f(C4303q.m6520s(interfaceC25604n2, R.string.social_profile_edit_privacy_heading), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f37530a = new b();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C10222b0.m14729f(C4303q.m6520s(interfaceC25604n2, R.string.social_profile_edit_shared_playlist), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f37531a = new c();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C10222b0.m14729f(C4303q.m6520s(interfaceC25604n2, R.string.social_profile_edit_privacy_setting_title), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final d f37532a = new d();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8480g.m10975a(null, C4303q.m6520s(interfaceC25604n2, R.string.social_profile_delete_confirmation_dialog_title), null, 0L, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f37533a = new e();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8478e.m10974a(null, C4303q.m6520s(interfaceC25604n2, R.string.social_profile_delete_confirmation_dialog_msg), null, 0L, 0, interfaceC25604n2, 0, 29);
            }
            return Unit.f64582a;
        }
    }
}
