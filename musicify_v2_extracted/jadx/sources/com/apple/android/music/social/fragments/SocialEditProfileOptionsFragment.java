package com.apple.android.music.social.fragments;

import Ck.h0;
import Ck.k0;
import K.U;
import N5.P;
import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.C2266q1;
import Sb.C2279s1;
import Sb.C2298v;
import X8.C2735t;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import com.apple.android.music.ui.modal.C4089b0;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.ContextMenuImageKt;
import com.apple.android.music.ui.modal.H;
import com.apple.android.music.ui.modal.X;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.x;
import p057cb.C3166i;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u0016\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/common/T0;", "", "saveResult", "", "showEditNameDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialEditProfileOptionsFragment extends Yb.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f50041g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f50042h = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2279s1 f50044f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SocialEditProfileOptionsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50046a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50046a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50046a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50047a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50047a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50047a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50048a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50048a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50048a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50050b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50050b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50050b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SocialEditProfileOptionsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialEditProfileOptionsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50043e = a0.a(this, G.f62970a.b(SocialProfileEditViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h1(SocialEditProfileOptionsFragment socialEditProfileOptionsFragment, String str, Uri uri, int i10) {
        Attributes attributes;
        String handle = null;
        String str2 = (i10 & 1) != 0 ? null : str;
        Uri uri2 = (i10 & 2) != 0 ? null : uri;
        socialEditProfileOptionsFragment.getClass();
        Xa.q.f26161a.getClass();
        PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) Xa.q.f26164d.f16135a.getValue();
        String title = personalSocialProfile != null ? personalSocialProfile.getTitle() : null;
        String str3 = title == null ? "" : title;
        if (personalSocialProfile != null && (attributes = personalSocialProfile.getAttributes()) != null) {
            handle = attributes.getHandle();
        }
        String str4 = handle == null ? "" : handle;
        SocialProfileEditViewModel socialProfileEditViewModel = (SocialProfileEditViewModel) socialEditProfileOptionsFragment.f50043e.getValue();
        String str5 = str2 == null ? str3 : str2;
        boolean z10 = false;
        boolean z11 = personalSocialProfile != null && personalSocialProfile.isPrivate();
        x xVar = x.f36258a;
        if (personalSocialProfile != null && personalSocialProfile.hideListeningTo()) {
            z10 = true;
        }
        socialProfileEditViewModel.saveEditProfile(new p079db.c(str5, str4, z11, xVar, !z10, str3, str4, false, false, false), uri2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        int i10 = 7;
        interfaceC6988n.P(-1767268783);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((SocialProfileEditViewModel) this.f50043e.getValue()).getSaveResult(), interfaceC6988n);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(-337336286);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new X2.i(1);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        T0 t9 = (T0) interfaceC7000t0G.getValue();
        interfaceC6988n.P(-337333873);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G) | interfaceC6988n.C(this) | interfaceC6988n.C(context);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new h(this, context, interfaceC7000t0G, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(t9, (p308oi.p) objA2, interfaceC6988n);
        interfaceC6988n.P(-337319218);
        if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
            Xa.q.f26161a.getClass();
            PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) Xa.q.f26164d.f16135a.getValue();
            String title = personalSocialProfile != null ? personalSocialProfile.getTitle() : null;
            if (title == null) {
                title = "";
            }
            interfaceC6988n.P(-337315417);
            boolean zO2 = interfaceC6988n.O(interfaceC7000t0);
            Object objA3 = interfaceC6988n.A();
            if (zO2 || objA3 == obj) {
                objA3 = new Ck.e0(interfaceC7000t0, 7);
                interfaceC6988n.t(objA3);
            }
            p308oi.a aVar = (p308oi.a) objA3;
            interfaceC6988n.J();
            interfaceC6988n.P(-337313588);
            boolean zC = interfaceC6988n.C(this);
            Object objA4 = interfaceC6988n.A();
            if (zC || objA4 == obj) {
                objA4 = new Y9.i(this, i10);
                interfaceC6988n.t(objA4);
            }
            interfaceC6988n.J();
            C3166i.a(title, aVar, (p308oi.l) objA4, interfaceC6988n, 0);
            interfaceC6988n.J();
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.J();
        O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
        C2298v.f20504a.getClass();
        O0.i iVarH = O0.h(O0.e(iVarE, C2298v.d(0.0f, interfaceC6988n, 48, 1)), 0.0f, f50042h, 1);
        C2057e.k kVar = C2057e.f18731a;
        C2103z c2103zA = C2099x.a(C2057e.g(f50041g), O0.c.a.f14350m, interfaceC6988n, 6);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarH, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        String strS = O1.q.s(interfaceC6988n, R.string.select_image_dialog_name);
        interfaceC6988n.P(235291333);
        boolean zO3 = interfaceC6988n.O(interfaceC7000t0);
        Object objA5 = interfaceC6988n.A();
        if (zO3 || objA5 == obj) {
            objA5 = new p024b0.K(interfaceC7000t0, 1);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        g1(R.drawable.ic_social_edit_pencil, strS, null, (p308oi.a) objA5, interfaceC6988n, 6, 4);
        String strS2 = O1.q.s(interfaceC6988n, R.string.select_image_dialog_file);
        interfaceC6988n.P(235298604);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA6 = interfaceC6988n.A();
        if (zC2 || objA6 == obj) {
            objA6 = new h0(this, 10);
            interfaceC6988n.t(objA6);
        }
        interfaceC6988n.J();
        g1(R.drawable.actionsheet_photo, strS2, null, (p308oi.a) objA6, interfaceC6988n, 6, 4);
        interfaceC6988n.P(235301009);
        if (context.getPackageManager().hasSystemFeature("android.hardware.camera.any")) {
            String strS3 = O1.q.s(interfaceC6988n, R.string.select_image_dialog_camera);
            Float fValueOf = Float.valueOf(1.3f);
            interfaceC6988n.P(235312230);
            boolean zC3 = interfaceC6988n.C(this);
            Object objA7 = interfaceC6988n.A();
            if (zC3 || objA7 == obj) {
                objA7 = new Q9.f(this, 8);
                interfaceC6988n.t(objA7);
            }
            interfaceC6988n.J();
            g1(R.drawable.playlistcollaboration_camera_coverart, strS3, fValueOf, (p308oi.a) objA7, interfaceC6988n, BR.showMoreOptionsButton, 0);
        }
        interfaceC6988n.J();
        String strS4 = O1.q.s(interfaceC6988n, R.string.select_image_dialog_remove);
        interfaceC6988n.P(235320102);
        boolean zC4 = interfaceC6988n.C(this);
        Object objA8 = interfaceC6988n.A();
        if (zC4 || objA8 == obj) {
            objA8 = new C2735t(this, 5);
            interfaceC6988n.t(objA8);
        }
        interfaceC6988n.J();
        g1(R.drawable.ic_swipe_delete, strS4, null, (p308oi.a) objA8, interfaceC6988n, 6, 4);
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public final void g1(int i10, final String str, Float f10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        int i14;
        Float f11;
        Float f12;
        E.a aVar2;
        final Float f13;
        S0 s0A0;
        int i15;
        C6994q c6994qI = interfaceC6988n.i(-1732562292);
        if ((i11 & 6) == 0) {
            i13 = i10;
            i14 = (c6994qI.e(i13) ? 4 : 2) | i11;
        } else {
            i13 = i10;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(str) ? 32 : 16;
        }
        int i16 = i12 & 4;
        if (i16 == 0) {
            if ((i11 & BR.showDescription) == 0) {
                f11 = f10;
                i14 |= c6994qI.O(f11) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if (c6994qI.C(aVar)) {
                    i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i14 |= i15;
            }
            if ((i14 & 1171) == 1170 || !c6994qI.j()) {
                if (i16 != 0) {
                    f12 = null;
                } else {
                    f12 = f11;
                }
                O0.i iVarC = U.c(C2062f1.e(O0.i.a.f14365a, 1.0f), false, null, null, aVar, 15);
                E1 e10 = Rb.n.f17008c;
                O0.i iVarG = O0.g(iVarC, ((p036bc.l) c6994qI.y(e10)).f35822g, H.f50680a);
                O0.e.b bVar = O0.c.a.f14349k;
                C2057e.k kVar = C2057e.f18731a;
                C2047a1 c2047a1A = Y0.a(C2057e.g(((p036bc.l) c6994qI.y(e10)).f35822g), bVar, c6994qI, 48);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                ContextMenuImageKt.a(new X(Integer.valueOf(i13), null, null, null, 0L, H.f50686g, 0.0f, null, f12, false, null, null, null, 1048030), c6994qI, 0);
                C4089b0.a(new C4091c0(null, str, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), 0, 113), c6994qI, 0);
                c6994qI.Y(true);
                f13 = f12;
            } else {
                c6994qI.I();
                f13 = f11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final int i17 = i13;
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.social.fragments.g
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        ((Integer) obj2).getClass();
                        float f14 = SocialEditProfileOptionsFragment.f50041g;
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        this.f50109a.g1(i17, str, f13, aVar, interfaceC6988n2, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= BR.showDescription;
        f11 = f10;
        if ((i11 & 3072) == 0) {
            if (c6994qI.C(aVar)) {
                i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i14 |= i15;
        }
        if ((i14 & 1171) == 1170) {
            if (i16 != 0) {
                f12 = null;
            } else {
                f12 = f11;
            }
            O0.i iVarC3 = U.c(C2062f1.e(O0.i.a.f14365a, 1.0f), false, null, null, aVar, 15);
            E1 e11 = Rb.n.f17008c;
            O0.i iVarG2 = O0.g(iVarC3, ((p036bc.l) c6994qI.y(e11)).f35822g, H.f50680a);
            O0.e.b bVar2 = O0.c.a.f14349k;
            C2057e.k kVar2 = C2057e.f18731a;
            C2047a1 c2047a1A2 = Y0.a(C2057e.g(((p036bc.l) c6994qI.y(e11)).f35822g), bVar2, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarG2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
            ContextMenuImageKt.a(new X(Integer.valueOf(i13), null, null, null, 0L, H.f50686g, 0.0f, null, f12, false, null, null, null, 1048030), c6994qI, 0);
            C4089b0.a(new C4091c0(null, str, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), 0, 113), c6994qI, 0);
            c6994qI.Y(true);
            f13 = f12;
        } else {
            if (i16 != 0) {
                f12 = null;
            } else {
                f12 = f11;
            }
            O0.i iVarC5 = U.c(C2062f1.e(O0.i.a.f14365a, 1.0f), false, null, null, aVar, 15);
            E1 e12 = Rb.n.f17008c;
            O0.i iVarG3 = O0.g(iVarC5, ((p036bc.l) c6994qI.y(e12)).f35822g, H.f50680a);
            O0.e.b bVar3 = O0.c.a.f14349k;
            C2057e.k kVar3 = C2057e.f18731a;
            C2047a1 c2047a1A3 = Y0.a(C2057e.g(((p036bc.l) c6994qI.y(e12)).f35822g), bVar3, c6994qI, 48);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarG3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
            ContextMenuImageKt.a(new X(Integer.valueOf(i13), null, null, null, 0L, H.f50686g, 0.0f, null, f12, false, null, null, null, 1048030), c6994qI, 0);
            C4089b0.a(new C4091c0(null, str, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), 0, 113), c6994qI, 0);
            c6994qI.Y(true);
            f13 = f12;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final int i18 = i13;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.social.fragments.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    float f14 = SocialEditProfileOptionsFragment.f50041g;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    this.f50109a.g1(i18, str, f13, aVar, interfaceC6988n2, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f50044f = C2266q1.a(this, "temp_light_identity_photo.png", null, new k0(this, 5), null, new P(this, 8), 10);
    }
}
