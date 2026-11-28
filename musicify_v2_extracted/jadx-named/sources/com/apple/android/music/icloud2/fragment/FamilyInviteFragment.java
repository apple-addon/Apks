package com.apple.android.music.icloud2.fragment;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1365k;
import p149Gj.C1715f;
import p195J3.C2446B;
import p212K.C2942A0;
import p214K1.C3076h;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p347Qb.C4777a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5852E1;
import p389Sb.C6157v;
import p567b9.AbstractC9873Z;
import p567b9.C9853E;
import p567b9.C9861M;
import p567b9.C9862N;
import p567b9.C9864P;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23995S5;
import p984z0.C25512C0;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;", "Lb9/Z;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyInviteFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44588f = 0;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f44589d = C0558f.m1093h(null);

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44590e = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInviteFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12486a {

        /* JADX INFO: renamed from: a */
        public final String f44591a;

        /* JADX INFO: renamed from: b */
        public final String f44592b;

        /* JADX INFO: renamed from: c */
        public final String f44593c;

        /* JADX INFO: renamed from: d */
        public final String f44594d;

        public C12486a(String str, String str2, String str3, String str4) {
            this.f44591a = str;
            this.f44592b = str2;
            this.f44593c = str3;
            this.f44594d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12486a)) {
                return false;
            }
            C12486a c12486a = (C12486a) obj;
            return C19981l.m26521c(this.f44591a, c12486a.f44591a) && C19981l.m26521c(this.f44592b, c12486a.f44592b) && C19981l.m26521c(this.f44593c, c12486a.f44593c) && C19981l.m26521c(this.f44594d, c12486a.f44594d);
        }

        public final int hashCode() {
            int iHashCode = this.f44591a.hashCode() * 31;
            String str = this.f44592b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f44593c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f44594d;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilyInvite(inviteCode=");
            sb2.append(this.f44591a);
            sb2.append(", organizerEmail=");
            sb2.append(this.f44592b);
            sb2.append(", organizerFirstName=");
            sb2.append(this.f44593c);
            sb2.append(", organizerLastName=");
            return C2446B.m3847a(sb2, this.f44594d, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInviteFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$ScreenContent$1$1", m24904f = "FamilyInviteFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12487b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C12487b(Continuation<? super C12487b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyInviteFragment.this.new C12487b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12487b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String queryParameter;
            String string;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = FamilyInviteFragment.f44588f;
            FamilyInviteFragment familyInviteFragment = FamilyInviteFragment.this;
            Bundle arguments = familyInviteFragment.getArguments();
            Uri uri = (arguments == null || (string = arguments.getString("url")) == null) ? null : Uri.parse(string);
            if (uri == null || !C19981l.m26521c(uri.getQueryParameter("aaaction"), "showFamilyInvite") || (queryParameter = uri.getQueryParameter("inviteCode")) == null) {
                familyInviteFragment.finish();
            } else {
                familyInviteFragment.f44589d.setValue(new C12486a(queryParameter, uri.getQueryParameter("organizerEmail"), uri.getQueryParameter("organizerFirstName"), uri.getQueryParameter("organizerLastName")));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1", m24904f = "FamilyInviteFragment.kt", m24905l = {C13449BR.hideEllipse, 188}, m24906m = "invokeSuspend")
    public static final class C12488c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44596a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f44597b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FamilyInviteFragment f44598c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44599d;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyInviteFragment f44600a;

            public a(FamilyInviteFragment familyInviteFragment) {
                this.f44600a = familyInviteFragment;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: c */
            public final Object m16380c(Continuation continuation) {
                C12526j c12526j;
                FamilyInviteFragment familyInviteFragment;
                if (continuation instanceof C12526j) {
                    c12526j = (C12526j) continuation;
                    int i10 = c12526j.f44676d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c12526j.f44676d = i10 - Integer.MIN_VALUE;
                    } else {
                        c12526j = new C12526j(this, continuation);
                    }
                } else {
                    c12526j = new C12526j(this, continuation);
                }
                Object obj = c12526j.f44674b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c12526j.f44676d;
                try {
                    try {
                        if (i11 == 0) {
                            C8541r.m11034b(obj);
                            C4777a c4777a = C4777a.f15977a;
                            c12526j.f44673a = this;
                            c12526j.f44676d = 1;
                            c4777a.getClass();
                            if (C4777a.m7049c(true, true, c12526j) == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            this = c12526j.f44673a;
                            C8541r.m11034b(obj);
                        }
                        familyInviteFragment = this.f44600a;
                        int i12 = FamilyInviteFragment.f44588f;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        int i13 = FamilyInviteFragment.f44588f;
                        familyInviteFragment = this.f44600a;
                    }
                    familyInviteFragment.m16379y1(false);
                    this.f44600a.finish();
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    FamilyInviteFragment familyInviteFragment2 = this.f44600a;
                    int i14 = FamilyInviteFragment.f44588f;
                    familyInviteFragment2.m16379y1(false);
                    this.f44600a.finish();
                    throw th2;
                }
            }

            @Override // p355Qj.InterfaceC4866h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m16380c(continuation);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyInviteFragment f44601a;

            public b(FamilyInviteFragment familyInviteFragment) {
                this.f44601a = familyInviteFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = FamilyInviteFragment.f44588f;
                FamilyInviteFragment familyInviteFragment = this.f44601a;
                familyInviteFragment.m16379y1(false);
                familyInviteFragment.finish();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12488c(boolean z10, FamilyInviteFragment familyInviteFragment, String str, Continuation<? super C12488c> continuation) {
            super(2, continuation);
            this.f44597b = z10;
            this.f44598c = familyInviteFragment;
            this.f44599d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12488c(this.f44597b, this.f44598c, this.f44599d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12488c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        
            return r0;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44596a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = this.f44599d;
                boolean z10 = this.f44597b;
                FamilyInviteFragment familyInviteFragment = this.f44598c;
                if (z10) {
                    InterfaceC4864g<AcceptFamilyInvitationResponse> interfaceC4864gAcceptInvitation = familyInviteFragment.m14175t1().acceptInvitation(str);
                    a aVar = new a(familyInviteFragment);
                    this.f44596a = 1;
                } else {
                    InterfaceC4864g<ICloudBaseResponse> interfaceC4864gDeclineInvitation = familyInviteFragment.m14175t1().declineInvitation(str);
                    b bVar = new b(familyInviteFragment);
                    this.f44596a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x02af  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        FamilyInviteFragment familyInviteFragment;
        C20704w c20704w;
        int i11;
        String string;
        InterfaceC25604n.a.C26305a c26305a;
        boolean zMo31809O;
        Object objMo31795A;
        String str;
        String str2;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        interfaceC25604n2.mo31810P(263199620);
        Unit unit = Unit.f64582a;
        interfaceC25604n2.mo31810P(-1536286242);
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = (i12 > 4 && interfaceC25604n2.mo31809O(this)) || (i10 & 6) == 4;
        Object objMo31795A2 = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
        if (z10 || objMo31795A2 == c26305a2) {
            objMo31795A2 = new C12487b(null);
            interfaceC25604n2.mo31830t(objMo31795A2);
        }
        interfaceC25604n2.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
        C12486a c12486a = (C12486a) this.f44589d.getValue();
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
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
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n2, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
        interfaceC25604n2.mo31810P(317639372);
        if (c12486a != null) {
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5589f1.m8193d(aVar, 1.0f), c20704wM2927m, 0.0f, 6);
            C6157v.f20766a.getClass();
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8147e(interfaceC4280iM2925k, C6157v.m8445e(false, 0.0f, interfaceC25604n2, C13449BR.showMoreOptionsButton, 2)), C0953M.m1665f(interfaceC25604n2, R.dimen.margin_24), 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, interfaceC25604n2, 54);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            c20704w = c20704wM2927m;
            C2942A0.m4779a(C23398c.m29691a(R.drawable.family_cloud, interfaceC25604n2, 6), null, null, null, null, 0.0f, null, interfaceC25604n2, 56, 124);
            InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.larger_margin), 1);
            String str3 = c12486a.f44593c;
            if (str3 == null || (str = c12486a.f44594d) == null || (str2 = c12486a.f44592b) == null) {
                string = getString(R.string.text_familyinvite_info_noname);
                C19981l.m26522d(string);
            } else {
                string = getString(R.string.text_familyinvite_info, str3, str, str2);
                C19981l.m26522d(string);
            }
            C23995S5.m30325b(string, interfaceC4280iM8150h2, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36254h.m24823d(interfaceC25604n2), interfaceC25604n, 0, 0, 130040);
            interfaceC25604n2 = interfaceC25604n;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14529j, interfaceC25604n2, 6);
            int iHashCode3 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode3, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n2);
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.btn_text_decline);
            interfaceC25604n2.mo31810P(-1466890624);
            familyInviteFragment = this;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c12486a) | ((i12 > 4 && interfaceC25604n2.mo31809O(familyInviteFragment)) || (i10 & 6) == 4);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O2) {
                c26305a = c26305a2;
            } else {
                c26305a = c26305a2;
                if (objMo31795A3 == c26305a) {
                }
                interfaceC25604n2.mo31804J();
                i11 = 0;
                C9864P.m14172a(strM6520s, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 0);
                String strM6520s2 = C4303q.m6520s(interfaceC25604n2, R.string.btn_text_accept);
                interfaceC25604n2.mo31810P(-1466882977);
                zMo31809O = interfaceC25604n2.mo31809O(c12486a) | ((i12 <= 4 && interfaceC25604n2.mo31809O(familyInviteFragment)) || (i10 & 6) == 4);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C9862N(familyInviteFragment, 0, c12486a);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C9864P.m14172a(strM6520s2, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31831u();
            }
            objMo31795A3 = new C9861M(familyInviteFragment, 0, c12486a);
            interfaceC25604n2.mo31830t(objMo31795A3);
            interfaceC25604n2.mo31804J();
            i11 = 0;
            C9864P.m14172a(strM6520s, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 0);
            String strM6520s3 = C4303q.m6520s(interfaceC25604n2, R.string.btn_text_accept);
            interfaceC25604n2.mo31810P(-1466882977);
            zMo31809O = interfaceC25604n2.mo31809O(c12486a) | ((i12 <= 4 && interfaceC25604n2.mo31809O(familyInviteFragment)) || (i10 & 6) == 4);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C9862N(familyInviteFragment, 0, c12486a);
                interfaceC25604n2.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C9862N(familyInviteFragment, 0, c12486a);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C9864P.m14172a(strM6520s3, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31831u();
        } else {
            familyInviteFragment = this;
            c20704w = c20704wM2927m;
            i11 = 0;
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(317698543);
        if (((Boolean) familyInviteFragment.f44590e.getValue()).booleanValue()) {
            C5852E1.m8325a(null, interfaceC25604n2, i11, 1);
        }
        interfaceC25604n2.mo31804J();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C9853E.f35955a, interfaceC25604n2, 56);
        interfaceC25604n2.mo31831u();
        interfaceC25604n2.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16379y1(false);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16379y1(false);
        error.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x1 */
    public final void m16378x1(String str, boolean z10) {
        if (((Boolean) this.f44590e.getValue()).booleanValue()) {
            return;
        }
        m16379y1(true);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12488c(z10, this, str, null), 3);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m16379y1(boolean z10) {
        this.f44590e.setValue(Boolean.valueOf(z10));
    }
}
