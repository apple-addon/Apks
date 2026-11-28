package p033b9;

import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Sa.C2145t;
import Yb.f;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.P;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.ui.modal.C4086a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5257a;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.InterfaceC5264h;
import kotlin.jvm.internal.n;
import p020ai.InterfaceC2826f;
import p020ai.l;
import p020ai.r;
import p020ai.t;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/Z;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Z extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35461c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f35462a = a0.a(this, G.f62970a.b(FamilyViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f35463b = l.b(new C2145t(this, 1));

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((Z) this.receiver).e1();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1", f = "ICloudComposeFragment.kt", l = {49}, m = "invokeSuspend")
    public static final class b extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35464a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1$1", f = "ICloudComposeFragment.kt", l = {50}, m = "invokeSuspend")
        public static final class a extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f35466a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Z f35467b;

            /* JADX INFO: renamed from: b9.Z$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0422a implements InterfaceC1833h, InterfaceC5264h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Z f35468a;

                public C0422a(Z z10) {
                    this.f35468a = z10;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    com.apple.android.music.common.viewmodel.a aVar = (com.apple.android.music.common.viewmodel.a) obj;
                    int i10 = Z.f35461c;
                    Z z10 = this.f35468a;
                    Objects.toString(aVar);
                    if ((aVar instanceof com.apple.android.music.common.viewmodel.a.h) || (aVar instanceof com.apple.android.music.common.viewmodel.a.C0508a)) {
                        z10.v1(aVar);
                    } else {
                        z10.u1(aVar);
                    }
                    Unit unit = Unit.f62964a;
                    p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
                    return unit;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC1833h) && (obj instanceof InterfaceC5264h)) {
                        return kotlin.jvm.internal.l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.InterfaceC5264h
                public final InterfaceC2826f<?> getFunctionDelegate() {
                    return new C5257a(2, this.f35468a, Z.class, "routeICloudError", "routeICloudError(Lcom/apple/android/music/common/viewmodel/FamilyUIError;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Z z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f35467b = z10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f35467b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f35466a;
                if (i10 == 0) {
                    r.b(obj);
                    Z z10 = this.f35467b;
                    InterfaceC1832g<com.apple.android.music.common.viewmodel.a> icloudUIError = z10.t1().getIcloudUIError();
                    C0422a c0422a = new C0422a(z10);
                    this.f35466a = 1;
                    if (icloudUIError.collect(c0422a, this) == aVar) {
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

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Z.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f35464a;
            if (i10 == 0) {
                r.b(obj);
                Z z10 = Z.this;
                C viewLifecycleOwner = z10.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                a aVar2 = new a(z10, null);
                this.f35464a = 1;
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
    public static final class c extends n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return Z.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return Z.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = Z.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1647421151);
        s1(interfaceC6988n, i10 & 14);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        dismissAlertDialog();
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new b(null), 3);
    }

    public abstract void s1(InterfaceC6988n interfaceC6988n, int i10);

    public final FamilyViewModel t1() {
        return (FamilyViewModel) this.f35462a.getValue();
    }

    public void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        error.toString();
        if (!(error instanceof com.apple.android.music.common.viewmodel.a.g)) {
            G.f62970a.b(error.getClass()).i();
        } else {
            com.apple.android.music.common.viewmodel.a.g gVar = (com.apple.android.music.common.viewmodel.a.g) error;
            w1(gVar.f42152a, gVar.f42153b, new a(0, this, Z.class, "onErrorDialogDismissed", "onErrorDialogDismissed()V", 0));
        }
    }

    public void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        error.toString();
    }

    public final void w1(String str, String str2, p308oi.a<Unit> aVar) {
        showAlertDialog(new C4086a(str, str2, new Y(this, aVar, 0)));
    }
}
