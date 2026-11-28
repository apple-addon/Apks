package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import android.app.Application;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", PersonalSocialProfile.Attribute.IS_PRIVATE, PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, "isContactsCheckAllowed", "", "commitPrivacyAndOnboard", "(ZZZ)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_updateResult", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "updateJob", "LNj/r0;", "LNj/D;", "updateErrorHandler", "LNj/D;", "Landroidx/lifecycle/H;", "getUpdateResult", "()Landroidx/lifecycle/H;", "updateResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfilePrivacySetupViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<T0<Unit>> _updateResult;
    private final D updateErrorHandler;
    private InterfaceC1721r0 updateJob;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$commitPrivacyAndOnboard$1", f = "SocialProfilePrivacySetupViewModel.kt", l = {69, 87, 105, 107}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50424b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f50426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50427e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f50428f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, boolean z11, boolean z12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f50426d = z10;
            this.f50427e = z11;
            this.f50428f = z12;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = SocialProfilePrivacySetupViewModel.this.new a(this.f50426d, this.f50427e, this.f50428f, continuation);
            aVar.f50424b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:31:0x00fa A[PHI: r13
          0x00fa: PHI (r13v18 java.lang.Object) = (r13v15 java.lang.Object), (r13v0 java.lang.Object) binds: [B:29:0x00f7, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0107, code lost:
        
            if (r13.b(true, r12) == r0) goto L33;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfilePrivacySetupViewModel f50429a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(SocialProfilePrivacySetupViewModel socialProfilePrivacySetupViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50429a = socialProfilePrivacySetupViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            c cVar = c.f50430a;
            SocialProfilePrivacySetupViewModel socialProfilePrivacySetupViewModel = this.f50429a;
            C0984b.i(socialProfilePrivacySetupViewModel, cVar);
            socialProfilePrivacySetupViewModel._updateResult.postValue(new T0(socialProfilePrivacySetupViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f50430a = new c();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating privacy preferences: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfilePrivacySetupViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this._updateResult = new MutableLiveData<>();
        this.updateErrorHandler = new b(this);
    }

    public final void commitPrivacyAndOnboard(boolean isPrivate, boolean isDiscoverableByContact, boolean isContactsCheckAllowed) {
        InterfaceC1721r0 interfaceC1721r0 = this.updateJob;
        if (interfaceC1721r0 == null || !interfaceC1721r0.isActive()) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            this.updateJob = C1699g.c(aVarA, Xj.b.f26480b.plus(this.updateErrorHandler), null, new a(isPrivate, isDiscoverableByContact, isContactsCheckAllowed, null), 2);
        }
    }

    public final H<T0<Unit>> getUpdateResult() {
        return this._updateResult;
    }
}
