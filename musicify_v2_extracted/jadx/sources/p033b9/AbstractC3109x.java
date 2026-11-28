package p033b9;

import C4.f;
import E1.M;
import G5.d;
import Nj.G;
import Rb.n;
import S.A;
import S.C2062f1;
import S.O0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p011a9.h;
import p011a9.s;
import p020ai.r;
import p036bc.g;
import p036bc.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p446w0.S5;
import p446w0.T4;
import p446w0.W4;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.V;
import p507z1.C7015c;
import p507z1.C7026n;

/* JADX INFO: renamed from: b9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/x;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3109x extends AbstractC3088b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f35576j = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f35577e = f.h(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f35578f = f.h(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f35579g = f.h(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f35580h = f.h(Boolean.TRUE);

    /* JADX INFO: renamed from: b9.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$ScreenContent$1$1", f = "ChildAccountCreationTermsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3109x.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            AbstractC3109x.this.C1();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: b9.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W4 f35582a;

        public b(W4 w10) {
            this.f35582a = w10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                T4.b(this.f35582a, O0.g(O0.i.a.f14365a, ((l) interfaceC6988n2.y(n.f17008c)).f35817b, M.f(interfaceC6988n2, R.dimen.default_padding)), null, interfaceC6988n2, 6, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: b9.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W4 f35584b;

        public c(W4 w10) {
            this.f35584b = w10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A DocumentFlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(DocumentFlowScaffold, "$this$DocumentFlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                W4 w10 = this.f35584b;
                AbstractC3109x abstractC3109x = AbstractC3109x.this;
                s.a(null, H0.i.c(-2067494863, true, new C3111z(abstractC3109x, w10), interfaceC6988n2), interfaceC6988n2, 48, 1);
                String str = (String) abstractC3109x.f35577e.getValue();
                if (str != null) {
                    interfaceC6988n2.P(616366824);
                    boolean zO = interfaceC6988n2.O(str);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        int i10 = C7015c.f86345e;
                        objA = C7026n.a(str, null, 6);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    S5.c((C7015c) objA, O0.g(C2062f1.e(O0.i.a.f14365a, 1.0f), M.f(interfaceC6988n2, R.dimen.default_padding), M.f(interfaceC6988n2, R.dimen.default_padding)), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((g) interfaceC6988n2.y(n.f17010e)).w.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 262136);
                }
            }
            return Unit.f62964a;
        }
    }

    public int A1() {
        return R.string.add_child_t_and_c;
    }

    public final TosDataRequest B1() {
        TosDataRequest tosDataRequest = new TosDataRequest();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Locale locale = AppleMusicApplication.a.a().getResources().getConfiguration().getLocales().get(0);
        int i10 = Y8.b.f26808a;
        String country = locale.getCountry();
        if (country.isEmpty()) {
            country = "US";
        }
        tosDataRequest.setCountry(country);
        ChildAccount childAccountY1 = y1();
        tosDataRequest.setUnder13(childAccountY1 != null ? childAccountY1.isUnder13() : false);
        return tosDataRequest;
    }

    public abstract void C1();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(830135836);
        interfaceC6988n.P(-928993319);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new W4();
            interfaceC6988n.t(objA);
        }
        W4 w10 = (W4) objA;
        interfaceC6988n.J();
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-928988204);
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = (i11 > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4;
        Object objA2 = interfaceC6988n.A();
        if (z10 || objA2 == c0912a) {
            objA2 = new a(null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(unit, (p) objA2, interfaceC6988n);
        String strS = O1.q.s(interfaceC6988n, A1());
        boolean zBooleanValue = ((Boolean) this.f35580h.getValue()).booleanValue();
        String strS2 = O1.q.s(interfaceC6988n, R.string.t_and_c_disagree);
        interfaceC6988n.P(-928971349);
        boolean z11 = (i11 > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4;
        Object objA3 = interfaceC6988n.A();
        if (z11 || objA3 == c0912a) {
            objA3 = new Ba.A(this, 3);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        p011a9.i iVar = new p011a9.i(strS2, true, (p308oi.a) objA3);
        String strS3 = O1.q.s(interfaceC6988n, R.string.t_and_c_agree);
        boolean z12 = ((String) this.f35577e.getValue()) != null;
        interfaceC6988n.P(-928954967);
        boolean z13 = (i11 > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4;
        Object objA4 = interfaceC6988n.A();
        if (z13 || objA4 == c0912a) {
            objA4 = new d(this, 1);
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        h.a(strS, null, zBooleanValue, new p011a9.i(strS3, z12, (p308oi.a) objA4), iVar, H0.i.c(328401323, true, new b(w10), interfaceC6988n), H0.i.c(-116151750, true, new c(w10), interfaceC6988n), interfaceC6988n, 1769472);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f35580h.setValue(Boolean.FALSE);
        super.u1(error);
    }

    public abstract void z1();
}
