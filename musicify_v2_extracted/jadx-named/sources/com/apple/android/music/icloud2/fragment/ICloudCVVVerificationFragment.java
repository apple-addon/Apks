package com.apple.android.music.icloud2.fragment;

import ai.C8541r;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import com.apple.android.music.utils.C15495G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p087E.C0911a;
import p089E1.C0953M;
import p151H0.C1853i;
import p234L0.C3411d;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p355Qj.C4853a0;
import p355Qj.C4894v;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p388Sa.C5783U;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8462s;
import p567b9.AbstractC9873Z;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p843r2.C22902c;
import p920w0.C23995S5;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;", "Lb9/Z;", "<init>", "()V", "", "code", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ICloudCVVVerificationFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44629f = 0;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f44630d = C0558f.m1093h(null);

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44631e = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12508a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f44632a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ICloudCVVVerificationFragment f44633b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<String> f44634c;

        public C12508a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, InterfaceC25623t0 interfaceC25623t0) {
            this.f44632a = iTunesAccountPaymentInfoResponse;
            this.f44633b = iCloudCVVVerificationFragment;
            this.f44634c = interfaceC25623t0;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x008a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x008c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:25:0x008e  */
        /* JADX WARN: Code duplicated, block: B:27:0x009e  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            Bundle arguments;
            String string;
            InterfaceC5512A FlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = this.f44632a;
                if (iTunesAccountPaymentInfoResponse != null) {
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f44633b;
                    boolean zIsCVVValidation = iCloudCVVVerificationFragment.m14175t1().isCVVValidation(iTunesAccountPaymentInfoResponse.getVerificationType());
                    InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8));
                    int i10 = C25672c.f88263e;
                    String cardDetails = iTunesAccountPaymentInfoResponse.getCardDetails();
                    boolean z10 = false;
                    if (zIsCVVValidation) {
                        Bundle arguments2 = iCloudCVVVerificationFragment.getArguments();
                        if (arguments2 != null && arguments2.getBoolean("intent_key_is_create_child_id", false)) {
                            if (cardDetails == null) {
                                cardDetails = "";
                            }
                            string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_cvv_description, cardDetails);
                            C19981l.m26524f(string, "getString(...)");
                        } else if (zIsCVVValidation) {
                            if (cardDetails == null) {
                                cardDetails = "";
                            }
                            string = iCloudCVVVerificationFragment.getString(R.string.family_invite_enter_cvv_description, cardDetails);
                            C19981l.m26524f(string, "getString(...)");
                        } else {
                            arguments = iCloudCVVVerificationFragment.getArguments();
                            if (arguments != null) {
                                z10 = true;
                            }
                            if (z10) {
                                string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_verificationcode_description);
                                C19981l.m26524f(string, "getString(...)");
                            } else {
                                string = iCloudCVVVerificationFragment.getString(R.string.family_invite_by_verification_code_description);
                                C19981l.m26524f(string, "getString(...)");
                            }
                        }
                    } else if (zIsCVVValidation) {
                        if (cardDetails == null) {
                            cardDetails = "";
                        }
                        string = iCloudCVVVerificationFragment.getString(R.string.family_invite_enter_cvv_description, cardDetails);
                        C19981l.m26524f(string, "getString(...)");
                    } else {
                        arguments = iCloudCVVVerificationFragment.getArguments();
                        if (arguments != null && arguments.getBoolean("intent_key_is_create_child_id", false)) {
                            z10 = true;
                        }
                        if (z10) {
                            string = iCloudCVVVerificationFragment.getString(R.string.add_child_ask_verificationcode_description);
                            C19981l.m26524f(string, "getString(...)");
                        } else {
                            string = iCloudCVVVerificationFragment.getString(R.string.family_invite_by_verification_code_description);
                            C19981l.m26524f(string, "getString(...)");
                        }
                    }
                    C23995S5.m30326c(C25683n.m32031a(string, null, 6), interfaceC4280iM8149g, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 262136);
                    C8462s.m10969a(null, C1853i.m3073c(-1863133193, true, new C12527k(this.f44634c, zIsCVVValidation, iCloudCVVVerificationFragment, iTunesAccountPaymentInfoResponse), interfaceC25604n2), interfaceC25604n2, 48, 1);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1", m24904f = "ICloudCVVVerificationFragment.kt", m24905l = {54}, m24906m = "invokeSuspend")
    public static final class C12509b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44635a;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$onViewCreated$1$1", m24904f = "ICloudCVVVerificationFragment.kt", m24905l = {55}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f44637a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ICloudCVVVerificationFragment f44638b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26167a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ICloudCVVVerificationFragment f44639a;

                public C26167a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment) {
                    this.f44639a = iCloudCVVVerificationFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    int i10 = ICloudCVVVerificationFragment.f44629f;
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f44639a;
                    iCloudCVVVerificationFragment.m16384x1(false);
                    iCloudCVVVerificationFragment.f44630d.setValue((ITunesAccountPaymentInfoResponse) obj);
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44638b = iCloudCVVVerificationFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44638b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f44637a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f44638b;
                    InterfaceC4864g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow = iCloudCVVVerificationFragment.m14175t1().getSharedPaymentDetailsFlow();
                    C26167a c26167a = new C26167a(iCloudCVVVerificationFragment);
                    this.f44637a = 1;
                    Object objCollect = sharedPaymentDetailsFlow.collect(new C4853a0.a(c26167a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public C12509b(Continuation<? super C12509b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudCVVVerificationFragment.this.new C12509b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12509b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44635a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = ICloudCVVVerificationFragment.this;
                InterfaceC9131C viewLifecycleOwner = iCloudCVVVerificationFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(iCloudCVVVerificationFragment, null);
                this.f44635a = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1", m24904f = "ICloudCVVVerificationFragment.kt", m24905l = {142}, m24906m = "invokeSuspend")
    public static final class C12510c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44640a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f44642c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44643d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$verify$1$1", m24904f = "ICloudCVVVerificationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super VerifyCVVResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ICloudCVVVerificationFragment f44644a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ICloudCVVVerificationFragment iCloudCVVVerificationFragment, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44644a = iCloudCVVVerificationFragment;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super VerifyCVVResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f44644a, continuation).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                int i10 = ICloudCVVVerificationFragment.f44629f;
                this.f44644a.m16384x1(false);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ICloudCVVVerificationFragment f44645a;

            public b(ICloudCVVVerificationFragment iCloudCVVVerificationFragment) {
                this.f44645a = iCloudCVVVerificationFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                VerifyCVVResponse verifyCVVResponse = (VerifyCVVResponse) obj;
                String verificationToken = verifyCVVResponse != null ? verifyCVVResponse.getVerificationToken() : null;
                int i10 = ICloudCVVVerificationFragment.f44629f;
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f44645a;
                iCloudCVVVerificationFragment.getParentFragmentManager().m12189g0("requestkey_verifyCVV", C22902c.m29230a(new Pair(C15495G.f52484c, verificationToken)));
                iCloudCVVVerificationFragment.finish();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12510c(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str, Continuation<? super C12510c> continuation) {
            super(2, continuation);
            this.f44642c = iTunesAccountPaymentInfoResponse;
            this.f44643d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ICloudCVVVerificationFragment.this.new C12510c(this.f44642c, this.f44643d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12510c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44640a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ICloudCVVVerificationFragment iCloudCVVVerificationFragment = ICloudCVVVerificationFragment.this;
                C4894v c4894v = new C4894v(iCloudCVVVerificationFragment.m14175t1().verifyCVV(this.f44642c, this.f44643d), new a(iCloudCVVVerificationFragment, null));
                b bVar = new b(iCloudCVVVerificationFragment);
                this.f44640a = 1;
                if (c4894v.collect(bVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m16384x1(true);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12509b(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1787873818);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1581662922);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C5783U(2);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        final ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = (ITunesAccountPaymentInfoResponse) this.f44630d.getValue();
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_family_member_actionbar);
        boolean zBooleanValue = ((Boolean) this.f44631e.getValue()).booleanValue();
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        boolean z10 = iTunesAccountPaymentInfoResponse != null && ((String) interfaceC25623t0.getValue()).length() > 0;
        interfaceC25604n.mo31810P(1581677685);
        boolean zMo31797C = interfaceC25604n.mo31797C(iTunesAccountPaymentInfoResponse) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC25623t0);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new InterfaceC21222a(this) { // from class: b9.V

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ICloudCVVVerificationFragment f35998b;

                {
                    this.f35998b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    int i11 = ICloudCVVVerificationFragment.f44629f;
                    ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse2 = iTunesAccountPaymentInfoResponse;
                    if (iTunesAccountPaymentInfoResponse2 != null) {
                        this.f35998b.m16385y1(iTunesAccountPaymentInfoResponse2, (String) interfaceC25623t0.getValue());
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, zBooleanValue, new C8452i(strM6520s2, z10, (InterfaceC21222a) objMo31795A2), C1853i.m3073c(779168768, true, new C12508a(this, iTunesAccountPaymentInfoResponse, interfaceC25623t0), interfaceC25604n), interfaceC25604n, 196608, 18);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16384x1(false);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16384x1(false);
        error.toString();
    }

    /* JADX INFO: renamed from: x1 */
    public final void m16384x1(boolean z10) {
        this.f44631e.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y1 */
    public final void m16385y1(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str) {
        if (str.length() == 0 || ((Boolean) this.f44631e.getValue()).booleanValue()) {
            return;
        }
        m16384x1(true);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12510c(iTunesAccountPaymentInfoResponse, str, null), 3);
    }
}
