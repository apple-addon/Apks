package com.apple.android.music.groupings;

import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Rb.C1878g;
import Rb.j;
import X8.C2734s;
import X8.C2735t;
import X8.o0;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p042bi.n;
import p042bi.y;
import p108ei.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001b\u0010#\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010%\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R/\u0010+\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010*R!\u0010/\u001a\b\u0012\u0004\u0012\u00020,0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010*R%\u00101\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b0\u0010\u0013R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020,0\u000e8F¢\u0006\u0006\u001a\u0004\b2\u0010\u0013¨\u00066"}, d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "getPageTitle", "()Ljava/lang/String;", "Landroid/os/Bundle;", "arguments", "", "withArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadGroupingsPageResponse", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V", "onRestoreInstanceState", "onCleared", "()V", "groupingId", "Ljava/lang/String;", "groupingUrl", "groupingPageTitle", "epoxyBundle$delegate", "Lai/k;", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/K;", "internalGroupingsObs", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/MutableLiveData;", "internalGroupingsLiveResult$delegate", "getInternalGroupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "internalGroupingsLiveResult", "LX8/o0;", "internalExtrasLiveResult$delegate", "getInternalExtrasLiveResult", "internalExtrasLiveResult", "getGroupingsLiveResult", "groupingsLiveResult", "getExtrasLiveResult", "extrasLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditorialGroupingPageViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "EditorialGroupingPageViewModel";

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final k epoxyBundle;
    private String groupingId;
    private String groupingPageTitle;
    private String groupingUrl;

    /* JADX INFO: renamed from: internalExtrasLiveResult$delegate, reason: from kotlin metadata */
    private final k internalExtrasLiveResult;

    /* JADX INFO: renamed from: internalGroupingsLiveResult$delegate, reason: from kotlin metadata */
    private final k internalGroupingsLiveResult;
    private final K<T0<List<EditorialElement>>> internalGroupingsObs;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingPageViewModel f43253a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(EditorialGroupingPageViewModel editorialGroupingPageViewModel) {
            D.a aVar = D.a.f13561a;
            this.f43253a = editorialGroupingPageViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            String unused = EditorialGroupingPageViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            EditorialGroupingPageViewModel editorialGroupingPageViewModel = this.f43253a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new T0(U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new T0(U0.NETWORK_FAIL, null, th2));
            } else {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new T0(U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.groupings.EditorialGroupingPageViewModel$loadGroupingsPageResponse$1", f = "EditorialGroupingPageViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43254a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditorialGroupingPageViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43254a;
            EditorialGroupingPageViewModel editorialGroupingPageViewModel = EditorialGroupingPageViewModel.this;
            MediaEntity mediaEntity = null;
            if (i10 == 0) {
                r.b(obj);
                String strD = editorialGroupingPageViewModel.groupingId;
                if (strD == null) {
                    strD = UtilsKt.d(editorialGroupingPageViewModel.groupingUrl, editorialGroupingPageViewModel.groupingId);
                }
                if (strD != null) {
                    MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                    builder.withGroup(MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID, strD);
                    MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                    MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                    HashMap mapA = X8.r.a(y.f36259a);
                    this.f43254a = 1;
                    obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapA, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    mediaApiResponse = null;
                }
                a.C0516a c0516a = a.f43278a;
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    mediaEntity = (MediaEntity) n.S(data);
                }
                a.C0516a.b(c0516a, mediaEntity, new p159h7.a(), editorialGroupingPageViewModel.getInternalGroupingsLiveResult(), editorialGroupingPageViewModel.getInternalExtrasLiveResult(), 16);
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            mediaApiResponse = (MediaApiResponse) obj;
            a.C0516a c0516a2 = a.f43278a;
            if (mediaApiResponse != null) {
                mediaEntity = (MediaEntity) n.S(data);
            }
            a.C0516a.b(c0516a2, mediaEntity, new p159h7.a(), editorialGroupingPageViewModel.getInternalGroupingsLiveResult(), editorialGroupingPageViewModel.getInternalExtrasLiveResult(), 16);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorialGroupingPageViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.epoxyBundle = p020ai.l.b(new C1878g(3));
        this.internalGroupingsObs = new C2734s();
        this.internalGroupingsLiveResult = p020ai.l.b(new C2735t(this, 0));
        this.internalExtrasLiveResult = p020ai.l.b(new j(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle epoxyBundle_delegate$lambda$0() {
        return new Bundle();
    }

    private final Bundle getEpoxyBundle() {
        return (Bundle) this.epoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<o0> getInternalExtrasLiveResult() {
        return (MutableLiveData) this.internalExtrasLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<List<EditorialElement>>> getInternalGroupingsLiveResult() {
        return (MutableLiveData) this.internalGroupingsLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData internalExtrasLiveResult_delegate$lambda$4() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData internalGroupingsLiveResult_delegate$lambda$3(EditorialGroupingPageViewModel editorialGroupingPageViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.observeForever(editorialGroupingPageViewModel.internalGroupingsObs);
        return mutableLiveData;
    }

    public final H<o0> getExtrasLiveResult() {
        return getInternalExtrasLiveResult();
    }

    public final H<T0<List<EditorialElement>>> getGroupingsLiveResult() {
        return getInternalGroupingsLiveResult();
    }

    /* JADX INFO: renamed from: getPageTitle, reason: from getter */
    public final String getGroupingPageTitle() {
        return this.groupingPageTitle;
    }

    public final H<T0<List<EditorialElement>>> loadGroupingsPageResponse() {
        b bVar = new b(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
        return getGroupingsLiveResult();
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        getGroupingsLiveResult().removeObserver(this.internalGroupingsObs);
    }

    public final void onRestoreInstanceState(EditorialGroupingEpoxyController epoxyCtrl) {
        if (!getEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getEpoxyBundle());
    }

    public final void onSaveInstanceState(EditorialGroupingEpoxyController epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getEpoxyBundle());
        }
    }

    public final void withArguments(Bundle arguments) {
        this.groupingId = arguments != null ? arguments.getString("item_id") : null;
        this.groupingUrl = arguments != null ? arguments.getString("url") : null;
        this.groupingPageTitle = arguments != null ? arguments.getString("titleOfPage") : null;
    }
}
