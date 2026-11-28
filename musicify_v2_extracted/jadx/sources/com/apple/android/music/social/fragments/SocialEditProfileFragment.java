package com.apple.android.music.social.fragments;

import Ck.H;
import N5.B;
import Sa.C2141o;
import Sa.C2142p;
import Sb.C2266q1;
import Sb.C2279s1;
import Sb.G2;
import android.content.Context;
import android.content.DialogInterface;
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
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import com.apple.android.music.ui.modal.C4116p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p057cb.C3153b0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0016\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0016\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/a;", "uiState", "Lcom/apple/android/music/common/T0;", "", "saveResult", "deleteResult", "Landroid/net/Uri;", "croppedImageUri", "", "showDeletedDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialEditProfileFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2279s1 f50033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50034g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SocialEditProfileFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50036a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50036a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50037a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50037a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50037a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50038a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50038a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50038a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50040b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50040b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50040b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SocialEditProfileFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialEditProfileFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50032e = a0.a(this, G.f62970a.b(SocialProfileEditViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        boolean z10;
        interfaceC6988n.P(826317159);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(g1().getEditUiState(), com.apple.android.music.social.viewmodel.a.b.f50508a, interfaceC6988n, 48);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(g1().getSaveResult(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(g1().getDeleteResult(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G3 = com.apple.android.music.library3.librarypin.j.g(g1().getPickedImageUri(), interfaceC6988n);
        interfaceC6988n.P(1941322379);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        T0 t9 = (T0) interfaceC7000t0G.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        U0 u10 = U0.LOADING;
        if (u9 == u10) {
            z10 = true;
        } else {
            T0 t10 = (T0) interfaceC7000t0G2.getValue();
            if ((t10 != null ? t10.f40702a : null) == u10) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(1941328776);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new com.apple.android.music.social.fragments.c(this, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA2, interfaceC6988n);
        T0 t11 = (T0) interfaceC7000t0G.getValue();
        interfaceC6988n.P(1941331737);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G) | interfaceC6988n.C(this) | interfaceC6988n.C(context);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == obj) {
            objA3 = new com.apple.android.music.social.fragments.d(this, context, interfaceC7000t0G, null);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        V.g(t11, (p308oi.p) objA3, interfaceC6988n);
        T0 t12 = (T0) interfaceC7000t0G2.getValue();
        interfaceC6988n.P(1941358641);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t0G2) | interfaceC6988n.C(context);
        Object objA4 = interfaceC6988n.A();
        if (zO2 || objA4 == obj) {
            objA4 = new com.apple.android.music.social.fragments.e(context, null, interfaceC7000t0G2, interfaceC7000t0);
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        V.g(t12, (p308oi.p) objA4, interfaceC6988n);
        com.apple.android.music.social.viewmodel.a aVar = (com.apple.android.music.social.viewmodel.a) interfaceC7000t0F.getValue();
        Uri uri = (Uri) interfaceC7000t0G3.getValue();
        T0 t13 = (T0) interfaceC7000t0G.getValue();
        Object obj2 = t13 != null ? t13.f40704c : null;
        p079db.f fVar = obj2 instanceof p079db.f ? (p079db.f) obj2 : null;
        String str = fVar != null ? fVar.f56714b : null;
        interfaceC6988n.P(1941378230);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA5 = interfaceC6988n.A();
        if (zC2 || objA5 == obj) {
            objA5 = new C2142p(this, 5);
            interfaceC6988n.t(objA5);
        }
        p308oi.a aVar2 = (p308oi.a) objA5;
        interfaceC6988n.J();
        interfaceC6988n.P(1941379432);
        boolean zC3 = interfaceC6988n.C(this);
        Object objA6 = interfaceC6988n.A();
        if (zC3 || objA6 == obj) {
            objA6 = new Ck.V(this, 4);
            interfaceC6988n.t(objA6);
        }
        p308oi.a aVar3 = (p308oi.a) objA6;
        interfaceC6988n.J();
        interfaceC6988n.P(1941381366);
        boolean zC4 = interfaceC6988n.C(this);
        Object objA7 = interfaceC6988n.A();
        if (zC4 || objA7 == obj) {
            objA7 = new Sa.r(this, 4);
            interfaceC6988n.t(objA7);
        }
        p308oi.a aVar4 = (p308oi.a) objA7;
        interfaceC6988n.J();
        interfaceC6988n.P(1941383563);
        boolean zC5 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0G3);
        Object objA8 = interfaceC6988n.A();
        if (zC5 || objA8 == obj) {
            objA8 = new Y9.g(this, 5, interfaceC7000t0G3);
            interfaceC6988n.t(objA8);
        }
        p308oi.l lVar = (p308oi.l) objA8;
        interfaceC6988n.J();
        interfaceC6988n.P(1941386438);
        boolean zC6 = interfaceC6988n.C(this);
        Object objA9 = interfaceC6988n.A();
        if (zC6 || objA9 == obj) {
            objA9 = new B(this, 7);
            interfaceC6988n.t(objA9);
        }
        interfaceC6988n.J();
        C3153b0.i(aVar, z10, uri, str, aVar2, aVar3, aVar4, lVar, (p308oi.a) objA9, interfaceC6988n, 0);
        if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
            interfaceC6988n.P(1941389935);
            boolean zC7 = interfaceC6988n.C(this);
            Object objA10 = interfaceC6988n.A();
            if (zC7 || objA10 == obj) {
                objA10 = new G2(this, 2, interfaceC7000t0);
                interfaceC6988n.t(objA10);
            }
            p308oi.a aVar5 = (p308oi.a) objA10;
            interfaceC6988n.J();
            C4116p.a(aVar5, H0.i.c(1759023770, true, new f(0, aVar5), interfaceC6988n), null, null, com.apple.android.music.social.fragments.a.f50092a, com.apple.android.music.social.fragments.a.f50093b, interfaceC6988n, 221232, 12);
        }
        interfaceC6988n.J();
    }

    public final SocialProfileEditViewModel g1() {
        return (SocialProfileEditViewModel) this.f50032e.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f50033f = C2266q1.a(this, "temp_photo_upload.png", null, new H(this, 6), null, new C2141o(this, 9), 10);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        p221k8.V.d(p352r2.c.a(new Pair("social_edit_profile_deleted", Boolean.valueOf(this.f50034g))), this, "social_edit_profile_result");
        super.onDismiss(dialog);
    }
}
