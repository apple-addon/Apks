package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.connect.BaseResponse;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p067D1.C0767v;
import p134G4.C1505A;
import p264Mb.C3693p;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", PersonalSocialProfile.Attribute.IS_PRIVATE, PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, "isContactsCheckAllowed", "", "commitPrivacyAndOnboard", "(ZZZ)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_updateResult", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "updateJob", "LNj/r0;", "LNj/D;", "updateErrorHandler", "LNj/D;", "Landroidx/lifecycle/H;", "getUpdateResult", "()Landroidx/lifecycle/H;", "updateResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfilePrivacySetupViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<C11590T0<Unit>> _updateResult;
    private final InterfaceC4046D updateErrorHandler;
    private InterfaceC4124r0 updateJob;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$commitPrivacyAndOnboard$1", m24904f = "SocialProfilePrivacySetupViewModel.kt", m24905l = {69, 87, 105, 107}, m24906m = "invokeSuspend")
    public static final class C15269a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51794a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51795b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f51797d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f51798e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f51799f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15269a(boolean z10, boolean z11, boolean z12, Continuation<? super C15269a> continuation) {
            super(2, continuation);
            this.f51797d = z10;
            this.f51798e = z11;
            this.f51799f = z12;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15269a c15269a = SocialProfilePrivacySetupViewModel.this.new C15269a(this.f51797d, this.f51798e, this.f51799f, continuation);
            c15269a.f51795b = obj;
            return c15269a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15269a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:31:0x00fa A[PHI: r13
          0x00fa: PHI (r13v18 java.lang.Object) = (r13v15 java.lang.Object), (r13v0 java.lang.Object) binds: [B:29:0x00f7, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0107, code lost:
        
            if (r13.m10246b(true, r12) == r0) goto L33;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            BaseResponse baseResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51794a;
            SocialProfilePrivacySetupViewModel socialProfilePrivacySetupViewModel = SocialProfilePrivacySetupViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19981l.m26525g((InterfaceC4052G) this.f51795b, "<this>");
                socialProfilePrivacySetupViewModel._updateResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                C7768q c7768q = C7768q.f26510a;
                Map mapM14324s = C10056H.m14324s(new Pair(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(this.f51797d)), new Pair(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, Boolean.valueOf(this.f51798e)), new Pair(PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, Boolean.valueOf(this.f51799f)));
                this.f51794a = 1;
                c7768q.getClass();
                obj = C7768q.m10245d(mapM14324s, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    baseResponse = (BaseResponse) obj;
                    if (!C19981l.m26521c(baseResponse.getStatus(), com.apple.android.music.model.BaseResponse.SUCCESS)) {
                        socialProfilePrivacySetupViewModel._updateResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new Exception(C1505A.m2595b(baseResponse.getStatus(), "Social onboard failed with status: "))));
                        return Unit.f64582a;
                    }
                    C0767v.m1394e();
                    long jDsid = C0767v.m1394e().m26791a().dsid();
                    this.f51794a = 3;
                    obj = C25789q.m32202a(jDsid, this);
                    if (obj != enumC18475a) {
                        C7768q.m10244a((UserProfile) obj);
                        C7768q c7768q2 = C7768q.f26510a;
                        this.f51794a = 4;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    C8541r.m11034b(obj);
                    C7768q.m10244a((UserProfile) obj);
                    C7768q c7768q3 = C7768q.f26510a;
                    this.f51794a = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            }
            MutableLiveData mutableLiveData = socialProfilePrivacySetupViewModel._updateResult;
            EnumC11592U0 enumC11592U0 = EnumC11592U0.SUCCESS;
            Unit unit = Unit.f64582a;
            mutableLiveData.postValue(new C11590T0(enumC11592U0, unit, null));
            return unit;
            if (!((Boolean) obj).booleanValue()) {
                socialProfilePrivacySetupViewModel._updateResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("updateSocialProfile was rejected")));
                return Unit.f64582a;
            }
            C0767v.m1394e();
            this.f51794a = 2;
            obj = C3693p.m5713j(this);
            if (obj != enumC18475a) {
                baseResponse = (BaseResponse) obj;
                if (!C19981l.m26521c(baseResponse.getStatus(), com.apple.android.music.model.BaseResponse.SUCCESS)) {
                    socialProfilePrivacySetupViewModel._updateResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new Exception(C1505A.m2595b(baseResponse.getStatus(), "Social onboard failed with status: "))));
                    return Unit.f64582a;
                }
                C0767v.m1394e();
                long jDsid2 = C0767v.m1394e().m26791a().dsid();
                this.f51794a = 3;
                obj = C25789q.m32202a(jDsid2, this);
                if (obj != enumC18475a) {
                    C7768q.m10244a((UserProfile) obj);
                    C7768q c7768q4 = C7768q.f26510a;
                    this.f51794a = 4;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15270b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfilePrivacySetupViewModel f51800a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15270b(SocialProfilePrivacySetupViewModel socialProfilePrivacySetupViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51800a = socialProfilePrivacySetupViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15271c c15271c = C15271c.f51801a;
            SocialProfilePrivacySetupViewModel socialProfilePrivacySetupViewModel = this.f51800a;
            C0514b.m950i(socialProfilePrivacySetupViewModel, c15271c);
            socialProfilePrivacySetupViewModel._updateResult.postValue(new C11590T0(socialProfilePrivacySetupViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15271c implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15271c f51801a = new C15271c();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating privacy preferences: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfilePrivacySetupViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this._updateResult = new MutableLiveData<>();
        this.updateErrorHandler = new C15270b(this);
    }

    public final void commitPrivacyAndOnboard(boolean isPrivate, boolean isDiscoverableByContact, boolean isContactsCheckAllowed) {
        InterfaceC4124r0 interfaceC4124r0 = this.updateJob;
        if (interfaceC4124r0 == null || !interfaceC4124r0.isActive()) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            this.updateJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.updateErrorHandler), null, new C15269a(isPrivate, isDiscoverableByContact, isContactsCheckAllowed, null), 2);
        }
    }

    public final AbstractC9138H<C11590T0<Unit>> getUpdateResult() {
        return this._updateResult;
    }
}
