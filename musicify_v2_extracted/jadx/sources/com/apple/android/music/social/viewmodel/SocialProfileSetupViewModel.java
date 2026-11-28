package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O4.z;
import Sa.K;
import Xa.q;
import Xa.x;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "createProfile", "", "name", "", PersonalSocialProfile.Attribute.HANDLE, "originalName", "originalHandle", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileSetupViewModel extends ProfileEditViewModel {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$createProfile$1", f = "SocialProfileSetupViewModel.kt", l = {34, 38}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LinkedHashMap f50445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50447c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f50449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f50450f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f50449e = str;
            this.f50450f = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = SocialProfileSetupViewModel.this.new a(this.f50449e, this.f50450f, continuation);
            aVar.f50447c = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0074 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[Catch: Exception -> 0x00d1, TryCatch #2 {Exception -> 0x00d1, blocks: (B:7:0x0014, B:37:0x00a3, B:39:0x00a7, B:41:0x00ad, B:46:0x00ba, B:47:0x00be), top: B:56:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[ADDED_TO_REGION] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            G g10;
            G g11;
            LinkedHashMap linkedHashMap;
            Object objUploadImageToServer;
            Object objF;
            UserProfileImage userProfileImage;
            String token;
            MediaApiResponse mediaApiResponse;
            Error error;
            Error[] errors;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50446b;
            SocialProfileSetupViewModel socialProfileSetupViewModel = SocialProfileSetupViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    linkedHashMap = this.f50445a;
                    G g12 = (G) this.f50447c;
                    try {
                        r.b(obj);
                        objUploadImageToServer = obj;
                        g10 = g12;
                        userProfileImage = (UserProfileImage) objUploadImageToServer;
                        if (userProfileImage == null) {
                            socialProfileSetupViewModel.setLoading(false);
                            return Unit.f62964a;
                        }
                        token = userProfileImage.getToken();
                        if (token != null) {
                            linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
                        }
                        q qVar = q.f26161a;
                        this.f50447c = g10;
                        this.f50445a = null;
                        this.f50446b = 2;
                        qVar.getClass();
                        Xj.c cVar = Y.f13596a;
                        objF = C1699g.f(Xj.b.f26480b, new x(linkedHashMap, null), this);
                        if (objF != aVar) {
                            G g13 = g10;
                            obj = objF;
                            g11 = g13;
                            mediaApiResponse = (MediaApiResponse) obj;
                            if (mediaApiResponse != null) {
                                error = null;
                            } else {
                                error = null;
                            }
                            if (mediaApiResponse != null) {
                                socialProfileSetupViewModel.postSuccessResult(null);
                            }
                            C0984b.i(g11, new z(error, 6));
                            socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                            return Unit.f62964a;
                        }
                        return aVar;
                    } catch (Exception unused) {
                        g11 = g12;
                        C0984b.i(g11, new K(2));
                        socialProfileSetupViewModel.setLoading(false);
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g11 = (G) this.f50447c;
                    try {
                        r.b(obj);
                        mediaApiResponse = (MediaApiResponse) obj;
                        if (mediaApiResponse != null || (errors = mediaApiResponse.getErrors()) == null) {
                            error = null;
                        } else {
                            error = (Error) n.S(errors);
                        }
                        if (mediaApiResponse != null && error == null) {
                            socialProfileSetupViewModel.postSuccessResult(null);
                        }
                        C0984b.i(g11, new z(error, 6));
                        socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                        return Unit.f62964a;
                    } catch (Exception unused2) {
                        C0984b.i(g11, new K(2));
                        socialProfileSetupViewModel.setLoading(false);
                    }
                }
                C0984b.i(g11, new K(2));
                socialProfileSetupViewModel.setLoading(false);
            } else {
                r.b(obj);
                g10 = (G) this.f50447c;
                socialProfileSetupViewModel.postLoadingState();
                try {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("name", this.f50449e);
                    linkedHashMap.put(PersonalSocialProfile.Attribute.HANDLE, this.f50450f);
                    if (socialProfileSetupViewModel.shouldUploadProfileImage()) {
                        byte[] imageData = socialProfileSetupViewModel.readImageData();
                        if (imageData == null) {
                            socialProfileSetupViewModel.setLoading(false);
                            return Unit.f62964a;
                        }
                        this.f50447c = g10;
                        this.f50445a = linkedHashMap;
                        this.f50446b = 1;
                        objUploadImageToServer = socialProfileSetupViewModel.uploadImageToServer(imageData, this);
                        if (objUploadImageToServer != aVar) {
                            userProfileImage = (UserProfileImage) objUploadImageToServer;
                            if (userProfileImage == null) {
                                socialProfileSetupViewModel.setLoading(false);
                                return Unit.f62964a;
                            }
                            token = userProfileImage.getToken();
                            if (token != null) {
                                linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
                            }
                            q qVar2 = q.f26161a;
                            this.f50447c = g10;
                            this.f50445a = null;
                            this.f50446b = 2;
                            qVar2.getClass();
                            Xj.c cVar2 = Y.f13596a;
                            objF = C1699g.f(Xj.b.f26480b, new x(linkedHashMap, null), this);
                            if (objF != aVar) {
                                G g14 = g10;
                                obj = objF;
                                g11 = g14;
                                mediaApiResponse = (MediaApiResponse) obj;
                                if (mediaApiResponse != null) {
                                    error = null;
                                } else {
                                    error = null;
                                }
                                if (mediaApiResponse != null) {
                                    socialProfileSetupViewModel.postSuccessResult(null);
                                }
                                C0984b.i(g11, new z(error, 6));
                                socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                                return Unit.f62964a;
                            }
                        }
                    } else {
                        q qVar3 = q.f26161a;
                        this.f50447c = g10;
                        this.f50445a = null;
                        this.f50446b = 2;
                        qVar3.getClass();
                        Xj.c cVar3 = Y.f13596a;
                        objF = C1699g.f(Xj.b.f26480b, new x(linkedHashMap, null), this);
                        if (objF != aVar) {
                            G g15 = g10;
                            obj = objF;
                            g11 = g15;
                            mediaApiResponse = (MediaApiResponse) obj;
                            if (mediaApiResponse != null) {
                                error = null;
                            } else {
                                error = null;
                            }
                            if (mediaApiResponse != null) {
                                socialProfileSetupViewModel.postSuccessResult(null);
                            }
                            C0984b.i(g11, new z(error, 6));
                            socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                            return Unit.f62964a;
                        }
                    }
                    return aVar;
                } catch (Exception unused3) {
                    g11 = g10;
                    C0984b.i(g11, new K(2));
                    socialProfileSetupViewModel.setLoading(false);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileSetupViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
    }

    public final void createProfile(String name, String handle, String originalName, String originalHandle) {
        l.g(name, "name");
        l.g(handle, "handle");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(getUpdateUserProfileErrorHandler()), null, new a(name, handle, null), 2);
    }
}
