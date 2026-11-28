package com.apple.android.music.icloud2.fragment;

import E1.M;
import Nj.C1699g;
import Nj.G;
import Qj.C1822a0;
import Qj.C1846v;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rb.n;
import S.A;
import S.C2062f1;
import S.O0;
import Sa.U;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.P;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p011a9.m;
import p011a9.s;
import p020ai.r;
import p033b9.Z;
import p308oi.p;
import p308oi.q;
import p446w0.S5;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;
import p507z1.C7026n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;", "Lb9/Z;", "<init>", "()V", "", "code", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudCVVVerificationFragment extends Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43411f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f43412d = C4.f.h(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43413e = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f43414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ICloudCVVVerificationFragment f43415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43416c;

        public a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, InterfaceC7000t0 interfaceC7000t0) {
            this.f43414a = iTunesAccountPaymentInfoResponse;
            this.f43415b = iCloudCVVVerificationFragment;
            this.f43416c = interfaceC7000t0;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x008a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x008c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:25:0x008e  */
        /* JADX WARN: Code duplicated, block: B:27:0x009e  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            Bundle arguments;
            String string;
            A FlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = this.f43414a;
                if (iTunesAccountPaymentInfoResponse != null) {
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f43415b;
                    boolean zIsCVVValidation = iCloudCVVVerificationFragment.t1().isCVVValidation(iTunesAccountPaymentInfoResponse.getVerificationType());
                    O0.i iVarG = O0.g(C2062f1.e(O0.i.a.f14365a, 1.0f), M.f(interfaceC6988n2, R.dimen.default_padding), M.f(interfaceC6988n2, R.dimen.padding_8));
                    int i10 = C7015c.f86345e;
                    String cardDetails = iTunesAccountPaymentInfoResponse.getCardDetails();
                    boolean z10 = false;
                    if (zIsCVVValidation) {
                        Bundle arguments2 = iCloudCVVVerificationFragment.getArguments();
                        if (arguments2 != null && arguments2.getBoolean("intent_key_is_create_child_id", false)) {
                            if (cardDetails == null) {
                                cardDetails = "";
                            }
                            string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_cvv_description, cardDetails);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                        } else if (zIsCVVValidation) {
                            if (cardDetails == null) {
                                cardDetails = "";
                            }
                            string = iCloudCVVVerificationFragment.getString(R.string.family_invite_enter_cvv_description, cardDetails);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                        } else {
                            arguments = iCloudCVVVerificationFragment.getArguments();
                            if (arguments != null) {
                                z10 = true;
                            }
                            if (z10) {
                                string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_verificationcode_description);
                                kotlin.jvm.internal.l.f(string, "getString(...)");
                            } else {
                                string = iCloudCVVVerificationFragment.getString(R.string.family_invite_by_verification_code_description);
                                kotlin.jvm.internal.l.f(string, "getString(...)");
                            }
                        }
                    } else if (zIsCVVValidation) {
                        if (cardDetails == null) {
                            cardDetails = "";
                        }
                        string = iCloudCVVVerificationFragment.getString(R.string.family_invite_enter_cvv_description, cardDetails);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                    } else {
                        arguments = iCloudCVVVerificationFragment.getArguments();
                        if (arguments != null && arguments.getBoolean("intent_key_is_create_child_id", false)) {
                            z10 = true;
                        }
                        if (z10) {
                            string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_verificationcode_description);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                        } else {
                            string = iCloudCVVVerificationFragment.getString(R.string.family_invite_by_verification_code_description);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                        }
                    }
                    S5.c(C7026n.a(string, null, 6), iVarG, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35614A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 262136);
                    s.a(null, H0.i.c(-1863133193, true, new k(this.f43416c, zIsCVVValidation, iCloudCVVVerificationFragment, iTunesAccountPaymentInfoResponse), interfaceC6988n2), interfaceC6988n2, 48, 1);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1", f = "ICloudCVVVerificationFragment.kt", l = {54}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43417a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1$1", f = "ICloudCVVVerificationFragment.kt", l = {55}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f43419a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ICloudCVVVerificationFragment f43420b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0521a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ICloudCVVVerificationFragment f43421a;

                public C0521a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment) {
                    this.f43421a = iCloudCVVVerificationFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    int i10 = ICloudCVVVerificationFragment.f43411f;
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f43421a;
                    iCloudCVVVerificationFragment.x1(false);
                    iCloudCVVVerificationFragment.f43412d.setValue((ITunesAccountPaymentInfoResponse) obj);
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43420b = iCloudCVVVerificationFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43420b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f43419a;
                if (i10 == 0) {
                    r.b(obj);
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f43420b;
                    InterfaceC1832g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow = iCloudCVVVerificationFragment.t1().getSharedPaymentDetailsFlow();
                    C0521a c0521a = new C0521a(iCloudCVVVerificationFragment);
                    this.f43419a = 1;
                    Object objCollect = sharedPaymentDetailsFlow.collect(new C1822a0.a(c0521a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f62964a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudCVVVerificationFragment.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43417a;
            if (i10 == 0) {
                r.b(obj);
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = ICloudCVVVerificationFragment.this;
                C viewLifecycleOwner = iCloudCVVVerificationFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                a aVar2 = new a(iCloudCVVVerificationFragment, null);
                this.f43417a = 1;
                if (P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1", f = "ICloudCVVVerificationFragment.kt", l = {142}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43422a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f43424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43425d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1$1", f = "ICloudCVVVerificationFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements q<InterfaceC1833h<? super VerifyCVVResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ICloudCVVVerificationFragment f43426a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f43426a = iCloudCVVVerificationFragment;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super VerifyCVVResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f43426a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                int i10 = ICloudCVVVerificationFragment.f43411f;
                this.f43426a.x1(false);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ICloudCVVVerificationFragment f43427a;

            public b(ICloudCVVVerificationFragment iCloudCVVVerificationFragment) {
                this.f43427a = iCloudCVVVerificationFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                VerifyCVVResponse verifyCVVResponse = (VerifyCVVResponse) obj;
                String verificationToken = verifyCVVResponse != null ? verifyCVVResponse.getVerificationToken() : null;
                int i10 = ICloudCVVVerificationFragment.f43411f;
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f43427a;
                iCloudCVVVerificationFragment.getParentFragmentManager().g0("requestkey_verifyCVV", p352r2.c.a(new Pair(com.apple.android.music.utils.G.f51106c, verificationToken)));
                iCloudCVVVerificationFragment.finish();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f43424c = iTunesAccountPaymentInfoResponse;
            this.f43425d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudCVVVerificationFragment.this.new c(this.f43424c, this.f43425d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43422a;
            if (i10 == 0) {
                r.b(obj);
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = ICloudCVVVerificationFragment.this;
                C1846v c1846v = new C1846v(iCloudCVVVerificationFragment.t1().verifyCVV(this.f43424c, this.f43425d), new a(iCloudCVVVerificationFragment, null));
                b bVar = new b(iCloudCVVVerificationFragment);
                this.f43422a = 1;
                if (c1846v.collect(bVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        x1(true);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new b(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1787873818);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1581662922);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new U(2);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        final ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = (ITunesAccountPaymentInfoResponse) this.f43412d.getValue();
        String strS = O1.q.s(interfaceC6988n, R.string.add_family_member_actionbar);
        boolean zBooleanValue = ((Boolean) this.f43413e.getValue()).booleanValue();
        String strS2 = O1.q.s(interfaceC6988n, R.string.next);
        boolean z10 = iTunesAccountPaymentInfoResponse != null && ((String) interfaceC7000t0.getValue()).length() > 0;
        interfaceC6988n.P(1581677685);
        boolean zC = interfaceC6988n.C(iTunesAccountPaymentInfoResponse) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4) | interfaceC6988n.O(interfaceC7000t0);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new p308oi.a(this) { // from class: b9.V

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ ICloudCVVVerificationFragment f35451b;

                {
                    this.f35451b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    int i11 = ICloudCVVVerificationFragment.f43411f;
                    ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse2 = iTunesAccountPaymentInfoResponse;
                    if (iTunesAccountPaymentInfoResponse2 != null) {
                        this.f35451b.y1(iTunesAccountPaymentInfoResponse2, (String) interfaceC7000t0.getValue());
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        m.a(strS, null, zBooleanValue, new p011a9.i(strS2, z10, (p308oi.a) objA2), H0.i.c(779168768, true, new a(this, iTunesAccountPaymentInfoResponse, interfaceC7000t0), interfaceC6988n), interfaceC6988n, 196608, 18);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1(false);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1(false);
        error.toString();
    }

    public final void x1(boolean z10) {
        this.f43413e.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str) {
        if (str.length() == 0 || ((Boolean) this.f43413e.getValue()).booleanValue()) {
            return;
        }
        x1(true);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new c(iTunesAccountPaymentInfoResponse, str, null), 3);
    }
}
