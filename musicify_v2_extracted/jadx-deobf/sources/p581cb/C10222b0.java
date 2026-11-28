package p581cb;

import ac.C8475b;
import ai.C8541r;
import android.net.Uri;
import android.view.View;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.AbstractC15302a;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p000A.C0001b;
import p032Ba.C0280C;
import p048C4.C0558f;
import p089E1.C0953M;
import p116F7.C1323f;
import p116F7.C1330m;
import p116F7.C1331n;
import p116F7.C1343z;
import p118F9.C1365k;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2044B0;
import p170I.C2056H0;
import p170I.C2110g;
import p195J3.C2444A;
import p195J3.C2448C;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C2962K0;
import p212K.C2980U;
import p212K.C2993a0;
import p212K.C3058w;
import p228Kf.C3300f;
import p234L0.C3408a;
import p234L0.C3411d;
import p234L0.C3428u;
import p253M0.C3584q;
import p253M0.C3588u;
import p279N5.C3861P;
import p279N5.C3864T;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4345B;
import p298O4.C4388u;
import p345Q9.C4767k;
import p345Q9.C4772p;
import p363R6.C5033b;
import p368Rb.C5063i;
import p368Rb.C5064j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5626s;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5643x1;
import p377S.C5647z;
import p389Sb.C5948S0;
import p389Sb.C6077j3;
import p389Sb.C6102n0;
import p389Sb.C6108o;
import p389Sb.C6109o0;
import p389Sb.C6116p0;
import p389Sb.C6152u1;
import p397T.C6218a;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p436Uj.C6866A;
import p437V.C6947s;
import p438V0.AbstractC7014v;
import p438V0.C6981a0;
import p438V0.C7017y;
import p449Vb.C7124b0;
import p503Y5.C7935r;
import p539a0.C8365h;
import p567b9.C9893n;
import p567b9.C9896q;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p602db.C18075a;
import p602db.C18076b;
import p602db.C18077c;
import p656g8.C18688a;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p862s0.C23005a;
import p888u1.C23396a;
import p888u1.C23398c;
import p888u1.C23401f;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24178q5;
import p920w0.C24199t5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10222b0 {

    /* JADX INFO: renamed from: cb.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.screens.SocialProfileEditScreenKt$EditProfileLoadedContent$1$1", m24904f = "SocialProfileEditScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f37479a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37480b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<String> f37481c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25623t0<String> interfaceC25623t1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37479a = str;
            this.f37480b = interfaceC25623t0;
            this.f37481c = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37479a, this.f37480b, this.f37481c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            String str = this.f37479a;
            if (str != null) {
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f37480b;
                if (!interfaceC25623t0.getValue().booleanValue()) {
                    this.f37481c.setValue(str);
                    interfaceC25623t0.setValue(Boolean.TRUE);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Uri f37482a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18076b f37483b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<String> f37484c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<String> f37485d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<Unit> f37486e;

        public b(Uri uri, C18076b c18076b, InterfaceC25623t0<String> interfaceC25623t0, InterfaceC25623t0<String> interfaceC25623t1, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f37482a = uri;
            this.f37483b = c18076b;
            this.f37484c = interfaceC25623t0;
            this.f37485d = interfaceC25623t1;
            this.f37486e = interfaceC21222a;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0046  */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC25623t0<String> interfaceC25623t0 = this.f37484c;
                String value = interfaceC25623t0.getValue();
                InterfaceC25623t0<String> interfaceC25623t1 = this.f37485d;
                String value2 = interfaceC25623t1.getValue();
                Comparable comparable = this.f37482a;
                if (comparable == null) {
                    comparable = this.f37483b.f58198c;
                } else {
                    if (comparable.equals(Uri.EMPTY)) {
                        comparable = null;
                    }
                    if (comparable == null) {
                        comparable = this.f37483b.f58198c;
                    }
                }
                Comparable comparable2 = comparable;
                interfaceC25604n2.mo31810P(-960595139);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C9893n(interfaceC25623t0, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-960593473);
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25623t1);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C7124b0(interfaceC25623t1, 1);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A2;
                Object objM3c = C0001b.m3c(interfaceC25604n2, -960590085);
                if (objM3c == c26305a) {
                    objM3c = new C10225c0(0);
                    interfaceC25604n2.mo31830t(objM3c);
                }
                interfaceC25604n2.mo31804J();
                C10279y.m14756a(value, value2, comparable2, interfaceC21233l, interfaceC21233l2, this.f37486e, (InterfaceC21237p) objM3c, C5550O0.m8149g(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.margin_24), C10248k.f37609d), interfaceC25604n2, 1572864);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37487a;

        public c(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37487a = interfaceC25623t0;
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
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_privacy_everyone);
                String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_privacy_everyone_subtitle);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f37487a;
                boolean z10 = !interfaceC25623t0.getValue().booleanValue();
                interfaceC25604n2.mo31810P(-960565051);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C6947s(interfaceC25623t0, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C10222b0.m14727d(strM6520s, strM6520s2, z10, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37488a;

        public d(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37488a = interfaceC25623t0;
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
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_privacy_selected_people);
                String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_privacy_selected_people_subtitle);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f37488a;
                boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
                interfaceC25604n2.mo31810P(-960551708);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C4345B(interfaceC25623t0, 5);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C10222b0.m14727d(strM6520s, strM6520s2, zBooleanValue, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21238q<Boolean, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18075a f37489a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3584q<C18075a> f37490b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f37491c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C5948S0 f37492d;

        public e(C18075a c18075a, C3584q<C18075a> c3584q, int i10, C5948S0 c5948s0) {
            this.f37489a = c18075a;
            this.f37490b = c3584q;
            this.f37491c = i10;
            this.f37492d = c5948s0;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
            boolean zBooleanValue = bool.booleanValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31813c(zBooleanValue) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(-1035048866);
                long j10 = zBooleanValue ? ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36214x : C7017y.f23611h;
                interfaceC25604n2.mo31804J();
                boolean z10 = !zBooleanValue;
                interfaceC25604n2.mo31810P(-1035038038);
                C3584q<C18075a> c3584q = this.f37490b;
                boolean zMo31809O = interfaceC25604n2.mo31809O(c3584q);
                int i10 = this.f37491c;
                boolean zMo31815e = zMo31809O | interfaceC25604n2.mo31815e(i10);
                C18075a c18075a = this.f37489a;
                boolean zMo31809O2 = zMo31815e | interfaceC25604n2.mo31809O(c18075a);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10228d0(c3584q, i10, c18075a);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                String key = C0001b.m5e("pl_", c18075a.f58191a);
                C5948S0 dragDropState = this.f37492d;
                C19981l.m26525g(dragDropState, "dragDropState");
                C19981l.m26525g(key, "key");
                C10222b0.m14730g(this.f37489a, z10, interfaceC21222a, C19051M.m25265b(aVar, dragDropState, new C6102n0(dragDropState, key)), C3058w.m4886b(aVar, j10, C6981a0.f23513a), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37493a;

        public f(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37493a = interfaceC25623t0;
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
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f37493a;
                boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
                interfaceC25604n2.mo31810P(-960496922);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C9896q(interfaceC25623t0, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C10222b0.m14731h(zBooleanValue, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f37494a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37495b;

        public g(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37494a = interfaceC21222a;
            this.f37495b = interfaceC25623t0;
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
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_edit_delete_profile);
                C25519E1 c25519e1 = C5068n.f17225d;
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36198h;
                C18688a c18688a = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l;
                long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36202l;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                interfaceC25604n2.mo31810P(-960478933);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10231e0(this.f37495b, 0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C6152u1.m8442a(strM6520s, this.f37494a, C5589f1.m8194e(C5550O0.m8148f(C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A, 15), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding)), 1.0f), null, j11, j10, c18688a, false, interfaceC25604n2, 0, C13449BR.explanation);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f37496a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<C18077c, Unit> f37497b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3584q<C18075a> f37498c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<String> f37499d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0<String> f37500e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37501f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37502g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C18076b f37503h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f37504j;

        public h(InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, C3584q c3584q, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, C18076b c18076b, List list) {
            this.f37496a = interfaceC21222a;
            this.f37497b = interfaceC21233l;
            this.f37498c = c3584q;
            this.f37499d = interfaceC25623t0;
            this.f37500e = interfaceC25623t1;
            this.f37501f = interfaceC25623t2;
            this.f37502g = interfaceC25623t3;
            this.f37503h = c18076b;
            this.f37504j = list;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iMo8226a = C5620q.f19077a.mo8226a(InterfaceC4280i.a.f14547a, InterfaceC4274c.a.f14521b);
                interfaceC25604n2.mo31810P(-944919216);
                boolean zMo31809O = interfaceC25604n2.mo31809O(this.f37497b) | interfaceC25604n2.mo31809O(this.f37498c) | interfaceC25604n2.mo31809O(this.f37499d) | interfaceC25604n2.mo31809O(this.f37500e) | interfaceC25604n2.mo31809O(this.f37501f) | interfaceC25604n2.mo31809O(this.f37502g) | interfaceC25604n2.mo31797C(this.f37503h) | interfaceC25604n2.mo31797C(this.f37504j);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    final InterfaceC25623t0<String> interfaceC25623t0 = this.f37499d;
                    final InterfaceC25623t0<String> interfaceC25623t1 = this.f37500e;
                    final InterfaceC21233l<C18077c, Unit> interfaceC21233l = this.f37497b;
                    final C3584q<C18075a> c3584q = this.f37498c;
                    final C18076b c18076b = this.f37503h;
                    final List<String> list = this.f37504j;
                    final InterfaceC25623t0<Boolean> interfaceC25623t2 = this.f37501f;
                    final InterfaceC25623t0<Boolean> interfaceC25623t3 = this.f37502g;
                    InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: cb.f0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            ArrayList arrayList = new ArrayList();
                            ListIterator listIterator = c3584q.listIterator();
                            while (true) {
                                C3588u c3588u = (C3588u) listIterator;
                                if (!c3588u.hasNext()) {
                                    break;
                                }
                                Object next = c3588u.next();
                                if (((C18075a) next).f58195e) {
                                    arrayList.add(next);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((C18075a) it.next()).f58191a);
                            }
                            String string = C1708A.m2880k0((String) interfaceC25623t0.getValue()).toString();
                            String string2 = C1708A.m2880k0((String) interfaceC25623t1.getValue()).toString();
                            InterfaceC25623t0 interfaceC25623t4 = interfaceC25623t2;
                            boolean zBooleanValue = ((Boolean) interfaceC25623t4.getValue()).booleanValue();
                            InterfaceC25623t0 interfaceC25623t5 = interfaceC25623t3;
                            boolean zBooleanValue2 = ((Boolean) interfaceC25623t5.getValue()).booleanValue();
                            C18076b c18076b2 = c18076b;
                            String str = c18076b2.f58196a;
                            boolean z10 = true;
                            if (((Boolean) interfaceC25623t4.getValue()).booleanValue() == c18076b2.f58199d) {
                                z10 = false;
                            }
                            interfaceC21233l.invoke(new C18077c(string, string2, zBooleanValue, arrayList2, zBooleanValue2, str, c18076b2.f58197b, z10, !arrayList2.equals(list), ((Boolean) interfaceC25623t5.getValue()).booleanValue() != c18076b2.f58201f));
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(interfaceC21222a);
                    objMo31795A = interfaceC21222a;
                }
                interfaceC25604n2.mo31804J();
                C10222b0.m14726c(this.f37496a, interfaceC4280iMo8226a, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f37505a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37506b;

        public i(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37505a = interfaceC21222a;
            this.f37506b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.social_profile_edit_delete_profile);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36198h;
                interfaceC25604n2.mo31810P(-1067549762);
                InterfaceC21222a<Unit> interfaceC21222a = this.f37505a;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C1343z(interfaceC21222a, 1, this.f37506b);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, j10, null, interfaceC25604n2, 0, 20);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f37507a;

        public j(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f37507a = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.cancel);
                interfaceC25604n2.mo31810P(-1067540369);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10237g0(this.f37507a, 0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, 0L, null, interfaceC25604n2, 48, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10206U f37508a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f37509b;

        public k(C10206U c10206u, List list) {
            this.f37508a = c10206u;
            this.f37509b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f37508a.invoke(Integer.valueOf(iIntValue), this.f37509b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: cb.b0$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37510a;

        public l(List list) {
            this.f37510a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f37510a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.b0$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37511a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5948S0 f37512b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3584q f37513c;

        public m(List list, C5948S0 c5948s0, C3584q c3584q) {
            this.f37511a = list;
            this.f37512b = c5948s0;
            this.f37513c = c3584q;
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
                C18075a c18075a = (C18075a) this.f37511a.get(iIntValue);
                interfaceC25604n2.mo31810P(288062013);
                C3584q c3584q = this.f37513c;
                C5948S0 c5948s0 = this.f37512b;
                C6116p0.m8435a(interfaceC6518d2, c5948s0, iIntValue + 5, null, C1853i.m3073c(-1423711307, true, new e(c18075a, c3584q, iIntValue, c5948s0), interfaceC25604n2), interfaceC25604n2, (i10 & 14) | 24576);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14724a(final int i10, final InterfaceC4280i interfaceC4280i, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-529332592);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(interfaceC4280i, C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_title);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36252f.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131066);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_body), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.connection_loss_btn_text);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i);
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.color_primary);
            c25613qMo31819i.mo31810P(-1382934087);
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6077j3(1, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(strM6520s2, C2980U.m4801c(aVar2, false, null, null, (InterfaceC21222a) objMo31795A, 15), jM29690a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.S
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C10222b0.m14724a(iM16738m, interfaceC4280i, interfaceC21222a2, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m14725b(final C18076b c18076b, final Uri uri, final String str, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21222a<Unit> interfaceC21222a2, final InterfaceC21233l<? super C18077c, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a3, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC25623t0 interfaceC25623t0;
        int i11;
        final InterfaceC25623t0 interfaceC25623t1;
        Object obj;
        final InterfaceC25623t0 interfaceC25623t2;
        final C3584q c3584q;
        final InterfaceC25623t0 interfaceC25623t3;
        InterfaceC4280i.a aVar;
        final InterfaceC25623t0 interfaceC25623t4;
        final InterfaceC21222a<Unit> interfaceC21222a4;
        C25613q c25613q;
        boolean z10;
        int i12 = 3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1296706429);
        int i13 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31797C(c18076b) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(uri) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 1048576 : 524288;
        }
        if ((i13 & 599187) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC21222a4 = interfaceC21222a3;
        } else {
            Object[] objArr = {c18076b};
            c25613qMo31819i.mo31810P(-230050927);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c18076b);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C2962K0(c18076b, i12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            final InterfaceC25623t0 interfaceC25623t5 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0);
            Object[] objArr2 = {c18076b};
            c25613qMo31819i.mo31810P(-230048653);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c18076b);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1330m(c18076b, i12);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0);
            Object[] objArr3 = {c18076b};
            c25613qMo31819i.mo31810P(-230046218);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(c18076b);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1331n(c18076b, 2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) C3411d.m5323d(objArr3, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, 0);
            Object[] objArr4 = {str};
            c25613qMo31819i.mo31810P(-230037395);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C5064j(4);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t8 = (InterfaceC25623t0) C3411d.m5323d(objArr4, (InterfaceC21222a) objMo31795A4, c25613qMo31819i, 48);
            c25613qMo31819i.mo31810P(-230035268);
            boolean zMo31809O = ((i13 & 896) == 256) | c25613qMo31819i.mo31809O(interfaceC25623t8) | c25613qMo31819i.mo31809O(interfaceC25623t6);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A5 == c26305a) {
                objMo31795A5 = new a(str, interfaceC25623t8, interfaceC25623t6, null);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(str, (InterfaceC21237p) objMo31795A5, c25613qMo31819i);
            Object[] objArr5 = {c18076b};
            c25613qMo31819i.mo31810P(-230028454);
            boolean zMo31797C4 = c25613qMo31819i.mo31797C(c18076b);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C4 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C3861P(c18076b, 3);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            int i14 = 0;
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t9 = (InterfaceC25623t0) C3411d.m5323d(objArr5, (InterfaceC21222a) objMo31795A6, c25613qMo31819i, 0);
            Object[] objArr6 = {c18076b};
            c25613qMo31819i.mo31810P(-230024093);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (objMo31795A7 == c26305a) {
                objMo31795A7 = new C10199Q(i14);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A7;
            Object objM3855d = C2448C.m3855d(-230022833, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C4767k(4);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            C3428u c3428uM5312q = C3408a.m5312q((InterfaceC21233l) objM3855d, interfaceC21237p);
            c25613qMo31819i.mo31810P(-230021413);
            boolean zMo31797C5 = c25613qMo31819i.mo31797C(c18076b);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31797C5 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C3864T(c18076b, 2);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            c25613qMo31819i.m31917Y(false);
            C3584q c3584q2 = (C3584q) C3411d.m5321b(objArr6, c3428uM5312q, (InterfaceC21222a) objMo31795A8, c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(-230019242);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (objMo31795A9 == c26305a) {
                objMo31795A9 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            InterfaceC25623t0 interfaceC25623t10 = (InterfaceC25623t0) objMo31795A9;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-230017190);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(c18076b);
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A10 == c26305a) {
                List<C18075a> list = c18076b.f58200e;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    InterfaceC25623t0 interfaceC25623t11 = interfaceC25623t10;
                    int i15 = i13;
                    if (((C18075a) obj2).f58195e) {
                        arrayList.add(obj2);
                    }
                    interfaceC25623t10 = interfaceC25623t11;
                    i13 = i15;
                }
                interfaceC25623t0 = interfaceC25623t10;
                i11 = i13;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C18075a) it.next()).f58191a);
                }
                c25613qMo31819i.mo31830t(arrayList2);
                objMo31795A10 = arrayList2;
            } else {
                interfaceC25623t0 = interfaceC25623t10;
                i11 = i13;
            }
            List list2 = (List) objMo31795A10;
            c25613qMo31819i.m31917Y(false);
            C6509L lazyListState = C6512O.m8762a(0, c25613qMo31819i, 3);
            c25613qMo31819i.mo31810P(-229986757);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c3584q2);
            Object objMo31795A11 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A11 == c26305a) {
                objMo31795A11 = new C4772p(c3584q2, 1);
                c25613qMo31819i.mo31830t(objMo31795A11);
            }
            InterfaceC21237p onMove = (InterfaceC21237p) objMo31795A11;
            Object objM3855d2 = C2448C.m3855d(-229979818, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = new C2993a0(5);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC21233l onMoveStart = (InterfaceC21233l) objM3855d2;
            Object objM3855d3 = C2448C.m3855d(-229979050, c25613qMo31819i, false);
            if (objM3855d3 == c26305a) {
                objM3855d3 = new C2056H0(3);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            InterfaceC21233l onMoveEnd = (InterfaceC21233l) objM3855d3;
            c25613qMo31819i.m31917Y(false);
            C19981l.m26525g(lazyListState, "lazyListState");
            C19981l.m26525g(onMove, "onMove");
            C19981l.m26525g(onMoveStart, "onMoveStart");
            C19981l.m26525g(onMoveEnd, "onMoveEnd");
            c25613qMo31819i.mo31810P(434702195);
            Object objMo31795A12 = c25613qMo31819i.mo31795A();
            if (objMo31795A12 == c26305a) {
                objMo31795A12 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A12;
            c25613qMo31819i.mo31810P(-1001802344);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(lazyListState) | c25613qMo31819i.mo31809O(null) | c25613qMo31819i.mo31809O(null);
            Object objMo31795A13 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A13 == c26305a) {
                objMo31795A13 = new C5948S0(lazyListState, interfaceC4052G, onMove, onMoveStart, onMoveEnd);
                c25613qMo31819i.mo31830t(objMo31795A13);
            }
            final C5948S0 c5948s0 = (C5948S0) objMo31795A13;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1001792635);
            boolean zMo31797C6 = c25613qMo31819i.mo31797C(c5948s0) | c25613qMo31819i.mo31809O(lazyListState);
            Object objMo31795A14 = c25613qMo31819i.mo31795A();
            if (zMo31797C6 || objMo31795A14 == c26305a) {
                objMo31795A14 = new C6109o0(c5948s0, lazyListState, null);
                c25613qMo31819i.mo31830t(objMo31795A14);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(c5948s0, (InterfaceC21237p) objMo31795A14, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-229977883);
            Object objMo31795A15 = c25613qMo31819i.mo31795A();
            if (objMo31795A15 == c26305a) {
                objMo31795A15 = C0558f.m1091f(new C10214Y(lazyListState, 0));
                c25613qMo31819i.mo31830t(objMo31795A15);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(((Boolean) ((InterfaceC25516D1) objMo31795A15).getValue()).booleanValue() ? 1.0f : 0.0f, null, "toolbarGradientAlpha", c25613qMo31819i, 3072, 22);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar2, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            float f10 = C10248k.f37607b;
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, f10, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 5);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5589f1.m8193d(aVar2, 1.0f), c20704wM2927m, 0.0f, 6);
            c25613qMo31819i.mo31810P(-1067724166);
            boolean zMo31809O5 = ((i11 & 57344) == 16384) | c25613qMo31819i.mo31809O(interfaceC25623t5) | c25613qMo31819i.mo31809O(interfaceC25623t6) | c25613qMo31819i.mo31797C(uri) | c25613qMo31819i.mo31797C(c18076b) | c25613qMo31819i.mo31809O(interfaceC25623t7) | c25613qMo31819i.mo31809O(c3584q2) | c25613qMo31819i.mo31797C(c5948s0) | c25613qMo31819i.mo31809O(interfaceC25623t9) | ((i11 & 3670016) == 1048576);
            Object objMo31795A16 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A16 == c26305a) {
                interfaceC25623t1 = interfaceC25623t9;
                interfaceC25623t2 = interfaceC25623t6;
                c3584q = c3584q2;
                interfaceC25623t3 = interfaceC25623t7;
                aVar = aVar2;
                interfaceC25623t4 = interfaceC25623t0;
                interfaceC21222a4 = interfaceC21222a3;
                c25613q = c25613qMo31819i;
                obj = new InterfaceC21233l() { // from class: cb.Z
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj3;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        InterfaceC6502E.m8744f(LazyColumn, "profile", new C1852h(-1942788642, new C10222b0.b(uri, c18076b, interfaceC25623t5, interfaceC25623t2, interfaceC21222a2), true), 2);
                        InterfaceC6502E.m8744f(LazyColumn, "who_header", C10227d.f37524a, 2);
                        InterfaceC25623t0 interfaceC25623t12 = interfaceC25623t3;
                        InterfaceC6502E.m8744f(LazyColumn, "privacy_everyone", new C1852h(2032982294, new C10222b0.c(interfaceC25623t12), true), 2);
                        InterfaceC6502E.m8744f(LazyColumn, "privacy_approve", new C1852h(-1036319209, new C10222b0.d(interfaceC25623t12), true), 2);
                        InterfaceC6502E.m8744f(LazyColumn, "playlists_header", C10227d.f37525b, 2);
                        C10206U c10206u = new C10206U(0);
                        C3584q c3584q3 = c3584q;
                        LazyColumn.mo8745b(c3584q3.size(), new C10222b0.k(c10206u, c3584q3), new C10222b0.l(c3584q3), new C1852h(2039820996, new C10222b0.m(c3584q3, c5948s0, c3584q3), true));
                        InterfaceC6502E.m8744f(LazyColumn, "show_header", C10227d.f37526c, 2);
                        InterfaceC6502E.m8744f(LazyColumn, "show_toggle", new C1852h(-1654289126, new C10222b0.f(interfaceC25623t1), true), 2);
                        InterfaceC6502E.m8744f(LazyColumn, "delete", new C1852h(-428623333, new C10222b0.g(interfaceC21222a4, interfaceC25623t4), true), 2);
                        return Unit.f64582a;
                    }
                };
                c25613q.mo31830t(obj);
            } else {
                interfaceC25623t2 = interfaceC25623t6;
                c3584q = c3584q2;
                interfaceC25623t3 = interfaceC25623t7;
                interfaceC21222a4 = interfaceC21222a3;
                c25613q = c25613qMo31819i;
                aVar = aVar2;
                interfaceC25623t1 = interfaceC25623t9;
                obj = objMo31795A16;
                interfaceC25623t4 = interfaceC25623t0;
            }
            c25613q.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM2925k, lazyListState, c5559t0M8144b, null, null, null, false, null, (InterfaceC21233l) obj, c25613q, 0, 504);
            C5605l.m8222a(C3058w.m4885a(C5033b.m7328d(C5589f1.m8195f(C1715f.m2925k(C5589f1.m8194e(c5620q.mo8226a(aVar, InterfaceC4274c.a.f14521b), 1.0f), c20704wM2927m, 0.0f, 6), C10248k.f37608c), ((Number) interfaceC25516D1M3487b.getValue()).floatValue()), AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613q, R.color.background_color_layer1)), new C7017y(C7017y.f23611h)), 0.0f, 0.0f, 14), null, 6), c25613q, 0);
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(919244233, true, new h(interfaceC21222a, interfaceC21233l, c3584q, interfaceC25623t5, interfaceC25623t2, interfaceC25623t3, interfaceC25623t1, c18076b, list2), c25613q), c25613q, 56);
            c25613q.m31917Y(true);
            if (((Boolean) interfaceC25623t4.getValue()).booleanValue()) {
                c25613q.mo31810P(-229792208);
                Object objMo31795A17 = c25613q.mo31795A();
                if (objMo31795A17 == c26305a) {
                    z10 = true;
                    objMo31795A17 = new C4388u(interfaceC25623t4, 1 == true ? 1 : 0);
                    c25613q.mo31830t(objMo31795A17);
                } else {
                    z10 = true;
                }
                c25613q.m31917Y(false);
                C15457p.m19259a((InterfaceC21222a) objMo31795A17, C1853i.m3073c(-833643018, z10, new i(interfaceC21222a4, interfaceC25623t4), c25613q), null, C1853i.m3073c(-2147472904, z10, new j(interfaceC25623t4), c25613q), C10227d.f37527d, C10227d.f37528e, c25613q, 224310, 4);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a<Unit> interfaceC21222a5 = interfaceC21222a4;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.a0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    C10222b0.m14725b(c18076b, uri, str, interfaceC21222a, interfaceC21222a2, interfaceC21233l, interfaceC21222a5, (InterfaceC25604n) obj3, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m14726c(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        InterfaceC21222a<Unit> interfaceC21222a3;
        int i14;
        InterfaceC4280i.a aVar;
        InterfaceC21222a<Unit> interfaceC21222a4;
        C20956E.a aVar2;
        C0280C c0280c;
        C25519E1 c25519e1;
        InterfaceC21222a<Unit> interfaceC21222a5;
        InterfaceC21222a<Unit> interfaceC21222a6;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2096013803);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC21222a3 = interfaceC21222a2;
                    if (c25613qMo31819i.mo31797C(interfaceC21222a3)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i15 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if (i13 != 0) {
                        interfaceC21222a4 = null;
                    } else {
                        interfaceC21222a4 = interfaceC21222a3;
                    }
                    InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c0280c = C0280C.f970a;
                    c25519e1 = C5068n.f17224c;
                    c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(990647308);
                    if (interfaceC21222a4 != null) {
                        interfaceC21222a5 = interfaceC21222a4;
                        c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
                    } else {
                        interfaceC21222a5 = interfaceC21222a4;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC21222a6 = interfaceC21222a5;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21222a6 = interfaceC21222a3;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C5626s(interfaceC21222a, interfaceC4280i2, interfaceC21222a6, i10, i11);
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC21222a3 = interfaceC21222a2;
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if (i13 != 0) {
                    interfaceC21222a4 = null;
                } else {
                    interfaceC21222a4 = interfaceC21222a3;
                }
                InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
                C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8148f2, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c0280c = C0280C.f970a;
                c25519e1 = C5068n.f17224c;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                c25613qMo31819i.mo31810P(990647308);
                if (interfaceC21222a4 != null) {
                    interfaceC21222a5 = interfaceC21222a4;
                    c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    interfaceC21222a5 = interfaceC21222a4;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                interfaceC21222a6 = interfaceC21222a5;
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if (i13 != 0) {
                    interfaceC21222a4 = null;
                } else {
                    interfaceC21222a4 = interfaceC21222a3;
                }
                InterfaceC4280i interfaceC4280iM8148f3 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
                C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8148f3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c0280c = C0280C.f970a;
                c25519e1 = C5068n.f17224c;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                c25613qMo31819i.mo31810P(990647308);
                if (interfaceC21222a4 != null) {
                    interfaceC21222a5 = interfaceC21222a4;
                    c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    interfaceC21222a5 = interfaceC21222a4;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                interfaceC21222a6 = interfaceC21222a5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C5626s(interfaceC21222a, interfaceC4280i2, interfaceC21222a6, i10, i11);
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC21222a3 = interfaceC21222a2;
                if (c25613qMo31819i.mo31797C(interfaceC21222a3)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if (i13 != 0) {
                    interfaceC21222a4 = null;
                } else {
                    interfaceC21222a4 = interfaceC21222a3;
                }
                InterfaceC4280i interfaceC4280iM8148f4 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
                C5574a1 c5574a1M8172a4 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8148f4, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a4, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c0280c = C0280C.f970a;
                c25519e1 = C5068n.f17224c;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                c25613qMo31819i.mo31810P(990647308);
                if (interfaceC21222a4 != null) {
                    interfaceC21222a5 = interfaceC21222a4;
                    c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    interfaceC21222a5 = interfaceC21222a4;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                interfaceC21222a6 = interfaceC21222a5;
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if (i13 != 0) {
                    interfaceC21222a4 = null;
                } else {
                    interfaceC21222a4 = interfaceC21222a3;
                }
                InterfaceC4280i interfaceC4280iM8148f5 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
                C5574a1 c5574a1M8172a5 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8148f5, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a5, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c0280c = C0280C.f970a;
                c25519e1 = C5068n.f17224c;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                c25613qMo31819i.mo31810P(990647308);
                if (interfaceC21222a4 != null) {
                    interfaceC21222a5 = interfaceC21222a4;
                    c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    interfaceC21222a5 = interfaceC21222a4;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                interfaceC21222a6 = interfaceC21222a5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C5626s(interfaceC21222a, interfaceC4280i2, interfaceC21222a6, i10, i11);
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC21222a3 = interfaceC21222a2;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                interfaceC4280i2 = aVar;
            }
            if (i13 != 0) {
                interfaceC21222a4 = null;
            } else {
                interfaceC21222a4 = interfaceC21222a3;
            }
            InterfaceC4280i interfaceC4280iM8148f6 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
            C5574a1 c5574a1M8172a6 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8148f6, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a6, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c0280c = C0280C.f970a;
            c25519e1 = C5068n.f17224c;
            c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            c25613qMo31819i.mo31810P(990647308);
            if (interfaceC21222a4 != null) {
                interfaceC21222a5 = interfaceC21222a4;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
            } else {
                interfaceC21222a5 = interfaceC21222a4;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            interfaceC21222a6 = interfaceC21222a5;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                interfaceC4280i2 = aVar;
            }
            if (i13 != 0) {
                interfaceC21222a4 = null;
            } else {
                interfaceC21222a4 = interfaceC21222a3;
            }
            InterfaceC4280i interfaceC4280iM8148f7 = C5550O0.m8148f(C5589f1.m8194e(interfaceC4280i2, 1.0f), C10248k.f37606a);
            C5574a1 c5574a1M8172a7 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM8148f7, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a7, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c0280c = C0280C.f970a;
            c25519e1 = C5068n.f17224c;
            c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.cancel), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, ((i12 << 15) & 458752) | 1572864, 18);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            c25613qMo31819i.mo31810P(990647308);
            if (interfaceC21222a4 != null) {
                interfaceC21222a5 = interfaceC21222a4;
                c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.done), C23401f.m29694b(R.drawable.ic_checkmark_circle_fill, c25613qMo31819i, 54), new C7017y(C7017y.f23612i), interfaceC21222a5, c25613qMo31819i, ((i12 << 9) & 458752) | 1597440, 2);
            } else {
                interfaceC21222a5 = interfaceC21222a4;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            interfaceC21222a6 = interfaceC21222a5;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5626s(interfaceC21222a, interfaceC4280i2, interfaceC21222a6, i10, i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14727d(final String str, final String str2, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2084110836);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(158988522);
            boolean z11 = (i11 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2042A0(interfaceC21222a, 4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10248k.f37612g);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17226e;
            C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, i11 & 14, 0, 131066);
            C23995S5.m30325b(str2, C5550O0.m8152j(aVar, 0.0f, C10248k.f37613h, 0.0f, 0.0f, 13), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 48, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8203n(C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), C10248k.f37614i).mo6436d1(z10 ? C3058w.m4886b(aVar, j10, C8365h.f29043a) : C2949E.m4782a(C10248k.f37616k, j10, aVar, C8365h.f29043a));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1493351894);
            if (z10) {
                C23984R1.m30322c(C23005a.m29345a(), null, C5589f1.m8203n(aVar, C10248k.f37615j), C7017y.f23608e, c25613qMo31819i, 3504, 0);
            }
            C1365k.m2303g(c25613qMo31819i, false, true, true);
            m14728e(c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, z10, interfaceC21222a, i10) { // from class: cb.W

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37400a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f37401b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f37402c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f37403d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f37402c;
                    InterfaceC21222a interfaceC21222a2 = this.f37403d;
                    C10222b0.m14727d(this.f37400a, this.f37401b, z12, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14728e(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1680197185);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23880C1.m30274a(C5550O0.m8150h(InterfaceC4280i.a.f14547a, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 2), 0.0f, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36167G, c25613qMo31819i, 0, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6866A(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m14729f(String str, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-386625042);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(upperCase, C5550O0.m8151i(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10248k.f37610e, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10248k.f37611f), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613q, 0, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6108o(i10, 1, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: g */
    public static final void m14730g(final C18075a c18075a, final boolean z10, final InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, final InterfaceC4280i interfaceC4280i2, InterfaceC25604n interfaceC25604n, final int i10) {
        C20956E.a aVar;
        InterfaceC21000g.a.e eVar;
        C25519E1 c25519e1;
        ?? r10;
        InterfaceC4280i.a aVar2;
        C20956E.a aVar3;
        InterfaceC21000g.a.e eVar2;
        C20956E.a aVar4;
        InterfaceC4280i interfaceC4280i3;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-460771261);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c18075a) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i3 = interfaceC4280i;
            c25613q = c25613qMo31819i;
        } else {
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar5 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar5, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar6 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar6);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar3, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar7 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8194e(aVar7, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10248k.f37612g);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar6);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar7, C10248k.f37614i);
            c25613qMo31819i.mo31810P(-250939664);
            boolean z11 = (i11 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1323f(interfaceC21222a, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = C2980U.m4801c(interfaceC4280iM8203n, false, null, null, (InterfaceC21222a) objMo31795A, 15).mo6436d1(c18075a.f58195e ? C3058w.m4886b(aVar7, j10, C8365h.f29043a) : C2949E.m4782a(C10248k.f37616k, j10, aVar7, C8365h.f29043a));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar6);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(444704006);
            if (c18075a.f58195e) {
                c25519e1 = c25519e2;
                eVar = eVar3;
                aVar = aVar6;
                aVar2 = aVar7;
                r10 = 0;
                C23984R1.m30322c(C23005a.m29345a(), null, C5589f1.m8203n(aVar7, C10248k.f37615j), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p, c25613qMo31819i, C13449BR.textColorOverride, 0);
            } else {
                aVar = aVar6;
                eVar = eVar3;
                c25519e1 = c25519e2;
                r10 = 0;
                aVar2 = aVar7;
            }
            c25613qMo31819i.m31917Y(r10);
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i.a aVar8 = aVar2;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(C5550O0.m8152j(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), C10248k.f37617l), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36230f), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36214x, C6981a0.f23513a);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, r10);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                aVar3 = aVar;
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                aVar3 = aVar;
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar4 = eVar;
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar4, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(444727747);
            String str = c18075a.f58194d;
            if (str != null) {
                eVar2 = eVar4;
                aVar4 = aVar3;
                C7935r.m10399b(str, null, C5589f1.m8193d(aVar8, 1.0f), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, 1573296, 4024);
            } else {
                eVar2 = eVar4;
                aVar4 = aVar3;
            }
            c25613qMo31819i.m31917Y(r10);
            c25613qMo31819i.m31917Y(true);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(new C5642x0(1.0f, true), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar5, c25613qMo31819i, r10);
            int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode5, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613qMo31819i);
            C25519E1 c25519e3 = C5068n.f17226e;
            C23995S5.m30325b(c18075a.f58192b, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e3)).f36263q.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24960, 110586);
            C25613q c25613q2 = c25613qMo31819i;
            c25613q2.mo31810P(444755361);
            String str2 = c18075a.f58193c;
            C25613q c25613q3 = c25613q2;
            if (str2 != null) {
                c25613q3 = c25613q2;
                if (str2.length() != 0) {
                    C23995S5.m30325b(c18075a.f58193c, null, ((C9916a) c25613q2.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613q2.mo31835y(c25519e3)).f36269w.m24823d(c25613q2), c25613q2, 0, 24960, 110586);
                    c25613q3 = c25613q2;
                }
            }
            c25613q3.m31917Y(r10);
            c25613q3.m31917Y(true);
            interfaceC4280i3 = interfaceC4280i;
            C23984R1.m30321b(C23398c.m29691a(R.drawable.ic_nowplaying_drag_handle, c25613q3, 6), null, C5589f1.m8203n(interfaceC4280i3, C10248k.f37618m), ((C9916a) c25613q3.mo31835y(c25519e1)).f36161A, c25613q3, 56, 0);
            c25613q3.m31917Y(true);
            c25613q3.mo31810P(-1491696036);
            if (z10) {
                m14728e(c25613q3, r10);
            }
            c25613q3.m31917Y(r10);
            c25613q3.m31917Y(true);
            c25613q = c25613q3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i4 = interfaceC4280i3;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21222a, interfaceC4280i4, interfaceC4280i2, i10) { // from class: cb.X

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37405b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37406c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i f37407d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC4280i f37408e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC4280i interfaceC4280i5 = this.f37407d;
                    InterfaceC4280i interfaceC4280i6 = this.f37408e;
                    C10222b0.m14730g(this.f37404a, this.f37405b, this.f37406c, interfaceC4280i5, interfaceC4280i6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m14731h(boolean z10, final InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        final boolean z11 = z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(877203361);
        int i11 = (c25613qMo31819i.mo31813c(z11) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24);
            float f10 = C10248k.f37612g;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM8194e, fM1665f, f10);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.social_profile_listening_to);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36258l.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C23995S5.m30325b(strM6520s, new C5642x0(1.0f, true), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            z11 = z10;
            C24199t5.m30433a(z11, interfaceC21233l, null, false, C24178q5.m30428a(C7017y.f23608e, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, 0L, 0L, 0L, c25613qMo31819i, 65532), c25613qMo31819i, i11 & 126, 92);
            c25613qMo31819i.m31917Y(true);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_edit_privacy_setting_msg_1), C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), f10, 2), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC21233l, z11) { // from class: cb.V

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f37394a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f37395b;

                {
                    this.f37394a = z11;
                    this.f37395b = interfaceC21233l;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C10222b0.m14731h(this.f37394a, this.f37395b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m14732i(final AbstractC15302a uiState, final boolean z10, final Uri uri, final String str, final InterfaceC21222a<Unit> onClose, final InterfaceC21222a<Unit> onRetry, final InterfaceC21222a<Unit> onPhotoClick, final InterfaceC21233l<? super C18077c, Unit> onSave, final InterfaceC21222a<Unit> onDelete, InterfaceC25604n interfaceC25604n, final int i10) {
        float f10;
        InterfaceC4280i.a aVar;
        C20956E.a aVar2;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.d dVar;
        C4276e c4276e;
        InterfaceC21000g.a.C26255a c26255a;
        boolean z11;
        boolean z12;
        boolean z13;
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(onClose, "onClose");
        C19981l.m26525g(onRetry, "onRetry");
        C19981l.m26525g(onPhotoClick, "onPhotoClick");
        C19981l.m26525g(onSave, "onSave");
        C19981l.m26525g(onDelete, "onDelete");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-943965515);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(uri) ? 256 : 128) | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onClose) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onRetry) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onPhotoClick) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onSave) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onDelete) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar3, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            boolean z14 = uiState instanceof AbstractC15302a.b;
            C4276e c4276e2 = InterfaceC4274c.a.f14524e;
            if (z14) {
                c25613qMo31819i.mo31810P(1016832457);
                m14726c(onClose, null, null, c25613qMo31819i, (i11 >> 12) & 14, 6);
                InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar3, 1.0f);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e2, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8193d2, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar4);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar2, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
                C24218w3.m30442a(null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0.0f, 0L, 0, 0.0f, c25613qMo31819i, 0, 61);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                aVar = aVar3;
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar2;
                dVar = dVar2;
                z12 = true;
                c25613qMo31819i = c25613qMo31819i;
                c4276e = c4276e2;
                c26255a = c26255a2;
                z11 = false;
                f10 = 1.0f;
            } else if (uiState instanceof AbstractC15302a.a) {
                c25613qMo31819i.mo31810P(1017141589);
                InterfaceC4280i interfaceC4280iM8193d3 = C5589f1.m8193d(aVar3, 1.0f);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8193d3, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar4);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
                c26255a = c26255a2;
                C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar2;
                c25613qMo31819i = c25613qMo31819i;
                dVar = dVar2;
                c4276e = c4276e2;
                f10 = 1.0f;
                z11 = false;
                aVar = aVar3;
                m14726c(onClose, null, null, c25613qMo31819i, (i11 >> 12) & 14, 6);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                m14724a((i11 >> 15) & 14, C5589f1.m8194e(new C5642x0(1.0f, true), 1.0f), onRetry, c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                z12 = true;
            } else {
                f10 = 1.0f;
                aVar = aVar3;
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar2;
                dVar = dVar2;
                c4276e = c4276e2;
                c26255a = c26255a2;
                z11 = false;
                if (!(uiState instanceof AbstractC15302a.c)) {
                    throw C2444A.m3845a(-2045409999, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(1017564119);
                int i12 = i11 >> 6;
                z12 = true;
                m14725b(((AbstractC15302a.c) uiState).f51880a, uri, str, onClose, onPhotoClick, onSave, onDelete, c25613qMo31819i, ((i11 >> 3) & 8176) | (57344 & i12) | (458752 & i12) | (i12 & 3670016));
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.mo31810P(-2045372614);
            if (z10) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, f10), C23396a.m29690a(c25613qMo31819i, R.color.translucent_dark_30), C6981a0.f23513a);
                c25613qMo31819i.mo31810P(-2045365516);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5063i(4);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(z11);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, z11);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
                C25613q c25613q = c25613qMo31819i;
                z13 = z12;
                C24218w3.m30442a(null, C7017y.f23608e, 0.0f, 0L, 0, 0.0f, c25613q, 48, 61);
                c25613qMo31819i = c25613q;
                c25613qMo31819i.m31917Y(z13);
            } else {
                z13 = z12;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(z13);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, uri, str, onClose, onRetry, onPhotoClick, onSave, onDelete, i10) { // from class: cb.T

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37372b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Uri f37373c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f37374d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37375e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f37376f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f37377g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f37378h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f37379j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l = this.f37378h;
                    InterfaceC21222a interfaceC21222a = this.f37379j;
                    C10222b0.m14732i(this.f37371a, this.f37372b, this.f37373c, this.f37374d, this.f37375e, this.f37376f, this.f37377g, interfaceC21233l, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
