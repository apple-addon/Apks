package com.apple.android.music.applecurator;

import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Sa.C2130d;
import Sa.C2131e;
import X8.n0;
import X8.o0;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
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
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.k;
import p020ai.r;
import p042bi.n;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00011\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R/\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R!\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020'0\u000b8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0010¨\u0006;"}, d2 = {"Lcom/apple/android/music/applecurator/AppleCuratorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "setArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadAppleCuratorGroupings", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "epoxyController", "onSaveInstanceState", "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V", "onRestoreInstanceState", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "epoxyBundle$delegate", "Lai/k;", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveResult$delegate", "get_groupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveResult", "LX8/o0;", "_extrasLiveResult$delegate", "get_extrasLiveResult", "_extrasLiveResult", "", "curatorId", "Ljava/lang/String;", "", "persistentId", "Ljava/lang/Long;", "com/apple/android/music/applecurator/AppleCuratorViewModel$b", "fcKindFilter", "Lcom/apple/android/music/applecurator/AppleCuratorViewModel$b;", "LNj/D;", "errorHandler", "LNj/D;", "getExtrasLiveResult", "extrasLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleCuratorViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "AppleCuratorViewModel";

    /* JADX INFO: renamed from: _extrasLiveResult$delegate, reason: from kotlin metadata */
    private final k _extrasLiveResult;

    /* JADX INFO: renamed from: _groupingsLiveResult$delegate, reason: from kotlin metadata */
    private final k _groupingsLiveResult;
    private String curatorId;
    private MediaEntity entity;

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final k epoxyBundle;
    private final D errorHandler;
    private final b fcKindFilter;
    private Long persistentId;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.applecurator.AppleCuratorViewModel$loadAppleCuratorGroupings$1$1", f = "AppleCuratorViewModel.kt", l = {108}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AppleCuratorViewModel f38330c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AppleCuratorViewModel appleCuratorViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38329b = str;
            this.f38330c = appleCuratorViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f38329b, this.f38330c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            MediaEntity[] data2;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f38328a;
            if (i10 == 0) {
                r.b(obj);
                MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                builder.withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, this.f38329b);
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                HashMap mapA = X8.r.a(p042bi.G.o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
                this.f38328a = 1;
                obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapA, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity2 = null;
            MediaEntity mediaEntity3 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data2);
            AppleCuratorViewModel appleCuratorViewModel = this.f38330c;
            appleCuratorViewModel.setEntity(mediaEntity3);
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) n.S(data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
                mediaEntity2 = (MediaEntity) n.S(entities);
            }
            com.apple.android.music.groupings.a.C0516a.b(com.apple.android.music.groupings.a.f43278a, mediaEntity2, appleCuratorViewModel.fcKindFilter, appleCuratorViewModel.get_groupingsLiveResult(), appleCuratorViewModel.get_extrasLiveResult(), 48);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AppleCuratorViewModel f38331a;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(AppleCuratorViewModel appleCuratorViewModel) {
            D.a aVar = D.a.f13561a;
            this.f38331a = appleCuratorViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AppleCuratorViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            AppleCuratorViewModel appleCuratorViewModel = this.f38331a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new T0(U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new T0(U0.NETWORK_FAIL, null, th2));
            } else {
                appleCuratorViewModel.get_groupingsLiveResult().postValue(new T0(U0.FAIL, null, th2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.epoxyBundle = p020ai.l.b(new R4.b(2));
        this._groupingsLiveResult = p020ai.l.b(new C2130d(1));
        this._extrasLiveResult = p020ai.l.b(new C2131e(2));
        this.fcKindFilter = new b();
        this.errorHandler = new d(this);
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
    public final MutableLiveData<o0> get_extrasLiveResult() {
        return (MutableLiveData) this._extrasLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<List<EditorialElement>>> get_groupingsLiveResult() {
        return (MutableLiveData) this._groupingsLiveResult.getValue();
    }

    public final MediaEntity getEntity() {
        return this.entity;
    }

    public final H<o0> getExtrasLiveResult() {
        return get_extrasLiveResult();
    }

    public final H<T0<List<EditorialElement>>> loadAppleCuratorGroupings() {
        String str = this.curatorId;
        if (str != null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b.plus(this.errorHandler), null, new c(str, this, null), 2);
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
        l.g(arguments, "arguments");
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements n0 {
        @Override // X8.n0
        public final boolean isValidFcKind(int i10) {
            return true;
        }

        @Override // X8.n0
        public final void a(MediaEntity[] mediaEntityArr) {
        }
    }
}
