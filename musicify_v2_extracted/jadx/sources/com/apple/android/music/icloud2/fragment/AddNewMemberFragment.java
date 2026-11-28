package com.apple.android.music.icloud2.fragment;

import E1.M;
import J4.Y;
import K.C1523a0;
import K.P;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import O4.C1812w;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2253o2;
import Sb.E1;
import Sb.Z0;
import T0.A;
import U5.C2431e;
import Vb.B;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.n;
import p011a9.s;
import p011a9.u;
import p020ai.m;
import p020ai.q;
import p020ai.r;
import p033b9.C3087a;
import p033b9.d0;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p506z0.C0;
import p506z0.C6987m0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;", "Lb9/d0;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddNewMemberFragment extends d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f43284g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f43286f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$1$1", f = "AddNewMemberFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p110f.j<String, Boolean> f43288b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p110f.j<String, Boolean> jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f43288b = jVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberFragment.this.new a(this.f43288b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = AddNewMemberFragment.f43284g;
            AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
            if (addNewMemberFragment.A1().hasContactsPermission()) {
                addNewMemberFragment.A1().setContactsPermission(true);
            } else if (addNewMemberFragment.A1().shouldRequestContactsPermission()) {
                this.f43288b.a("android.permission.READ_CONTACTS", null);
            }
            addNewMemberFragment.A1().loadRestrictionState(addNewMemberFragment.t1());
            addNewMemberFragment.A1().loadRemainingMemberSlots(addNewMemberFragment.t1());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$2$1", f = "AddNewMemberFragment.kt", l = {124}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f43290b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ A f43293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5645a1 f43294f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7000t0 interfaceC7000t0, A a10, InterfaceC5645a1 interfaceC5645a1, Continuation continuation) {
            super(2, continuation);
            this.f43292d = interfaceC7000t0;
            this.f43293e = a10;
            this.f43294f = interfaceC5645a1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = AddNewMemberFragment.this.new b(this.f43292d, this.f43293e, this.f43294f, continuation);
            bVar.f43290b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43289a;
            AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f43290b;
                int i11 = AddNewMemberFragment.f43284g;
                if (!((AddNewMemberViewModel.c) this.f43292d.getValue()).f43473e) {
                    return Unit.f62964a;
                }
                if (!addNewMemberFragment.A1().getNeedsSearchFieldFocus()) {
                    return Unit.f62964a;
                }
                C1523a0 c1523a0 = new C1523a0(4);
                this.f43290b = g10;
                this.f43289a = 1;
                if (C6987m0.a(getContext()).o(c1523a0, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            try {
                objA = Boolean.valueOf(A.a(this.f43293e));
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            if (!(objA instanceof q.a)) {
                int i12 = AddNewMemberFragment.f43284g;
                addNewMemberFragment.A1().onSearchFieldFocused();
                InterfaceC5645a1 interfaceC5645a1 = this.f43294f;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.a();
                }
            }
            if (q.a(objA) != null) {
                int i13 = AddNewMemberFragment.f43284g;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f43296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddNewMemberFragment f43297c;

        public c(A a10, AddNewMemberFragment addNewMemberFragment, InterfaceC7000t0 interfaceC7000t0) {
            this.f43295a = interfaceC7000t0;
            this.f43296b = a10;
            this.f43297c = addNewMemberFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = AddNewMemberFragment.f43284g;
                InterfaceC7000t0 interfaceC7000t0 = this.f43295a;
                Integer num2 = ((AddNewMemberViewModel.c) interfaceC7000t0.getValue()).f43475g;
                if (num2 == null || num2.intValue() <= 0) {
                    num2 = null;
                }
                interfaceC6988n2.P(-275000774);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    u.a(0, null, O1.q.q(R.plurals.settings_family_add_members_subtitle_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, interfaceC6988n2), interfaceC6988n2);
                }
                interfaceC6988n2.J();
                s.a(O0.j(aVar, 0.0f, M.f(interfaceC6988n2, R.dimen.padding_8), 0.0f, M.f(interfaceC6988n2, R.dimen.padding_20), 5), H0.i.c(-892864092, true, new com.apple.android.music.icloud2.fragment.b(this.f43296b, this.f43297c, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, 48, 0);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43298a;

        public d(InterfaceC7000t0 interfaceC7000t0) {
            this.f43298a = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
                int i10 = AddNewMemberFragment.f43284g;
                Z0.b(48, 12, iVarE, O1.q.r(R.string.no_searchresult, new Object[]{((AddNewMemberViewModel.c) this.f43298a.getValue()).f43469a}, interfaceC6988n2), null, interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) this.receiver;
            int i10 = AddNewMemberFragment.f43284g;
            String strZ1 = addNewMemberFragment.z1();
            if (strZ1 != null) {
                M9.p.p(M.g(addNewMemberFragment), R.id.family_child_account_start_fragment, p352r2.c.a(new Pair(com.apple.android.music.utils.G.f51106c, strZ1)), null, null, 12);
            } else {
                M9.p.p(M.g(addNewMemberFragment), R.id.family_cvv_verification_fragment, p352r2.c.a(new Pair("intent_key_is_create_child_id", Boolean.TRUE)), null, null, 12);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1", f = "AddNewMemberFragment.kt", l = {BR.isGroup}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43299a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43302d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1$1", f = "AddNewMemberFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<? super CheckICloudMemberResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AddNewMemberFragment f43303a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddNewMemberFragment addNewMemberFragment, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f43303a = addNewMemberFragment;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super CheckICloudMemberResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f43303a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                int i10 = AddNewMemberFragment.f43284g;
                this.f43303a.f43286f.setValue(Boolean.FALSE);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AddNewMemberFragment f43304a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f43305b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f43306c;

            public b(AddNewMemberFragment addNewMemberFragment, String str, String str2) {
                this.f43304a = addNewMemberFragment;
                this.f43305b = str;
                this.f43306c = str2;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x00c1  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = 1;
                CheckICloudMemberResponse checkICloudMemberResponse = (CheckICloudMemberResponse) obj;
                int i11 = AddNewMemberFragment.f43284g;
                AddNewMemberFragment addNewMemberFragment = this.f43304a;
                String str = this.f43305b;
                if (checkICloudMemberResponse != null) {
                    addNewMemberFragment.getClass();
                    if (checkICloudMemberResponse.isValidICloudAccount()) {
                        ICloudAccountType accountType = checkICloudMemberResponse.getAccountType();
                        ICloudAccountType iCloudAccountType = ICloudAccountType.U18;
                        String str2 = this.f43306c;
                        if (accountType == iCloudAccountType || checkICloudMemberResponse.getAccountType() == ICloudAccountType.EDU_18) {
                            M9.p.p(M.g(addNewMemberFragment), R.id.family_child_account_ask_to_buy_fragment, p352r2.c.a(new Pair("intent_key_family_invitee_under18", Boolean.TRUE), new Pair("key_intent_invitee_emailid", str), new Pair("intent_key_send_invitation_only", Boolean.valueOf(checkICloudMemberResponse.isSendInvitationOnly())), new Pair("intent_key_family_invitee_username", str2), new Pair(com.apple.android.music.utils.G.f51106c, addNewMemberFragment.z1())), null, null, 12);
                        } else if (checkICloudMemberResponse.isSendInvitationOnly()) {
                            d0.x1(addNewMemberFragment, str, false, addNewMemberFragment.z1(), null, new B(addNewMemberFragment, i10), null, 172);
                        } else {
                            C1812w c1812wG = M.g(addNewMemberFragment);
                            Bundle bundleA = p352r2.c.a(new Pair("key_intent_invitee_emailid", str), new Pair("key_intent_has_asktobuy_enabled", Boolean.FALSE), new Pair(com.apple.android.music.utils.G.f51106c, addNewMemberFragment.z1()));
                            if (str2 != null) {
                                bundleA.putString("key_intent_contact_display_name", str2);
                            }
                            Unit unit = Unit.f62964a;
                            M9.p.p(c1812wG, R.id.family_member_invite_options_fragment, bundleA, null, null, 12);
                        }
                    } else {
                        d0.x1(addNewMemberFragment, str, false, addNewMemberFragment.z1(), null, new C2431e(addNewMemberFragment, 1), null, 172);
                    }
                } else {
                    d0.x1(addNewMemberFragment, str, false, addNewMemberFragment.z1(), null, new C2431e(addNewMemberFragment, 1), null, 172);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f43301c = str;
            this.f43302d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberFragment.this.new f(this.f43301c, this.f43302d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43299a;
            if (i10 == 0) {
                r.b(obj);
                AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
                FamilyViewModel familyViewModelT1 = addNewMemberFragment.t1();
                String str = this.f43301c;
                C1846v c1846v = new C1846v(familyViewModelT1.checkIfICloudMember(str), new a(addNewMemberFragment, null));
                b bVar = new b(addNewMemberFragment, str, this.f43302d);
                this.f43299a = 1;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AddNewMemberFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f43308a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f43308a = gVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43308a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43309a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f43309a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43309a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43310a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f43310a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43310a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43312b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f43312b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43312b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AddNewMemberFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AddNewMemberFragment() {
        p020ai.k kVarA = p020ai.l.a(m.NONE, new h(new g()));
        this.f43285e = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AddNewMemberViewModel.class), new i(kVarA), new j(kVarA), new k(kVarA));
        this.f43286f = C4.f.h(Boolean.FALSE);
    }

    public final AddNewMemberViewModel A1() {
        return (AddNewMemberViewModel) this.f43285e.getValue();
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        getParentFragmentManager().h0("requestkey_verifyCVV", getViewLifecycleOwner(), new Y(this, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        AddNewMemberFragment addNewMemberFragment;
        interfaceC6988n.P(1891898628);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(A1().getState(), interfaceC6988n);
        interfaceC6988n.P(1707477842);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new A();
            interfaceC6988n.t(objA);
        }
        A a10 = (A) objA;
        interfaceC6988n.J();
        InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) interfaceC6988n.y(C5675o0.f67973p);
        p171i.e eVar = new p171i.e();
        interfaceC6988n.P(1707485520);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new P(this, 2);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        p110f.j jVarG = W.K.g(eVar, (p308oi.l) objA2, interfaceC6988n);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(1707489024);
        boolean zC2 = interfaceC6988n.C(this) | interfaceC6988n.C(jVarG);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj) {
            objA3 = new a(jVarG, null);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        V.g(unit, (p) objA3, interfaceC6988n);
        Boolean boolValueOf = Boolean.valueOf(((AddNewMemberViewModel.c) interfaceC7000t0C.getValue()).f43473e);
        interfaceC6988n.P(1707535729);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C) | interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC5645a1);
        Object objA4 = interfaceC6988n.A();
        if (zO || objA4 == obj) {
            Object bVar = new b(interfaceC7000t0C, a10, interfaceC5645a1, null);
            interfaceC6988n.t(bVar);
            objA4 = bVar;
        }
        interfaceC6988n.J();
        V.g(boolValueOf, (p) objA4, interfaceC6988n);
        Object obj2 = (AddNewMemberViewModel.c) interfaceC7000t0C.getValue();
        interfaceC6988n.P(1707563719);
        boolean zO2 = interfaceC6988n.O(obj2);
        Object objA5 = interfaceC6988n.A();
        if (zO2 || objA5 == obj) {
            addNewMemberFragment = this;
            objA5 = A1().getPreferenceItems((AddNewMemberViewModel.c) interfaceC7000t0C.getValue(), new C3087a(this, 0), new e(0, this, AddNewMemberFragment.class, "onCreateChildAccountClicked", "onCreateChildAccountClicked()V", 0));
            interfaceC6988n.t(objA5);
        } else {
            addNewMemberFragment = this;
        }
        List list = (List) objA5;
        interfaceC6988n.J();
        O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        E0 settingsManager = addNewMemberFragment.A1().getSettingsManager();
        String strS = O1.q.s(interfaceC6988n, R.string.add_family_member_actionbar);
        H0.h hVarC = H0.i.c(1241813475, true, new c(a10, addNewMemberFragment, interfaceC7000t0C), interfaceC6988n);
        interfaceC6988n.P(1205282596);
        AddNewMemberViewModel.c cVar = (AddNewMemberViewModel.c) interfaceC7000t0C.getValue();
        H0.h hVarC2 = (cVar.f43469a.length() <= 0 || cVar.f43472d || !cVar.f43470b.isEmpty()) ? null : H0.i.c(-1210400057, true, new d(interfaceC7000t0C), interfaceC6988n);
        interfaceC6988n.J();
        C2253o2.a(list, settingsManager, null, null, strS, 0.0f, null, hVarC, hVarC2, interfaceC6988n, 12582912, 108);
        interfaceC6988n.P(1205295003);
        if (((Boolean) addNewMemberFragment.f43286f.getValue()).booleanValue()) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f43286f.setValue(Boolean.FALSE);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f43286f.setValue(Boolean.FALSE);
        error.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(String str, String str2) {
        C0 c10 = this.f43286f;
        if (((Boolean) c10.getValue()).booleanValue()) {
            return;
        }
        c10.setValue(Boolean.TRUE);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new f(str, str2, null), 3);
    }

    public final String z1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(com.apple.android.music.utils.G.f51106c);
        }
        return null;
    }
}
