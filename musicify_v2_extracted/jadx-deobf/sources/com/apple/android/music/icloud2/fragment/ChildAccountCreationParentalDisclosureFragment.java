package com.apple.android.music.icloud2.fragment;

import ai.C8541r;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions;
import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p567b9.AbstractC9903x;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;", "Lb9/x;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationParentalDisclosureFragment extends AbstractC9903x {

    /* JADX INFO: renamed from: k */
    public Long f44556k;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$requestTermsOfService$1", m24904f = "ChildAccountCreationParentalDisclosureFragment.kt", m24905l = {23}, m24906m = "invokeSuspend")
    public static final class C12465a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44557a;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChildAccountCreationParentalDisclosureFragment f44559a;

            public a(ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment) {
                this.f44559a = childAccountCreationParentalDisclosureFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                List<ICloudTermsConditions> tosObjects;
                ICloudTermsConditions iCloudTermsConditions;
                List<ICloudTermsConditions> tosObjects2;
                ICloudTermsConditions iCloudTermsConditions2;
                ParentConsentTermsConditionsResponse parentConsentTermsConditionsResponse = (ParentConsentTermsConditionsResponse) obj;
                Boolean bool = Boolean.FALSE;
                ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment = this.f44559a;
                childAccountCreationParentalDisclosureFragment.f36127h.setValue(bool);
                childAccountCreationParentalDisclosureFragment.f36124e.setValue((parentConsentTermsConditionsResponse == null || (tosObjects2 = parentConsentTermsConditionsResponse.getTosObjects()) == null || (iCloudTermsConditions2 = (ICloudTermsConditions) C10083v.m14448d0(tosObjects2)) == null) ? null : iCloudTermsConditions2.getContent());
                childAccountCreationParentalDisclosureFragment.f44556k = (parentConsentTermsConditionsResponse == null || (tosObjects = parentConsentTermsConditionsResponse.getTosObjects()) == null || (iCloudTermsConditions = (ICloudTermsConditions) C10083v.m14448d0(tosObjects)) == null) ? null : iCloudTermsConditions.getVersion();
                childAccountCreationParentalDisclosureFragment.f36126g.setValue(parentConsentTermsConditionsResponse != null ? parentConsentTermsConditionsResponse.getVersions() : null);
                return Unit.f64582a;
            }
        }

        public C12465a(Continuation<? super C12465a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAccountCreationParentalDisclosureFragment.this.new C12465a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12465a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44557a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ChildAccountCreationParentalDisclosureFragment childAccountCreationParentalDisclosureFragment = ChildAccountCreationParentalDisclosureFragment.this;
                InterfaceC4864g<ParentConsentTermsConditionsResponse> parentalDisclosure = childAccountCreationParentalDisclosureFragment.m14175t1().getParentalDisclosure(childAccountCreationParentalDisclosureFragment.m14185B1());
                a aVar = new a(childAccountCreationParentalDisclosureFragment);
                this.f44557a = 1;
                if (parentalDisclosure.collect(aVar, this) == enumC18475a) {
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

    @Override // p567b9.AbstractC9903x
    /* JADX INFO: renamed from: A1 */
    public final int mo14184A1() {
        return R.string.parental_privacy_disclosure_title;
    }

    @Override // p567b9.AbstractC9903x
    /* JADX INFO: renamed from: C1 */
    public final void mo14186C1() {
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12465a(null), 3);
    }

    @Override // p567b9.AbstractC9903x
    /* JADX INFO: renamed from: z1 */
    public final void mo14187z1() {
        ChildAccount childAccountM14181y1 = m14181y1();
        if (childAccountM14181y1 != null) {
            childAccountM14181y1.parentalConsentTermsVersion = this.f44556k;
        }
        C3671p.m5699p(C0953M.m1666g(this), R.id.family_child_account_name_fragment, null, null, null, 14);
    }
}
