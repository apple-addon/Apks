package p567b9;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0278A;
import p048C4.C0558f;
import p089E1.C0953M;
import p135G5.C1548d;
import p151H0.C1853i;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p506Y8.C7949b;
import p548a9.C8451h;
import p548a9.C8452i;
import p548a9.C8462s;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p920w0.C24001T4;
import p920w0.C24022W4;
import p984z0.C25512C0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: renamed from: b9.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lb9/x;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC9903x extends AbstractC9876b {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f36123j = 0;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f36124e = C0558f.m1093h(null);

    /* JADX INFO: renamed from: f */
    public final C25512C0 f36125f = C0558f.m1093h(null);

    /* JADX INFO: renamed from: g */
    public final C25512C0 f36126g = C0558f.m1093h(null);

    /* JADX INFO: renamed from: h */
    public final C25512C0 f36127h = C0558f.m1093h(Boolean.TRUE);

    /* JADX INFO: renamed from: b9.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$ScreenContent$1$1", m24904f = "ChildAccountCreationTermsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC9903x.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AbstractC9903x.this.mo14186C1();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C24022W4 f36129a;

        public b(C24022W4 c24022w4) {
            this.f36129a = c24022w4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C24001T4.m30337b(this.f36129a, C5550O0.m8149g(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding)), null, interfaceC25604n2, 6, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24022W4 f36131b;

        public c(C24022W4 c24022w4) {
            this.f36131b = c24022w4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A DocumentFlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(DocumentFlowScaffold, "$this$DocumentFlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C24022W4 c24022w4 = this.f36131b;
                AbstractC9903x abstractC9903x = AbstractC9903x.this;
                C8462s.m10969a(null, C1853i.m3073c(-2067494863, true, new C9905z(abstractC9903x, c24022w4), interfaceC25604n2), interfaceC25604n2, 48, 1);
                String str = (String) abstractC9903x.f36124e.getValue();
                if (str != null) {
                    interfaceC25604n2.mo31810P(616366824);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(str);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        int i10 = C25672c.f88263e;
                        objMo31795A = C25683n.m32031a(str, null, 6);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C23995S5.m30326c((C25672c) objMo31795A, C5550O0.m8149g(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding)), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36269w.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 262136);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public int mo14184A1() {
        return R.string.add_child_t_and_c;
    }

    /* JADX INFO: renamed from: B1 */
    public final TosDataRequest m14185B1() {
        TosDataRequest tosDataRequest = new TosDataRequest();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Locale locale = AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().getLocales().get(0);
        int i10 = C7949b.f27173a;
        String country = locale.getCountry();
        if (country.isEmpty()) {
            country = "US";
        }
        tosDataRequest.setCountry(country);
        ChildAccount childAccountM14181y1 = m14181y1();
        tosDataRequest.setUnder13(childAccountM14181y1 != null ? childAccountM14181y1.isUnder13() : false);
        return tosDataRequest;
    }

    /* JADX INFO: renamed from: C1 */
    public abstract void mo14186C1();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(830135836);
        interfaceC25604n.mo31810P(-928993319);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C24022W4();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C24022W4 c24022w4 = (C24022W4) objMo31795A;
        interfaceC25604n.mo31804J();
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-928988204);
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = (i11 > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A2 == c26305a) {
            objMo31795A2 = new a(null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        String strM6520s = C4303q.m6520s(interfaceC25604n, mo14184A1());
        boolean zBooleanValue = ((Boolean) this.f36127h.getValue()).booleanValue();
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.t_and_c_disagree);
        interfaceC25604n.mo31810P(-928971349);
        boolean z11 = (i11 > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4;
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (z11 || objMo31795A3 == c26305a) {
            objMo31795A3 = new C0278A(this, 3);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C8452i c8452i = new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A3);
        String strM6520s3 = C4303q.m6520s(interfaceC25604n, R.string.t_and_c_agree);
        boolean z12 = ((String) this.f36124e.getValue()) != null;
        interfaceC25604n.mo31810P(-928954967);
        boolean z13 = (i11 > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4;
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (z13 || objMo31795A4 == c26305a) {
            objMo31795A4 = new C1548d(this, 1);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        C8451h.m10964a(strM6520s, null, zBooleanValue, new C8452i(strM6520s3, z12, (InterfaceC21222a) objMo31795A4), c8452i, C1853i.m3073c(328401323, true, new b(c24022w4), interfaceC25604n), C1853i.m3073c(-116151750, true, new c(c24022w4), interfaceC25604n), interfaceC25604n, 1769472);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f36127h.setValue(Boolean.FALSE);
        super.mo14176u1(error);
    }

    /* JADX INFO: renamed from: z1 */
    public abstract void mo14187z1();
}
