package com.apple.android.music.icloud2.fragment;

import ai.C8535l;
import ai.C8540q;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType;
import com.apple.android.music.utils.C15495G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p087E.C0911a;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p196J4.C2658Y;
import p212K.C2971P;
import p212K.C2993a0;
import p262M9.C3671p;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4390w;
import p355Qj.C4894v;
import p355Qj.InterfaceC4866h;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5852E1;
import p389Sb.C5997Z0;
import p389Sb.C6111o2;
import p398T0.C6219A;
import p424U5.C6644e;
import p449Vb.C7087B;
import p457W.C7296K;
import p548a9.C8462s;
import p548a9.C8464u;
import p567b9.AbstractC9881d0;
import p567b9.C9874a;
import p628f.C18351j;
import p681i.C19025e;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p824q3.C21844b;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.C25602m0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;", "Lb9/d0;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AddNewMemberFragment extends AbstractC9881d0 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f44502g = 0;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f44503e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f44504f;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$1$1", m24904f = "AddNewMemberFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12446a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18351j<String, Boolean> f44506b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12446a(C18351j<String, Boolean> c18351j, Continuation<? super C12446a> continuation) {
            super(2, continuation);
            this.f44506b = c18351j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberFragment.this.new C12446a(this.f44506b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12446a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AddNewMemberFragment.f44502g;
            AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
            if (addNewMemberFragment.m16369A1().hasContactsPermission()) {
                addNewMemberFragment.m16369A1().setContactsPermission(true);
            } else if (addNewMemberFragment.m16369A1().shouldRequestContactsPermission()) {
                this.f44506b.mo12333a("android.permission.READ_CONTACTS", null);
            }
            addNewMemberFragment.m16369A1().loadRestrictionState(addNewMemberFragment.m14175t1());
            addNewMemberFragment.m16369A1().loadRemainingMemberSlots(addNewMemberFragment.m14175t1());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$2$1", m24904f = "AddNewMemberFragment.kt", m24905l = {124}, m24906m = "invokeSuspend")
    public static final class C12447b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44507a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f44508b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f44510d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6219A f44511e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21430a1 f44512f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12447b(InterfaceC25623t0 interfaceC25623t0, C6219A c6219a, InterfaceC21430a1 interfaceC21430a1, Continuation continuation) {
            super(2, continuation);
            this.f44510d = interfaceC25623t0;
            this.f44511e = c6219a;
            this.f44512f = interfaceC21430a1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12447b c12447b = AddNewMemberFragment.this.new C12447b(this.f44510d, this.f44511e, this.f44512f, continuation);
            c12447b.f44508b = obj;
            return c12447b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12447b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM11033a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44507a;
            AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f44508b;
                int i11 = AddNewMemberFragment.f44502g;
                if (!((AddNewMemberViewModel.C12531c) this.f44510d.getValue()).f44691e) {
                    return Unit.f64582a;
                }
                if (!addNewMemberFragment.m16369A1().getNeedsSearchFieldFocus()) {
                    return Unit.f64582a;
                }
                C2993a0 c2993a0 = new C2993a0(4);
                this.f44508b = interfaceC4052G;
                this.f44507a = 1;
                if (C25602m0.m31793a(getContext()).mo25628o(c2993a0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            try {
                objM11033a = Boolean.valueOf(C6219A.m8502a(this.f44511e));
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            if (!(objM11033a instanceof C8540q.a)) {
                int i12 = AddNewMemberFragment.f44502g;
                addNewMemberFragment.m16369A1().onSearchFieldFocused();
                InterfaceC21430a1 interfaceC21430a1 = this.f44512f;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28177a();
                }
            }
            if (C8540q.m11032a(objM11033a) != null) {
                int i13 = AddNewMemberFragment.f44502g;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12448c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f44513a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6219A f44514b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddNewMemberFragment f44515c;

        public C12448c(C6219A c6219a, AddNewMemberFragment addNewMemberFragment, InterfaceC25623t0 interfaceC25623t0) {
            this.f44513a = interfaceC25623t0;
            this.f44514b = c6219a;
            this.f44515c = addNewMemberFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                int i10 = AddNewMemberFragment.f44502g;
                InterfaceC25623t0 interfaceC25623t0 = this.f44513a;
                Integer num2 = ((AddNewMemberViewModel.C12531c) interfaceC25623t0.getValue()).f44693g;
                if (num2 == null || num2.intValue() <= 0) {
                    num2 = null;
                }
                interfaceC25604n2.mo31810P(-275000774);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    C8464u.m10972a(0, null, C4303q.m6518q(R.plurals.settings_family_add_members_subtitle_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, interfaceC25604n2), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
                C8462s.m10969a(C5550O0.m8152j(aVar, 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.padding_20), 5), C1853i.m3073c(-892864092, true, new C12518b(this.f44514b, this.f44515c, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, 48, 0);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12449d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f44516a;

        public C12449d(InterfaceC25623t0 interfaceC25623t0) {
            this.f44516a = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
                int i10 = AddNewMemberFragment.f44502g;
                C5997Z0.m8384b(48, 12, interfaceC4280iM8194e, C4303q.m6519r(R.string.no_searchresult, new Object[]{((AddNewMemberViewModel.C12531c) this.f44516a.getValue()).f44687a}, interfaceC25604n2), null, interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12450e extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) this.receiver;
            int i10 = AddNewMemberFragment.f44502g;
            String strM16371z1 = addNewMemberFragment.m16371z1();
            if (strM16371z1 != null) {
                C3671p.m5699p(C0953M.m1666g(addNewMemberFragment), R.id.family_child_account_start_fragment, C22902c.m29230a(new Pair(C15495G.f52484c, strM16371z1)), null, null, 12);
            } else {
                C3671p.m5699p(C0953M.m1666g(addNewMemberFragment), R.id.family_cvv_verification_fragment, C22902c.m29230a(new Pair("intent_key_is_create_child_id", Boolean.TRUE)), null, null, 12);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1", m24904f = "AddNewMemberFragment.kt", m24905l = {C13449BR.isGroup}, m24906m = "invokeSuspend")
    public static final class C12451f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44517a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44519c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44520d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1$1", m24904f = "AddNewMemberFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CheckICloudMemberResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AddNewMemberFragment f44521a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddNewMemberFragment addNewMemberFragment, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f44521a = addNewMemberFragment;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super CheckICloudMemberResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
                return new a(this.f44521a, continuation).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                int i10 = AddNewMemberFragment.f44502g;
                this.f44521a.f44504f.setValue(Boolean.FALSE);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AddNewMemberFragment f44522a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f44523b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f44524c;

            public b(AddNewMemberFragment addNewMemberFragment, String str, String str2) {
                this.f44522a = addNewMemberFragment;
                this.f44523b = str;
                this.f44524c = str2;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x00c1  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = 1;
                CheckICloudMemberResponse checkICloudMemberResponse = (CheckICloudMemberResponse) obj;
                int i11 = AddNewMemberFragment.f44502g;
                AddNewMemberFragment addNewMemberFragment = this.f44522a;
                String str = this.f44523b;
                if (checkICloudMemberResponse != null) {
                    addNewMemberFragment.getClass();
                    if (checkICloudMemberResponse.isValidICloudAccount()) {
                        ICloudAccountType accountType = checkICloudMemberResponse.getAccountType();
                        ICloudAccountType iCloudAccountType = ICloudAccountType.U18;
                        String str2 = this.f44524c;
                        if (accountType == iCloudAccountType || checkICloudMemberResponse.getAccountType() == ICloudAccountType.EDU_18) {
                            C3671p.m5699p(C0953M.m1666g(addNewMemberFragment), R.id.family_child_account_ask_to_buy_fragment, C22902c.m29230a(new Pair("intent_key_family_invitee_under18", Boolean.TRUE), new Pair("key_intent_invitee_emailid", str), new Pair("intent_key_send_invitation_only", Boolean.valueOf(checkICloudMemberResponse.isSendInvitationOnly())), new Pair("intent_key_family_invitee_username", str2), new Pair(C15495G.f52484c, addNewMemberFragment.m16371z1())), null, null, 12);
                        } else if (checkICloudMemberResponse.isSendInvitationOnly()) {
                            AbstractC9881d0.m14182x1(addNewMemberFragment, str, false, addNewMemberFragment.m16371z1(), null, new C7087B(addNewMemberFragment, i10), null, 172);
                        } else {
                            C4390w c4390wM1666g = C0953M.m1666g(addNewMemberFragment);
                            Bundle bundleM29230a = C22902c.m29230a(new Pair("key_intent_invitee_emailid", str), new Pair("key_intent_has_asktobuy_enabled", Boolean.FALSE), new Pair(C15495G.f52484c, addNewMemberFragment.m16371z1()));
                            if (str2 != null) {
                                bundleM29230a.putString("key_intent_contact_display_name", str2);
                            }
                            Unit unit = Unit.f64582a;
                            C3671p.m5699p(c4390wM1666g, R.id.family_member_invite_options_fragment, bundleM29230a, null, null, 12);
                        }
                    } else {
                        AbstractC9881d0.m14182x1(addNewMemberFragment, str, false, addNewMemberFragment.m16371z1(), null, new C6644e(addNewMemberFragment, 1), null, 172);
                    }
                } else {
                    AbstractC9881d0.m14182x1(addNewMemberFragment, str, false, addNewMemberFragment.m16371z1(), null, new C6644e(addNewMemberFragment, 1), null, 172);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12451f(String str, String str2, Continuation<? super C12451f> continuation) {
            super(2, continuation);
            this.f44519c = str;
            this.f44520d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberFragment.this.new C12451f(this.f44519c, this.f44520d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12451f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44517a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AddNewMemberFragment addNewMemberFragment = AddNewMemberFragment.this;
                FamilyViewModel familyViewModelM14175t1 = addNewMemberFragment.m14175t1();
                String str = this.f44519c;
                C4894v c4894v = new C4894v(familyViewModelM14175t1.checkIfICloudMember(str), new a(addNewMemberFragment, null));
                b bVar = new b(addNewMemberFragment, str, this.f44520d);
                this.f44517a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12452g extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12452g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AddNewMemberFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12453h extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12452g f44526a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12453h(C12452g c12452g) {
            super(0);
            this.f44526a = c12452g;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44526a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12454i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44527a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12454i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44527a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44527a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12455j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44528a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12455j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44528a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44528a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.AddNewMemberFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12456k extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44530b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12456k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44530b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44530b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AddNewMemberFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AddNewMemberFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12453h(new C12452g()));
        this.f44503e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AddNewMemberViewModel.class), new C12454i(interfaceC8534kM11030a), new C12455j(interfaceC8534kM11030a), new C12456k(interfaceC8534kM11030a));
        this.f44504f = C0558f.m1093h(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: A1 */
    public final AddNewMemberViewModel m16369A1() {
        return (AddNewMemberViewModel) this.f44503e.getValue();
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        getParentFragmentManager().m12191h0("requestkey_verifyCVV", getViewLifecycleOwner(), new C2658Y(this, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        AddNewMemberFragment addNewMemberFragment;
        interfaceC25604n.mo31810P(1891898628);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16369A1().getState(), interfaceC25604n);
        interfaceC25604n.mo31810P(1707477842);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C6219A();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C6219A c6219a = (C6219A) objMo31795A;
        interfaceC25604n.mo31804J();
        InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) interfaceC25604n.mo31835y(C21471o0.f69659p);
        C19025e c19025e = new C19025e();
        interfaceC25604n.mo31810P(1707485520);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C2971P(this, 2);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C18351j c18351jM9764g = C7296K.m9764g(c19025e, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(1707489024);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(c18351jM9764g);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj) {
            objMo31795A3 = new C12446a(c18351jM9764g, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        Boolean boolValueOf = Boolean.valueOf(((AddNewMemberViewModel.C12531c) interfaceC25623t0M28510c.getValue()).f44691e);
        interfaceC25604n.mo31810P(1707535729);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M28510c) | interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC21430a1);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A4 == obj) {
            Object c12447b = new C12447b(interfaceC25623t0M28510c, c6219a, interfaceC21430a1, null);
            interfaceC25604n.mo31830t(c12447b);
            objMo31795A4 = c12447b;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A4, interfaceC25604n);
        Object obj2 = (AddNewMemberViewModel.C12531c) interfaceC25623t0M28510c.getValue();
        interfaceC25604n.mo31810P(1707563719);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(obj2);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A5 == obj) {
            addNewMemberFragment = this;
            objMo31795A5 = m16369A1().getPreferenceItems((AddNewMemberViewModel.C12531c) interfaceC25623t0M28510c.getValue(), new C9874a(this, 0), new C12450e(0, this, AddNewMemberFragment.class, "onCreateChildAccountClicked", "onCreateChildAccountClicked()V", 0));
            interfaceC25604n.mo31830t(objMo31795A5);
        } else {
            addNewMemberFragment = this;
        }
        List list = (List) objMo31795A5;
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C19374E0 settingsManager = addNewMemberFragment.m16369A1().getSettingsManager();
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_family_member_actionbar);
        C1852h c1852hM3073c = C1853i.m3073c(1241813475, true, new C12448c(c6219a, addNewMemberFragment, interfaceC25623t0M28510c), interfaceC25604n);
        interfaceC25604n.mo31810P(1205282596);
        AddNewMemberViewModel.C12531c c12531c = (AddNewMemberViewModel.C12531c) interfaceC25623t0M28510c.getValue();
        C1852h c1852hM3073c2 = (c12531c.f44687a.length() <= 0 || c12531c.f44690d || !c12531c.f44688b.isEmpty()) ? null : C1853i.m3073c(-1210400057, true, new C12449d(interfaceC25623t0M28510c), interfaceC25604n);
        interfaceC25604n.mo31804J();
        C6111o2.m8434a(list, settingsManager, null, null, strM6520s, 0.0f, null, c1852hM3073c, c1852hM3073c2, interfaceC25604n, 12582912, 108);
        interfaceC25604n.mo31810P(1205295003);
        if (((Boolean) addNewMemberFragment.f44504f.getValue()).booleanValue()) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f44504f.setValue(Boolean.FALSE);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f44504f.setValue(Boolean.FALSE);
        error.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y1 */
    public final void m16370y1(String str, String str2) {
        C25512C0 c25512c0 = this.f44504f;
        if (((Boolean) c25512c0.getValue()).booleanValue()) {
            return;
        }
        c25512c0.setValue(Boolean.TRUE);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12451f(str, str2, null), 3);
    }

    /* JADX INFO: renamed from: z1 */
    public final String m16371z1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(C15495G.f52484c);
        }
        return null;
    }
}
