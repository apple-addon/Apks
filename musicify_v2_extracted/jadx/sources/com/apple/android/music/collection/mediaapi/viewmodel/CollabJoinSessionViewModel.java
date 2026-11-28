package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.C1699g;
import Nj.G;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R$\u0010-\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010*\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0\u00058\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR$\u0010B\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010*\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u00100R$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "Landroid/os/Bundle;", "arguments", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "checkUsersAge", "", "approveCollabChecked", "Z", "getApproveCollabChecked", "()Z", "setApproveCollabChecked", "(Z)V", "TAG", "Ljava/lang/String;", "getTAG", "collabUrl", "title", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "upsellType", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "Lr9/f;", "joinCollabLiveData", "Landroidx/lifecycle/H;", "getJoinCollabLiveData", "()Landroidx/lifecycle/H;", "Lr9/j;", "startCollabLiveData", "getStartCollabLiveData", "inProgressLiveData", "getInProgressLiveData", "Landroidx/lifecycle/MutableLiveData;", "isUserUnder18", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "playlistId", "getPlaylistId", "setPlaylistId", "", "playlistPID", "Ljava/lang/Long;", "getPlaylistPID", "()Ljava/lang/Long;", "setPlaylistPID", "(Ljava/lang/Long;)V", "Lq9/l;", "collaborationApi", "Lq9/l;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollabJoinSessionViewModel extends JoinSocialSessionModel {
    public static final int $stable = 8;
    private boolean approveCollabChecked;
    private String collabUrl;
    private String playlistId;
    private Long playlistPID;
    private String title;
    private f upsellType;
    private final String TAG = "CollabJoinSessionViewModel";
    private final H<p359r9.f> joinCollabLiveData = new MutableLiveData();
    private final H<p359r9.j> startCollabLiveData = new MutableLiveData();
    private final H<Boolean> inProgressLiveData = new MutableLiveData();
    private final MutableLiveData<Boolean> isUserUnder18 = new MutableLiveData<>(Boolean.FALSE);
    private final p339q9.l collaborationApi = new p339q9.l();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39400a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.INVITATION_UPSELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39400a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$checkUsersAge$1", f = "CollabJoinSessionViewModel.kt", l = {BR.isSelected}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MutableLiveData f39401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39402b;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollabJoinSessionViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<Boolean> mutableLiveData;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39402b;
            CollabJoinSessionViewModel collabJoinSessionViewModel = CollabJoinSessionViewModel.this;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    MutableLiveData<Boolean> mutableLiveDataIsUserUnder18 = collabJoinSessionViewModel.isUserUnder18();
                    D1.v.e();
                    this.f39401a = mutableLiveDataIsUserUnder18;
                    this.f39402b = 1;
                    Object objA = Nb.b.a(this);
                    if (objA == aVar) {
                        return aVar;
                    }
                    obj = objA;
                    mutableLiveData = mutableLiveDataIsUserUnder18;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableLiveData = this.f39401a;
                    p020ai.r.b(obj);
                }
                ExtensionsKt.x(mutableLiveData, Boolean.valueOf(((AccountDataResponse) obj).isU18OrCountrysEquivalent()));
            } catch (Exception unused) {
                collabJoinSessionViewModel.getTAG();
                ExtensionsKt.x(collabJoinSessionViewModel.isUserUnder18(), Boolean.TRUE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$proceedWithSession$1", f = "CollabJoinSessionViewModel.kt", l = {BR.isDarkBackground, BR.isExplanationVisible}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39404a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39406a;

            static {
                int[] iArr = new int[f.values().length];
                try {
                    iArr[f.INVITATION_UPSELL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f39406a = iArr;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollabJoinSessionViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void post(H<T> h3, T t9) {
        if (h3 instanceof MutableLiveData) {
            ((MutableLiveData) h3).postValue(t9);
        } else {
            Objects.toString(t9);
        }
    }

    public final void checkUsersAge() {
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    public final boolean getApproveCollabChecked() {
        return this.approveCollabChecked;
    }

    public final H<Boolean> getInProgressLiveData() {
        return this.inProgressLiveData;
    }

    public final H<p359r9.f> getJoinCollabLiveData() {
        return this.joinCollabLiveData;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getLoaderDisplayText() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        f fVar = this.upsellType;
        int i10 = fVar == null ? -1 : a.f39400a[fVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            return "";
        }
        String string = contextA.getString(R.string.collaborator_join_loader_message);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final Long getPlaylistPID() {
        return this.playlistPID;
    }

    public final H<p359r9.j> getStartCollabLiveData() {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        f fVar = this.upsellType;
        int i10 = fVar == null ? -1 : a.f39400a[fVar.ordinal()];
        if (i10 == 1) {
            String string = contextA.getString(R.string.collab_join_cta);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            String string2 = contextA.getString(R.string.collab_host_invite_cta);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            return string2;
        }
        if (hasProfile()) {
            String string3 = contextA.getString(R.string.collab_closed_join_cta);
            kotlin.jvm.internal.l.f(string3, "getString(...)");
            return string3;
        }
        String string4 = contextA.getString(R.string.collab_no_profile_closed_join_cta);
        kotlin.jvm.internal.l.f(string4, "getString(...)");
        return string4;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellHeader() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return J3.r.e(R.string.collab_no_profile_join_header, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellMessage() {
        UserProfile userProfile = D1.v.e().i().userProfile(D1.v.e().a().dsid());
        boolean z10 = hasProfile() && getHasAcceptedTerms().get();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        f fVar = this.upsellType;
        int i10 = fVar == null ? -1 : a.f39400a[fVar.ordinal()];
        String str = "";
        if (i10 == 1) {
            if (!z10 || userProfile == null) {
                String string = contextA.getString(R.string.collab_no_profile_join_message);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String name = userProfile.getName();
            String handle = userProfile.getHandle();
            if (handle != null && handle.length() != 0) {
                str = String.format(" (@%s)", Arrays.copyOf(new Object[]{userProfile.getHandle()}, 1));
            }
            String string2 = contextA.getString(R.string.collab_join_message, name, str);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            if (this.upsellType == f.INVITATION_UPSELL && z10) {
                String string3 = contextA.getString(R.string.collab_host_invite_message);
                kotlin.jvm.internal.l.d(string3);
                return string3;
            }
            String string4 = contextA.getString(R.string.collab_host_no_profile_invite_message);
            kotlin.jvm.internal.l.d(string4);
            return string4;
        }
        if (!z10 || userProfile == null) {
            String string5 = contextA.getString(R.string.collab_no_profile_closed_join_message);
            kotlin.jvm.internal.l.d(string5);
            return string5;
        }
        String name2 = userProfile.getName();
        String handle2 = userProfile.getHandle();
        if (handle2 != null && handle2.length() != 0) {
            str = String.format(" (@%s)", Arrays.copyOf(new Object[]{userProfile.getHandle()}, 1));
        }
        String string6 = contextA.getString(R.string.collab_closed_join_message, name2, str);
        kotlin.jvm.internal.l.d(string6);
        return string6;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellTitle(Map<String, ? extends Object> dataInfo) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        f fVar = this.upsellType;
        int i10 = fVar == null ? -1 : a.f39400a[fVar.ordinal()];
        if (i10 == 1) {
            if (hasProfile()) {
                String string = contextA.getString(R.string.collab_join_title);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = contextA.getString(R.string.collab_no_profile_join_title);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return " ";
            }
            String string3 = contextA.getString(R.string.collab_host_invite_title);
            kotlin.jvm.internal.l.f(string3, "getString(...)");
            return string3;
        }
        if (hasProfile()) {
            String string4 = contextA.getString(R.string.collab_closed_join_title);
            kotlin.jvm.internal.l.d(string4);
            return string4;
        }
        String string5 = contextA.getString(R.string.collab_no_profile_closed_join_title);
        kotlin.jvm.internal.l.d(string5);
        return string5;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
        return R.drawable.playlistcollaboration_people;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellWarningMessage() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        f fVar = this.upsellType;
        int i10 = fVar == null ? -1 : a.f39400a[fVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            return this.approveCollabChecked ? contextA.getString(R.string.approve_collaborators_subtext) : contextA.getString(R.string.approve_collaborators_subtext_unchecked);
        }
        if (hasProfile() && getHasAcceptedTerms().get()) {
            return null;
        }
        return contextA.getString(R.string.collab_no_profile_join_subheader);
    }

    public final MutableLiveData<Boolean> isUserUnder18() {
        return this.isUserUnder18;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public Map<String, Object> parseArguments(Bundle arguments) {
        setUserName(C4153i.j());
        this.collabUrl = arguments != null ? arguments.getString("collab_url") : null;
        this.title = arguments != null ? arguments.getString("titleOfPage") : null;
        if ((arguments != null ? arguments.getString("collab_upsell_type") : null) != null) {
            String string = arguments.getString("collab_upsell_type");
            kotlin.jvm.internal.l.d(string);
            this.upsellType = f.valueOf(string);
        }
        this.playlistId = arguments != null ? arguments.getString("adamId") : null;
        this.playlistPID = arguments != null ? Long.valueOf(arguments.getLong("medialibrary_pid")) : null;
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(String socialProfileName, String socialProfileId) {
        Objects.toString(this.upsellType);
        C1699g.c(c0.a(this), null, null, new c(null), 3);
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
