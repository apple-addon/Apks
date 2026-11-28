package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.SavedStateHandle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4393z;
import p388Sa.C5774K;
import p487Xa.C7768q;
import p487Xa.C7775x;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "createProfile", "", "name", "", PersonalSocialProfile.Attribute.HANDLE, "originalName", "originalHandle", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileSetupViewModel extends ProfileEditViewModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$createProfile$1", m24904f = "SocialProfileSetupViewModel.kt", m24905l = {34, 38}, m24906m = "invokeSuspend")
    public static final class C15276a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public LinkedHashMap f51816a;

        /* JADX INFO: renamed from: b */
        public int f51817b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51818c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f51820e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f51821f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15276a(String str, String str2, Continuation<? super C15276a> continuation) {
            super(2, continuation);
            this.f51820e = str;
            this.f51821f = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15276a c15276a = SocialProfileSetupViewModel.this.new C15276a(this.f51820e, this.f51821f, continuation);
            c15276a.f51818c = obj;
            return c15276a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15276a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0074 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:26:0x0070, B:28:0x0074, B:30:0x007a, B:32:0x0080, B:33:0x0085, B:16:0x003b, B:18:0x0054, B:20:0x005a, B:23:0x0063), top: B:53:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[Catch: Exception -> 0x00d1, TryCatch #2 {Exception -> 0x00d1, blocks: (B:7:0x0014, B:37:0x00a3, B:39:0x00a7, B:41:0x00ad, B:46:0x00ba, B:47:0x00be), top: B:56:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[ADDED_TO_REGION] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4052G interfaceC4052G2;
            LinkedHashMap linkedHashMap;
            Object objUploadImageToServer;
            Object objM6224f;
            UserProfileImage userProfileImage;
            String token;
            MediaApiResponse mediaApiResponse;
            Error error;
            Error[] errors;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51817b;
            SocialProfileSetupViewModel socialProfileSetupViewModel = SocialProfileSetupViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    linkedHashMap = this.f51816a;
                    InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f51818c;
                    try {
                        C8541r.m11034b(obj);
                        objUploadImageToServer = obj;
                        interfaceC4052G = interfaceC4052G3;
                        userProfileImage = (UserProfileImage) objUploadImageToServer;
                        if (userProfileImage == null) {
                            socialProfileSetupViewModel.setLoading(false);
                            return Unit.f64582a;
                        }
                        token = userProfileImage.getToken();
                        if (token != null) {
                            linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
                        }
                        C7768q c7768q = C7768q.f26510a;
                        this.f51818c = interfaceC4052G;
                        this.f51816a = null;
                        this.f51817b = 2;
                        c7768q.getClass();
                        C7858c c7858c = C4087Y.f13770a;
                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C7775x(linkedHashMap, null), this);
                        if (objM6224f != enumC18475a) {
                            InterfaceC4052G interfaceC4052G4 = interfaceC4052G;
                            obj = objM6224f;
                            interfaceC4052G2 = interfaceC4052G4;
                            mediaApiResponse = (MediaApiResponse) obj;
                            if (mediaApiResponse != null) {
                                error = null;
                            } else {
                                error = null;
                            }
                            if (mediaApiResponse != null) {
                                socialProfileSetupViewModel.postSuccessResult(null);
                            }
                            C0514b.m950i(interfaceC4052G2, new C4393z(error, 6));
                            socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    } catch (Exception unused) {
                        interfaceC4052G2 = interfaceC4052G3;
                        C0514b.m950i(interfaceC4052G2, new C5774K(2));
                        socialProfileSetupViewModel.setLoading(false);
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4052G2 = (InterfaceC4052G) this.f51818c;
                    try {
                        C8541r.m11034b(obj);
                        mediaApiResponse = (MediaApiResponse) obj;
                        if (mediaApiResponse != null || (errors = mediaApiResponse.getErrors()) == null) {
                            error = null;
                        } else {
                            error = (Error) C10075n.m14359S(errors);
                        }
                        if (mediaApiResponse != null && error == null) {
                            socialProfileSetupViewModel.postSuccessResult(null);
                        }
                        C0514b.m950i(interfaceC4052G2, new C4393z(error, 6));
                        socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                        return Unit.f64582a;
                    } catch (Exception unused2) {
                        C0514b.m950i(interfaceC4052G2, new C5774K(2));
                        socialProfileSetupViewModel.setLoading(false);
                    }
                }
                C0514b.m950i(interfaceC4052G2, new C5774K(2));
                socialProfileSetupViewModel.setLoading(false);
            } else {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f51818c;
                socialProfileSetupViewModel.postLoadingState();
                try {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("name", this.f51820e);
                    linkedHashMap.put(PersonalSocialProfile.Attribute.HANDLE, this.f51821f);
                    if (socialProfileSetupViewModel.shouldUploadProfileImage()) {
                        byte[] imageData = socialProfileSetupViewModel.readImageData();
                        if (imageData == null) {
                            socialProfileSetupViewModel.setLoading(false);
                            return Unit.f64582a;
                        }
                        this.f51818c = interfaceC4052G;
                        this.f51816a = linkedHashMap;
                        this.f51817b = 1;
                        objUploadImageToServer = socialProfileSetupViewModel.uploadImageToServer(imageData, this);
                        if (objUploadImageToServer != enumC18475a) {
                            userProfileImage = (UserProfileImage) objUploadImageToServer;
                            if (userProfileImage == null) {
                                socialProfileSetupViewModel.setLoading(false);
                                return Unit.f64582a;
                            }
                            token = userProfileImage.getToken();
                            if (token != null) {
                                linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
                            }
                            C7768q c7768q2 = C7768q.f26510a;
                            this.f51818c = interfaceC4052G;
                            this.f51816a = null;
                            this.f51817b = 2;
                            c7768q2.getClass();
                            C7858c c7858c2 = C4087Y.f13770a;
                            objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C7775x(linkedHashMap, null), this);
                            if (objM6224f != enumC18475a) {
                                InterfaceC4052G interfaceC4052G5 = interfaceC4052G;
                                obj = objM6224f;
                                interfaceC4052G2 = interfaceC4052G5;
                                mediaApiResponse = (MediaApiResponse) obj;
                                if (mediaApiResponse != null) {
                                    error = null;
                                } else {
                                    error = null;
                                }
                                if (mediaApiResponse != null) {
                                    socialProfileSetupViewModel.postSuccessResult(null);
                                }
                                C0514b.m950i(interfaceC4052G2, new C4393z(error, 6));
                                socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                                return Unit.f64582a;
                            }
                        }
                    } else {
                        C7768q c7768q3 = C7768q.f26510a;
                        this.f51818c = interfaceC4052G;
                        this.f51816a = null;
                        this.f51817b = 2;
                        c7768q3.getClass();
                        C7858c c7858c3 = C4087Y.f13770a;
                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C7775x(linkedHashMap, null), this);
                        if (objM6224f != enumC18475a) {
                            InterfaceC4052G interfaceC4052G6 = interfaceC4052G;
                            obj = objM6224f;
                            interfaceC4052G2 = interfaceC4052G6;
                            mediaApiResponse = (MediaApiResponse) obj;
                            if (mediaApiResponse != null) {
                                error = null;
                            } else {
                                error = null;
                            }
                            if (mediaApiResponse != null) {
                                socialProfileSetupViewModel.postSuccessResult(null);
                            }
                            C0514b.m950i(interfaceC4052G2, new C4393z(error, 6));
                            socialProfileSetupViewModel.postUpdateFailure(socialProfileSetupViewModel.profileWriteFailureFor(error));
                            return Unit.f64582a;
                        }
                    }
                    return enumC18475a;
                } catch (Exception unused3) {
                    interfaceC4052G2 = interfaceC4052G;
                    C0514b.m950i(interfaceC4052G2, new C5774K(2));
                    socialProfileSetupViewModel.setLoading(false);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileSetupViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
    }

    public final void createProfile(String name, String handle, String originalName, String originalHandle) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(handle, "handle");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(getUpdateUserProfileErrorHandler()), null, new C15276a(name, handle, null), 2);
    }
}
