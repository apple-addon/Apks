package com.apple.android.music.icloud2.fragment;

import E1.M;
import J3.B;
import K.A0;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import O1.q;
import Qj.InterfaceC1833h;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.C2298v;
import Sb.E1;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p033b9.N;
import p033b9.P;
import p033b9.Z;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C0;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;", "Lb9/Z;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInviteFragment extends Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43370f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f43371d = C4.f.h(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43372e = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f43373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f43374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f43375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f43376d;

        public a(String str, String str2, String str3, String str4) {
            this.f43373a = str;
            this.f43374b = str2;
            this.f43375c = str3;
            this.f43376d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f43373a, aVar.f43373a) && kotlin.jvm.internal.l.c(this.f43374b, aVar.f43374b) && kotlin.jvm.internal.l.c(this.f43375c, aVar.f43375c) && kotlin.jvm.internal.l.c(this.f43376d, aVar.f43376d);
        }

        public final int hashCode() {
            int iHashCode = this.f43373a.hashCode() * 31;
            String str = this.f43374b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f43375c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f43376d;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FamilyInvite(inviteCode=");
            sb2.append(this.f43373a);
            sb2.append(", organizerEmail=");
            sb2.append(this.f43374b);
            sb2.append(", organizerFirstName=");
            sb2.append(this.f43375c);
            sb2.append(", organizerLastName=");
            return B.a(sb2, this.f43376d, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$ScreenContent$1$1", f = "FamilyInviteFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyInviteFragment.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String queryParameter;
            String string;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = FamilyInviteFragment.f43370f;
            FamilyInviteFragment familyInviteFragment = FamilyInviteFragment.this;
            Bundle arguments = familyInviteFragment.getArguments();
            Uri uri = (arguments == null || (string = arguments.getString("url")) == null) ? null : Uri.parse(string);
            if (uri == null || !kotlin.jvm.internal.l.c(uri.getQueryParameter("aaaction"), "showFamilyInvite") || (queryParameter = uri.getQueryParameter("inviteCode")) == null) {
                familyInviteFragment.finish();
            } else {
                familyInviteFragment.f43371d.setValue(new a(queryParameter, uri.getQueryParameter("organizerEmail"), uri.getQueryParameter("organizerFirstName"), uri.getQueryParameter("organizerLastName")));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1", f = "FamilyInviteFragment.kt", l = {BR.hideEllipse, 188}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f43379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FamilyInviteFragment f43380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43381d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyInviteFragment f43382a;

            public a(FamilyInviteFragment familyInviteFragment) {
                this.f43382a = familyInviteFragment;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object c(Continuation continuation) {
                j jVar;
                FamilyInviteFragment familyInviteFragment;
                if (continuation instanceof j) {
                    jVar = (j) continuation;
                    int i10 = jVar.f43458d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        jVar.f43458d = i10 - Integer.MIN_VALUE;
                    } else {
                        jVar = new j(this, continuation);
                    }
                } else {
                    jVar = new j(this, continuation);
                }
                Object obj = jVar.f43456b;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = jVar.f43458d;
                try {
                    try {
                        if (i11 == 0) {
                            r.b(obj);
                            Qb.a aVar2 = Qb.a.f15781a;
                            jVar.f43455a = this;
                            jVar.f43458d = 1;
                            aVar2.getClass();
                            if (Qb.a.c(true, true, jVar) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            this = jVar.f43455a;
                            r.b(obj);
                        }
                        familyInviteFragment = this.f43382a;
                        int i12 = FamilyInviteFragment.f43370f;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                        int i13 = FamilyInviteFragment.f43370f;
                        familyInviteFragment = this.f43382a;
                    }
                    familyInviteFragment.y1(false);
                    this.f43382a.finish();
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    FamilyInviteFragment familyInviteFragment2 = this.f43382a;
                    int i14 = FamilyInviteFragment.f43370f;
                    familyInviteFragment2.y1(false);
                    this.f43382a.finish();
                    throw th2;
                }
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(continuation);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyInviteFragment f43383a;

            public b(FamilyInviteFragment familyInviteFragment) {
                this.f43383a = familyInviteFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = FamilyInviteFragment.f43370f;
                FamilyInviteFragment familyInviteFragment = this.f43383a;
                familyInviteFragment.y1(false);
                familyInviteFragment.finish();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, FamilyInviteFragment familyInviteFragment, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f43379b = z10;
            this.f43380c = familyInviteFragment;
            this.f43381d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f43379b, this.f43380c, this.f43381d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43378a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                goto L50
            L19:
                p020ai.r.b(r6)
                java.lang.String r6 = r5.f43381d
                boolean r1 = r5.f43379b
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment r4 = r5.f43380c
                if (r1 == 0) goto L3a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r4.t1()
                Qj.g r6 = r1.acceptInvitation(r6)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$a
                r1.<init>(r4)
                r5.f43378a = r3
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
                goto L4f
            L3a:
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r4.t1()
                Qj.g r6 = r1.declineInvitation(r6)
                com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$b r1 = new com.apple.android.music.icloud2.fragment.FamilyInviteFragment$c$b
                r1.<init>(r4)
                r5.f43378a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.fragment.FamilyInviteFragment.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x02af  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        FamilyInviteFragment familyInviteFragment;
        C5525w c5525w;
        int i11;
        String string;
        InterfaceC6988n.a.C0912a c0912a;
        boolean zO;
        Object objA;
        String str;
        String str2;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        interfaceC6988n2.P(263199620);
        Unit unit = Unit.f62964a;
        interfaceC6988n2.P(-1536286242);
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = (i12 > 4 && interfaceC6988n2.O(this)) || (i10 & 6) == 4;
        Object objA2 = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
        if (z10 || objA2 == c0912a2) {
            objA2 = new b(null);
            interfaceC6988n2.t(objA2);
        }
        interfaceC6988n2.J();
        V.g(unit, (p) objA2, interfaceC6988n2);
        a aVar = (a) this.f43371d.getValue();
        O0.i.a aVar2 = O0.i.a.f14365a;
        O0.i iVarD = C2062f1.d(aVar2, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n2.m());
        J0 j0Q = interfaceC6988n2.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar3 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n2.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar3);
        } else {
            interfaceC6988n2.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n2, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n2, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n2);
        C5525w c5525wM = Gj.f.m(interfaceC6988n2);
        interfaceC6988n2.P(317639372);
        if (aVar != null) {
            O0.i iVarK = Gj.f.k(C2062f1.d(aVar2, 1.0f), c5525wM, 0.0f, 6);
            C2298v.f20504a.getClass();
            O0.i iVarH = O0.h(O0.e(iVarK, C2298v.e(false, 0.0f, interfaceC6988n2, BR.showMoreOptionsButton, 2)), M.f(interfaceC6988n2, R.dimen.margin_24), 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, interfaceC6988n2, 54);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarH, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            c5525w = c5525wM;
            A0.a(p411u1.c.a(R.drawable.family_cloud, interfaceC6988n2, 6), null, null, null, null, 0.0f, null, interfaceC6988n2, 56, 124);
            O0.i iVarH2 = O0.h(C2062f1.e(aVar2, 1.0f), 0.0f, M.f(interfaceC6988n2, R.dimen.larger_margin), 1);
            String str3 = aVar.f43375c;
            if (str3 == null || (str = aVar.f43376d) == null || (str2 = aVar.f43374b) == null) {
                string = getString(R.string.text_familyinvite_info_noname);
                kotlin.jvm.internal.l.d(string);
            } else {
                string = getString(R.string.text_familyinvite_info, str3, str, str2);
                kotlin.jvm.internal.l.d(string);
            }
            S5.b(string, iVarH2, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35705h.d(interfaceC6988n2), interfaceC6988n, 0, 0, 130040);
            interfaceC6988n2 = interfaceC6988n;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18737g, O0.c.a.f14348j, interfaceC6988n2, 6);
            int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q3 = interfaceC6988n2.q();
            O0.i iVarC3 = O0.h.c(iVarE, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            H1.c(j0Q3, eVar, interfaceC6988n2);
            F9.k.e(iHashCode3, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            String strS = q.s(interfaceC6988n2, R.string.btn_text_decline);
            interfaceC6988n2.P(-1466890624);
            familyInviteFragment = this;
            boolean zO2 = interfaceC6988n2.O(aVar) | ((i12 > 4 && interfaceC6988n2.O(familyInviteFragment)) || (i10 & 6) == 4);
            Object objA3 = interfaceC6988n2.A();
            if (zO2) {
                c0912a = c0912a2;
            } else {
                c0912a = c0912a2;
                if (objA3 == c0912a) {
                }
                interfaceC6988n2.J();
                i11 = 0;
                P.a(strS, (p308oi.a) objA3, interfaceC6988n2, 0);
                String strS2 = q.s(interfaceC6988n2, R.string.btn_text_accept);
                interfaceC6988n2.P(-1466882977);
                zO = interfaceC6988n2.O(aVar) | ((i12 <= 4 && interfaceC6988n2.O(familyInviteFragment)) || (i10 & 6) == 4);
                objA = interfaceC6988n2.A();
                if (zO || objA == c0912a) {
                    objA = new N(familyInviteFragment, 0, aVar);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                P.a(strS2, (p308oi.a) objA, interfaceC6988n2, 0);
                interfaceC6988n2.u();
                interfaceC6988n2.u();
            }
            objA3 = new p033b9.M(familyInviteFragment, 0, aVar);
            interfaceC6988n2.t(objA3);
            interfaceC6988n2.J();
            i11 = 0;
            P.a(strS, (p308oi.a) objA3, interfaceC6988n2, 0);
            String strS3 = q.s(interfaceC6988n2, R.string.btn_text_accept);
            interfaceC6988n2.P(-1466882977);
            zO = interfaceC6988n2.O(aVar) | ((i12 <= 4 && interfaceC6988n2.O(familyInviteFragment)) || (i10 & 6) == 4);
            objA = interfaceC6988n2.A();
            if (zO) {
                objA = new N(familyInviteFragment, 0, aVar);
                interfaceC6988n2.t(objA);
            } else {
                objA = new N(familyInviteFragment, 0, aVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            P.a(strS3, (p308oi.a) objA, interfaceC6988n2, 0);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        } else {
            familyInviteFragment = this;
            c5525w = c5525wM;
            i11 = 0;
        }
        interfaceC6988n2.J();
        interfaceC6988n2.P(317698543);
        if (((Boolean) familyInviteFragment.f43372e.getValue()).booleanValue()) {
            E1.a(null, interfaceC6988n2, i11, 1);
        }
        interfaceC6988n2.J();
        F.a(n.f17007b.b(c5525w), p033b9.E.f35408a, interfaceC6988n2, 56);
        interfaceC6988n2.u();
        interfaceC6988n2.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        y1(false);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        y1(false);
        error.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(String str, boolean z10) {
        if (((Boolean) this.f43372e.getValue()).booleanValue()) {
            return;
        }
        y1(true);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new c(z10, this, str, null), 3);
    }

    public final void y1(boolean z10) {
        this.f43372e.setValue(Boolean.valueOf(z10));
    }
}
