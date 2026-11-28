package com.apple.android.music.icloud2.fragment;

import E1.M;
import Nj.C1699g;
import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p033b9.AbstractC3109x;
import p042bi.v;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationICloudTermsFragment;", "Lb9/x;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationICloudTermsFragment extends AbstractC3109x {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$requestTermsOfService$1", f = "ChildAccountCreationICloudTermsFragment.kt", l = {24}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43326a;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$requestTermsOfService$1$1", f = "ChildAccountCreationICloudTermsFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0517a extends p150gi.i implements q<InterfaceC1833h<? super ICloudTermsConditionsResponse>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ChildAccountCreationICloudTermsFragment f43328a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0517a(ChildAccountCreationICloudTermsFragment childAccountCreationICloudTermsFragment, Continuation<? super C0517a> continuation) {
                super(3, continuation);
                this.f43328a = childAccountCreationICloudTermsFragment;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super ICloudTermsConditionsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
                return new C0517a(this.f43328a, continuation).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                this.f43328a.f35580h.setValue(Boolean.FALSE);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ChildAccountCreationICloudTermsFragment f43329a;

            public b(ChildAccountCreationICloudTermsFragment childAccountCreationICloudTermsFragment) {
                this.f43329a = childAccountCreationICloudTermsFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                List<ICloudTermsConditions> tosObjects;
                ICloudTermsConditions iCloudTermsConditions;
                ICloudTermsConditionsResponse iCloudTermsConditionsResponse = (ICloudTermsConditionsResponse) obj;
                String content = (iCloudTermsConditionsResponse == null || (tosObjects = iCloudTermsConditionsResponse.getTosObjects()) == null || (iCloudTermsConditions = (ICloudTermsConditions) v.d0(tosObjects)) == null) ? null : iCloudTermsConditions.getContent();
                ChildAccountCreationICloudTermsFragment childAccountCreationICloudTermsFragment = this.f43329a;
                childAccountCreationICloudTermsFragment.f35577e.setValue(content);
                childAccountCreationICloudTermsFragment.f35578f.setValue(iCloudTermsConditionsResponse != null ? iCloudTermsConditionsResponse.getAcceptDialogString() : null);
                childAccountCreationICloudTermsFragment.f35579g.setValue(iCloudTermsConditionsResponse != null ? iCloudTermsConditionsResponse.getVersions() : null);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAccountCreationICloudTermsFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43326a;
            if (i10 == 0) {
                r.b(obj);
                ChildAccountCreationICloudTermsFragment childAccountCreationICloudTermsFragment = ChildAccountCreationICloudTermsFragment.this;
                C1846v c1846v = new C1846v(childAccountCreationICloudTermsFragment.t1().getCreateChildTermsAndConditions(childAccountCreationICloudTermsFragment.B1(), null), new C0517a(childAccountCreationICloudTermsFragment, null));
                b bVar = new b(childAccountCreationICloudTermsFragment);
                this.f43326a = 1;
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

    @Override // p033b9.AbstractC3109x
    public final void C1() {
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.AbstractC3109x
    public final void z1() {
        ChildAccount childAccountY1 = y1();
        if (childAccountY1 != null) {
            childAccountY1.tosVersion = (String) this.f35579g.getValue();
        }
        M9.p.p(M.g(this), R.id.family_child_account_itunes_terms_fragment, null, null, null, 14);
    }
}
