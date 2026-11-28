package com.apple.android.music.icloud2.fragment;

import E1.M;
import Nj.C1699g;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions;
import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p033b9.AbstractC3109x;
import p042bi.v;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;", "Lb9/x;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationParentalDisclosureFragment extends AbstractC3109x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Long f43338k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$requestTermsOfService$1", f = "ChildAccountCreationParentalDisclosureFragment.kt", l = {23}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43339a;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0519a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ChildAccountCreationParentalDisclosureFragment f43341a;

            public C0519a(ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment) {
                this.f43341a = childAccountCreationParentalDisclosureFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                List<ICloudTermsConditions> tosObjects;
                ICloudTermsConditions iCloudTermsConditions;
                List<ICloudTermsConditions> tosObjects2;
                ICloudTermsConditions iCloudTermsConditions2;
                ParentConsentTermsConditionsResponse parentConsentTermsConditionsResponse = (ParentConsentTermsConditionsResponse) obj;
                Boolean bool = Boolean.FALSE;
                ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment = this.f43341a;
                childAccountCreationParentalDisclosureFragment.f35580h.setValue(bool);
                childAccountCreationParentalDisclosureFragment.f35577e.setValue((parentConsentTermsConditionsResponse == null || (tosObjects2 = parentConsentTermsConditionsResponse.getTosObjects()) == null || (iCloudTermsConditions2 = (ICloudTermsConditions) v.d0(tosObjects2)) == null) ? null : iCloudTermsConditions2.getContent());
                childAccountCreationParentalDisclosureFragment.f43338k = (parentConsentTermsConditionsResponse == null || (tosObjects = parentConsentTermsConditionsResponse.getTosObjects()) == null || (iCloudTermsConditions = (ICloudTermsConditions) v.d0(tosObjects)) == null) ? null : iCloudTermsConditions.getVersion();
                childAccountCreationParentalDisclosureFragment.f35579g.setValue(parentConsentTermsConditionsResponse != null ? parentConsentTermsConditionsResponse.getVersions() : null);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAccountCreationParentalDisclosureFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43339a;
            if (i10 == 0) {
                r.b(obj);
                ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment = ChildAccountCreationParentalDisclosureFragment.this;
                InterfaceC1832g<ParentConsentTermsConditionsResponse> parentalDisclosure = childAccountCreationParentalDisclosureFragment.t1().getParentalDisclosure(childAccountCreationParentalDisclosureFragment.B1());
                C0519a c0519a = new C0519a(childAccountCreationParentalDisclosureFragment);
                this.f43339a = 1;
                if (parentalDisclosure.collect(c0519a, this) == aVar) {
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
    public final int A1() {
        return R.string.parental_privacy_disclosure_title;
    }

    @Override // p033b9.AbstractC3109x
    public final void C1() {
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(null), 3);
    }

    @Override // p033b9.AbstractC3109x
    public final void z1() {
        ChildAccount childAccountY1 = y1();
        if (childAccountY1 != null) {
            childAccountY1.parentalConsentTermsVersion = this.f43338k;
        }
        M9.p.p(M.g(this), R.id.family_child_account_name_fragment, null, null, null, 14);
    }
}
