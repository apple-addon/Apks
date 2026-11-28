package p567b9;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import ai.InterfaceC8529f;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.p586ui.modal.C15412a;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19970a;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p388Sa.C5815t;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lb9/Z;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC9873Z extends AbstractC7972f {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f36008c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f36009a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(FamilyViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: b */
    public final C8543t f36010b = C8535l.m11031b(new C5815t(this, 1));

    /* JADX INFO: renamed from: b9.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((AbstractC9873Z) this.receiver).mo14179e1();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.Z$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1", m24904f = "ICloudComposeFragment.kt", m24905l = {49}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f36011a;

        /* JADX INFO: renamed from: b9.Z$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudComposeFragment$onViewCreated$1$1", m24904f = "ICloudComposeFragment.kt", m24905l = {50}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f36013a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC9873Z f36014b;

            /* JADX INFO: renamed from: b9.Z$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26123a implements InterfaceC4866h, InterfaceC19977h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AbstractC9873Z f36015a;

                public C26123a(AbstractC9873Z abstractC9873Z) {
                    this.f36015a = abstractC9873Z;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    AbstractC12039a abstractC12039a = (AbstractC12039a) obj;
                    int i10 = AbstractC9873Z.f36008c;
                    AbstractC9873Z abstractC9873Z = this.f36015a;
                    Objects.toString(abstractC12039a);
                    if ((abstractC12039a instanceof AbstractC12039a.h) || (abstractC12039a instanceof AbstractC12039a.a)) {
                        abstractC9873Z.mo14177v1(abstractC12039a);
                    } else {
                        abstractC9873Z.mo14176u1(abstractC12039a);
                    }
                    Unit unit = Unit.f64582a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    return unit;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC4866h) && (obj instanceof InterfaceC19977h)) {
                        return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.InterfaceC19977h
                public final InterfaceC8529f<?> getFunctionDelegate() {
                    return new C19970a(2, this.f36015a, AbstractC9873Z.class, "routeICloudError", "routeICloudError(Lcom/apple/android/music/common/viewmodel/FamilyUIError;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC9873Z abstractC9873Z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f36014b = abstractC9873Z;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f36014b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f36013a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC9873Z abstractC9873Z = this.f36014b;
                    InterfaceC4864g<AbstractC12039a> icloudUIError = abstractC9873Z.m14175t1().getIcloudUIError();
                    C26123a c26123a = new C26123a(abstractC9873Z);
                    this.f36013a = 1;
                    if (icloudUIError.collect(c26123a, this) == enumC18475a) {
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

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC9873Z.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f36011a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9873Z abstractC9873Z = AbstractC9873Z.this;
                InterfaceC9131C viewLifecycleOwner = abstractC9873Z.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(abstractC9873Z, null);
                this.f36011a = 1;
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

    /* JADX INFO: renamed from: b9.Z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return AbstractC9873Z.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: b9.Z$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return AbstractC9873Z.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: b9.Z$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = AbstractC9873Z.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1647421151);
        mo14174s1(interfaceC25604n, i10 & 14);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        dismissAlertDialog();
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new b(null), 3);
    }

    /* JADX INFO: renamed from: s1 */
    public abstract void mo14174s1(InterfaceC25604n interfaceC25604n, int i10);

    /* JADX INFO: renamed from: t1 */
    public final FamilyViewModel m14175t1() {
        return (FamilyViewModel) this.f36009a.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        error.toString();
        if (!(error instanceof AbstractC12039a.g)) {
            C19965G.f64588a.mo26494b(error.getClass()).mo26515i();
        } else {
            AbstractC12039a.g gVar = (AbstractC12039a.g) error;
            m14178w1(gVar.f43348a, gVar.f43349b, new a(0, this, AbstractC9873Z.class, "onErrorDialogDismissed", "onErrorDialogDismissed()V", 0));
        }
    }

    /* JADX INFO: renamed from: v1 */
    public void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        error.toString();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m14178w1(String str, String str2, InterfaceC21222a<Unit> interfaceC21222a) {
        showAlertDialog(new C15412a(str, str2, new C9872Y(this, interfaceC21222a, 0)));
    }
}
