package com.apple.android.music.applecurator;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10055G;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.groupings.C12439a;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p361R4.C5005b;
import p388Sa.C5795d;
import p388Sa.C5797e;
import p485X8.C7739o0;
import p485X8.C7742r;
import p485X8.InterfaceC7737n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00011\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R/\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R!\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020'0\u000b8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0010¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/applecurator/AppleCuratorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "setArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadAppleCuratorGroupings", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "epoxyController", "onSaveInstanceState", "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V", "onRestoreInstanceState", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "epoxyBundle$delegate", "Lai/k;", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveResult$delegate", "get_groupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveResult", "LX8/o0;", "_extrasLiveResult$delegate", "get_extrasLiveResult", "_extrasLiveResult", "", "curatorId", "Ljava/lang/String;", "", "persistentId", "Ljava/lang/Long;", "com/apple/android/music/applecurator/AppleCuratorViewModel$b", "fcKindFilter", "Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;", "LNj/D;", "errorHandler", "LNj/D;", "getExtrasLiveResult", "extrasLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleCuratorViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "AppleCuratorViewModel";

    /* JADX INFO: renamed from: _extrasLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _extrasLiveResult;

    /* JADX INFO: renamed from: _groupingsLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _groupingsLiveResult;
    private String curatorId;
    private MediaEntity entity;

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k epoxyBundle;
    private final InterfaceC4046D errorHandler;
    private final C10627b fcKindFilter;
    private Long persistentId;

    /* JADX INFO: renamed from: com.apple.android.music.applecurator.AppleCuratorViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.applecurator.AppleCuratorViewModel$loadAppleCuratorGroupings$1$1", m24904f = "AppleCuratorViewModel.kt", m24905l = {108}, m24906m = "invokeSuspend")
    public static final class C10628c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39492a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39493b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AppleCuratorViewModel f39494c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10628c(String str, AppleCuratorViewModel appleCuratorViewModel, Continuation<? super C10628c> continuation) {
            super(2, continuation);
            this.f39493b = str;
            this.f39494c = appleCuratorViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10628c(this.f39493b, this.f39494c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10628c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            MediaEntity[] data2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39492a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                builder.withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, this.f39493b);
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                HashMap mapM10230a = C7742r.m10230a(C10055G.m14318o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
                this.f39492a = 1;
                obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM10230a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity2 = null;
            MediaEntity mediaEntity3 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data2);
            AppleCuratorViewModel appleCuratorViewModel = this.f39494c;
            appleCuratorViewModel.setEntity(mediaEntity3);
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
                mediaEntity2 = (MediaEntity) C10075n.m14359S(entities);
            }
            C12439a.a.m16366b(C12439a.f44494a, mediaEntity2, appleCuratorViewModel.fcKindFilter, appleCuratorViewModel.get_groupingsLiveResult(), appleCuratorViewModel.get_extrasLiveResult(), 48);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.applecurator.AppleCuratorViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10629d extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AppleCuratorViewModel f39495a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C10629d(AppleCuratorViewModel appleCuratorViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f39495a = appleCuratorViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AppleCuratorViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            AppleCuratorViewModel appleCuratorViewModel = this.f39495a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.epoxyBundle = C8535l.m11031b(new C5005b(2));
        this._groupingsLiveResult = C8535l.m11031b(new C5795d(1));
        this._extrasLiveResult = C8535l.m11031b(new C5797e(2));
        this.fcKindFilter = new C10627b();
        this.errorHandler = new C10629d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _extrasLiveResult_delegate$lambda$2() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _groupingsLiveResult_delegate$lambda$1() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle epoxyBundle_delegate$lambda$0() {
        return new Bundle();
    }

    private final Bundle getEpoxyBundle() {
        return (Bundle) this.epoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C7739o0> get_extrasLiveResult() {
        return (MutableLiveData) this._extrasLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<List<EditorialElement>>> get_groupingsLiveResult() {
        return (MutableLiveData) this._groupingsLiveResult.getValue();
    }

    public final MediaEntity getEntity() {
        return this.entity;
    }

    public final AbstractC9138H<C7739o0> getExtrasLiveResult() {
        return get_extrasLiveResult();
    }

    public final AbstractC9138H<C11590T0<List<EditorialElement>>> loadAppleCuratorGroupings() {
        String str = this.curatorId;
        if (str != null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.errorHandler), null, new C10628c(str, this, null), 2);
        }
        return get_groupingsLiveResult();
    }

    public final void onRestoreInstanceState(EditorialGroupingEpoxyController epoxyController) {
        if (!getEpoxyBundle().containsKey("saved_state_view_holders") || epoxyController == null) {
            return;
        }
        epoxyController.onRestoreInstanceState(getEpoxyBundle());
    }

    public final void onSaveInstanceState(EditorialGroupingEpoxyController epoxyController) {
        if (epoxyController != null) {
            epoxyController.onSaveInstanceState(getEpoxyBundle());
        }
    }

    public final void setArguments(Bundle arguments) {
        C19981l.m26525g(arguments, "arguments");
        if (arguments.containsKey("item_id")) {
            this.curatorId = arguments.getString("item_id");
        } else {
            this.curatorId = arguments.getString("adamId");
        }
        this.persistentId = Long.valueOf(arguments.getLong("medialibrary_pid", 0L));
    }

    public final void setEntity(MediaEntity mediaEntity) {
        this.entity = mediaEntity;
    }

    /* JADX INFO: renamed from: com.apple.android.music.applecurator.AppleCuratorViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10627b implements InterfaceC7737n0 {
        @Override // p485X8.InterfaceC7737n0
        public final boolean isValidFcKind(int i10) {
            return true;
        }

        @Override // p485X8.InterfaceC7737n0
        /* JADX INFO: renamed from: a */
        public final void mo10229a(MediaEntity[] mediaEntityArr) {
        }
    }
}
