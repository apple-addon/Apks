package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p195J3.C2521r;
import p284Nb.C3961b;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p830q9.C22774l;
import p850r9.C22936f;
import p850r9.C22940j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R$\u0010-\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010*\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0\u00058\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR$\u0010B\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010*\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u00100R$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "Landroid/os/Bundle;", "arguments", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "checkUsersAge", "", "approveCollabChecked", "Z", "getApproveCollabChecked", "()Z", "setApproveCollabChecked", "(Z)V", "TAG", "Ljava/lang/String;", "getTAG", "collabUrl", "title", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "upsellType", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "Lr9/f;", "joinCollabLiveData", "Landroidx/lifecycle/H;", "getJoinCollabLiveData", "()Landroidx/lifecycle/H;", "Lr9/j;", "startCollabLiveData", "getStartCollabLiveData", "inProgressLiveData", "getInProgressLiveData", "Landroidx/lifecycle/MutableLiveData;", "isUserUnder18", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "playlistId", "getPlaylistId", "setPlaylistId", "", "playlistPID", "Ljava/lang/Long;", "getPlaylistPID", "()Ljava/lang/Long;", "setPlaylistPID", "(Ljava/lang/Long;)V", "Lq9/l;", "collaborationApi", "Lq9/l;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollabJoinSessionViewModel extends JoinSocialSessionModel {
    public static final int $stable = 8;
    private boolean approveCollabChecked;
    private String collabUrl;
    private String playlistId;
    private Long playlistPID;
    private String title;
    private EnumC11152f upsellType;
    private final String TAG = "CollabJoinSessionViewModel";
    private final AbstractC9138H<C22936f> joinCollabLiveData = new MutableLiveData();
    private final AbstractC9138H<C22940j> startCollabLiveData = new MutableLiveData();
    private final AbstractC9138H<Boolean> inProgressLiveData = new MutableLiveData();
    private final MutableLiveData<Boolean> isUserUnder18 = new MutableLiveData<>(Boolean.FALSE);
    private final C22774l collaborationApi = new C22774l();

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11067a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40578a;

        static {
            int[] iArr = new int[EnumC11152f.values().length];
            try {
                iArr[EnumC11152f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11152f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11152f.INVITATION_UPSELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40578a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$checkUsersAge$1", m24904f = "CollabJoinSessionViewModel.kt", m24905l = {C13449BR.isSelected}, m24906m = "invokeSuspend")
    public static final class C11068b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MutableLiveData f40579a;

        /* JADX INFO: renamed from: b */
        public int f40580b;

        public C11068b(Continuation<? super C11068b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollabJoinSessionViewModel.this.new C11068b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11068b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<Boolean> mutableLiveData;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40580b;
            CollabJoinSessionViewModel collabJoinSessionViewModel = CollabJoinSessionViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MutableLiveData<Boolean> mutableLiveDataIsUserUnder18 = collabJoinSessionViewModel.isUserUnder18();
                    C0767v.m1394e();
                    this.f40579a = mutableLiveDataIsUserUnder18;
                    this.f40580b = 1;
                    Object objM6054a = C3961b.m6054a(this);
                    if (objM6054a == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM6054a;
                    mutableLiveData = mutableLiveDataIsUserUnder18;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableLiveData = this.f40579a;
                    C8541r.m11034b(obj);
                }
                ExtensionsKt.m19318x(mutableLiveData, Boolean.valueOf(((AccountDataResponse) obj).isU18OrCountrysEquivalent()));
            } catch (Exception unused) {
                collabJoinSessionViewModel.getTAG();
                ExtensionsKt.m19318x(collabJoinSessionViewModel.isUserUnder18(), Boolean.TRUE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$proceedWithSession$1", m24904f = "CollabJoinSessionViewModel.kt", m24905l = {C13449BR.isDarkBackground, C13449BR.isExplanationVisible}, m24906m = "invokeSuspend")
    public static final class C11069c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40582a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f40584a;

            static {
                int[] iArr = new int[EnumC11152f.values().length];
                try {
                    iArr[EnumC11152f.INVITATION_UPSELL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC11152f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC11152f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f40584a = iArr;
            }
        }

        public C11069c(Continuation<? super C11069c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollabJoinSessionViewModel.this.new C11069c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11069c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
        
            if (r8 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00f5, code lost:
        
            if (r8 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00f7, code lost:
        
            return r0;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40582a;
            CollabJoinSessionViewModel collabJoinSessionViewModel = CollabJoinSessionViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                collabJoinSessionViewModel.post(collabJoinSessionViewModel.getInProgressLiveData(), Boolean.TRUE);
                EnumC11152f enumC11152f = collabJoinSessionViewModel.upsellType;
                int i11 = enumC11152f == null ? -1 : a.f40584a[enumC11152f.ordinal()];
                if (i11 == 1) {
                    collabJoinSessionViewModel.getTAG();
                    collabJoinSessionViewModel.getPlaylistPID();
                    collabJoinSessionViewModel.getApproveCollabChecked();
                    if (collabJoinSessionViewModel.getPlaylistPID() != null) {
                        C22774l c22774l = collabJoinSessionViewModel.collaborationApi;
                        Long playlistPID = collabJoinSessionViewModel.getPlaylistPID();
                        C19981l.m26522d(playlistPID);
                        long jLongValue = playlistPID.longValue();
                        boolean z10 = !collabJoinSessionViewModel.getApproveCollabChecked();
                        this.f40582a = 1;
                        obj = c22774l.m29113k(jLongValue, z10, this);
                    }
                } else if (i11 == 2 || i11 == 3) {
                    collabJoinSessionViewModel.getTAG();
                    collabJoinSessionViewModel.getPlaylistId();
                    String unused = collabJoinSessionViewModel.collabUrl;
                    if (collabJoinSessionViewModel.getPlaylistId() == null || collabJoinSessionViewModel.collabUrl == null) {
                        C4060K.m6151c(Log.e(collabJoinSessionViewModel.getTAG(), "proceedWithSession: unable to proceed with join! playlistId = " + collabJoinSessionViewModel.getPlaylistId() + ", collabUrl = " + collabJoinSessionViewModel.collabUrl));
                    } else {
                        C22774l c22774l2 = collabJoinSessionViewModel.collaborationApi;
                        String playlistId = collabJoinSessionViewModel.getPlaylistId();
                        C19981l.m26522d(playlistId);
                        String str = collabJoinSessionViewModel.collabUrl;
                        C19981l.m26522d(str);
                        this.f40582a = 2;
                        obj = c22774l2.m29109g(playlistId, str, this);
                    }
                } else {
                    C4060K.m6151c(Log.e(collabJoinSessionViewModel.getTAG(), "proceedWithSession: unhandled upsellType " + collabJoinSessionViewModel.upsellType));
                }
            } else if (i10 == 1) {
                C8541r.m11034b(obj);
                C22940j c22940j = (C22940j) obj;
                collabJoinSessionViewModel.getTAG();
                String str2 = c22940j.f76612b;
                c22940j.toString();
                collabJoinSessionViewModel.post(collabJoinSessionViewModel.getStartCollabLiveData(), c22940j);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                C22936f c22936f = (C22936f) obj;
                collabJoinSessionViewModel.getTAG();
                Objects.toString(c22936f);
                collabJoinSessionViewModel.post(collabJoinSessionViewModel.getJoinCollabLiveData(), c22936f);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void post(AbstractC9138H<T> abstractC9138H, T t9) {
        if (abstractC9138H instanceof MutableLiveData) {
            ((MutableLiveData) abstractC9138H).postValue(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public final void checkUsersAge() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11068b(null), 3);
    }

    public final boolean getApproveCollabChecked() {
        return this.approveCollabChecked;
    }

    public final AbstractC9138H<Boolean> getInProgressLiveData() {
        return this.inProgressLiveData;
    }

    public final AbstractC9138H<C22936f> getJoinCollabLiveData() {
        return this.joinCollabLiveData;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getLoaderDisplayText() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC11152f enumC11152f = this.upsellType;
        int i10 = enumC11152f == null ? -1 : C11067a.f40578a[enumC11152f.ordinal()];
        if (i10 != 1 && i10 != 2) {
            return "";
        }
        String string = contextM15193a.getString(R.string.collaborator_join_loader_message);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final Long getPlaylistPID() {
        return this.playlistPID;
    }

    public final AbstractC9138H<C22940j> getStartCollabLiveData() {
        return this.startCollabLiveData;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellButtonLabel() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC11152f enumC11152f = this.upsellType;
        int i10 = enumC11152f == null ? -1 : C11067a.f40578a[enumC11152f.ordinal()];
        if (i10 == 1) {
            String string = contextM15193a.getString(R.string.collab_join_cta);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            String string2 = contextM15193a.getString(R.string.collab_host_invite_cta);
            C19981l.m26524f(string2, "getString(...)");
            return string2;
        }
        if (hasProfile()) {
            String string3 = contextM15193a.getString(R.string.collab_closed_join_cta);
            C19981l.m26524f(string3, "getString(...)");
            return string3;
        }
        String string4 = contextM15193a.getString(R.string.collab_no_profile_closed_join_cta);
        C19981l.m26524f(string4, "getString(...)");
        return string4;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellHeader() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.collab_no_profile_join_header, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellMessage() {
        UserProfile userProfile = C0767v.m1394e().m26797i().userProfile(C0767v.m1394e().m26791a().dsid());
        boolean z10 = hasProfile() && getHasAcceptedTerms().get();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC11152f enumC11152f = this.upsellType;
        int i10 = enumC11152f == null ? -1 : C11067a.f40578a[enumC11152f.ordinal()];
        String str = "";
        if (i10 == 1) {
            if (!z10 || userProfile == null) {
                String string = contextM15193a.getString(R.string.collab_no_profile_join_message);
                C19981l.m26522d(string);
                return string;
            }
            String name = userProfile.getName();
            String handle = userProfile.getHandle();
            if (handle != null && handle.length() != 0) {
                str = String.format(" (@%s)", Arrays.copyOf(new Object[]{userProfile.getHandle()}, 1));
            }
            String string2 = contextM15193a.getString(R.string.collab_join_message, name, str);
            C19981l.m26522d(string2);
            return string2;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            if (this.upsellType == EnumC11152f.INVITATION_UPSELL && z10) {
                String string3 = contextM15193a.getString(R.string.collab_host_invite_message);
                C19981l.m26522d(string3);
                return string3;
            }
            String string4 = contextM15193a.getString(R.string.collab_host_no_profile_invite_message);
            C19981l.m26522d(string4);
            return string4;
        }
        if (!z10 || userProfile == null) {
            String string5 = contextM15193a.getString(R.string.collab_no_profile_closed_join_message);
            C19981l.m26522d(string5);
            return string5;
        }
        String name2 = userProfile.getName();
        String handle2 = userProfile.getHandle();
        if (handle2 != null && handle2.length() != 0) {
            str = String.format(" (@%s)", Arrays.copyOf(new Object[]{userProfile.getHandle()}, 1));
        }
        String string6 = contextM15193a.getString(R.string.collab_closed_join_message, name2, str);
        C19981l.m26522d(string6);
        return string6;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellTitle(Map<String, ? extends Object> dataInfo) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC11152f enumC11152f = this.upsellType;
        int i10 = enumC11152f == null ? -1 : C11067a.f40578a[enumC11152f.ordinal()];
        if (i10 == 1) {
            if (hasProfile()) {
                String string = contextM15193a.getString(R.string.collab_join_title);
                C19981l.m26522d(string);
                return string;
            }
            String string2 = contextM15193a.getString(R.string.collab_no_profile_join_title);
            C19981l.m26522d(string2);
            return string2;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            String string3 = contextM15193a.getString(R.string.collab_host_invite_title);
            C19981l.m26524f(string3, "getString(...)");
            return string3;
        }
        if (hasProfile()) {
            String string4 = contextM15193a.getString(R.string.collab_closed_join_title);
            C19981l.m26522d(string4);
            return string4;
        }
        String string5 = contextM15193a.getString(R.string.collab_no_profile_closed_join_title);
        C19981l.m26522d(string5);
        return string5;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
        return R.drawable.playlistcollaboration_people;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellWarningMessage() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC11152f enumC11152f = this.upsellType;
        int i10 = enumC11152f == null ? -1 : C11067a.f40578a[enumC11152f.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            return this.approveCollabChecked ? contextM15193a.getString(R.string.approve_collaborators_subtext) : contextM15193a.getString(R.string.approve_collaborators_subtext_unchecked);
        }
        if (hasProfile() && getHasAcceptedTerms().get()) {
            return null;
        }
        return contextM15193a.getString(R.string.collab_no_profile_join_subheader);
    }

    public final MutableLiveData<Boolean> isUserUnder18() {
        return this.isUserUnder18;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public Map<String, Object> parseArguments(Bundle arguments) {
        setUserName(C15564i.m19427j());
        this.collabUrl = arguments != null ? arguments.getString("collab_url") : null;
        this.title = arguments != null ? arguments.getString("titleOfPage") : null;
        if ((arguments != null ? arguments.getString("collab_upsell_type") : null) != null) {
            String string = arguments.getString("collab_upsell_type");
            C19981l.m26522d(string);
            this.upsellType = EnumC11152f.valueOf(string);
        }
        this.playlistId = arguments != null ? arguments.getString("adamId") : null;
        this.playlistPID = arguments != null ? Long.valueOf(arguments.getLong("medialibrary_pid")) : null;
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(String socialProfileName, String socialProfileId) {
        Objects.toString(this.upsellType);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11069c(null), 3);
    }

    public final void setApproveCollabChecked(boolean z10) {
        this.approveCollabChecked = z10;
    }

    public final void setPlaylistId(String str) {
        this.playlistId = str;
    }

    public final void setPlaylistPID(Long l) {
        this.playlistPID = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
