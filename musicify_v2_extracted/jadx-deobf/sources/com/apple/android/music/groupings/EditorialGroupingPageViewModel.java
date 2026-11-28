package com.apple.android.music.groupings;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10086y;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p368Rb.C5061g;
import p368Rb.C5064j;
import p485X8.C7739o0;
import p485X8.C7742r;
import p485X8.C7743s;
import p485X8.C7744t;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p668h7.C18883a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001b\u0010#\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010%\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R/\u0010+\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010*R!\u0010/\u001a\b\u0012\u0004\u0012\u00020,0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010*R%\u00101\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b0\u0010\u0013R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020,0\u000e8F¢\u0006\u0006\u001a\u0004\b2\u0010\u0013¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "getPageTitle", "()Ljava/lang/String;", "Landroid/os/Bundle;", "arguments", "", "withArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadGroupingsPageResponse", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V", "onRestoreInstanceState", "onCleared", "()V", "groupingId", "Ljava/lang/String;", "groupingUrl", "groupingPageTitle", "epoxyBundle$delegate", "Lai/k;", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/K;", "internalGroupingsObs", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/MutableLiveData;", "internalGroupingsLiveResult$delegate", "getInternalGroupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "internalGroupingsLiveResult", "LX8/o0;", "internalExtrasLiveResult$delegate", "getInternalExtrasLiveResult", "internalExtrasLiveResult", "getGroupingsLiveResult", "groupingsLiveResult", "getExtrasLiveResult", "extrasLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EditorialGroupingPageViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "EditorialGroupingPageViewModel";

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k epoxyBundle;
    private String groupingId;
    private String groupingPageTitle;
    private String groupingUrl;

    /* JADX INFO: renamed from: internalExtrasLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k internalExtrasLiveResult;

    /* JADX INFO: renamed from: internalGroupingsLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k internalGroupingsLiveResult;
    private final InterfaceC9141K<C11590T0<List<EditorialElement>>> internalGroupingsObs;

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingPageViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12426b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditorialGroupingPageViewModel f44469a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C12426b(EditorialGroupingPageViewModel editorialGroupingPageViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f44469a = editorialGroupingPageViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = EditorialGroupingPageViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            EditorialGroupingPageViewModel editorialGroupingPageViewModel = this.f44469a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                editorialGroupingPageViewModel.getInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingPageViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.groupings.EditorialGroupingPageViewModel$loadGroupingsPageResponse$1", m24904f = "EditorialGroupingPageViewModel.kt", m24905l = {106}, m24906m = "invokeSuspend")
    public static final class C12427c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44470a;

        public C12427c(Continuation<? super C12427c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditorialGroupingPageViewModel.this.new C12427c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12427c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44470a;
            EditorialGroupingPageViewModel editorialGroupingPageViewModel = EditorialGroupingPageViewModel.this;
            MediaEntity mediaEntity = null;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String strM15595d = editorialGroupingPageViewModel.groupingId;
                if (strM15595d == null) {
                    strM15595d = UtilsKt.m15595d(editorialGroupingPageViewModel.groupingUrl, editorialGroupingPageViewModel.groupingId);
                }
                if (strM15595d != null) {
                    MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                    builder.withGroup(MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID, strM15595d);
                    MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                    MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                    HashMap mapM10230a = C7742r.m10230a(C10086y.f36820a);
                    this.f44470a = 1;
                    obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM10230a, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    mediaApiResponse = null;
                }
                C12439a.a aVar = C12439a.f44494a;
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    mediaEntity = (MediaEntity) C10075n.m14359S(data);
                }
                C12439a.a.m16366b(aVar, mediaEntity, new C18883a(), editorialGroupingPageViewModel.getInternalGroupingsLiveResult(), editorialGroupingPageViewModel.getInternalExtrasLiveResult(), 16);
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            mediaApiResponse = (MediaApiResponse) obj;
            C12439a.a aVar2 = C12439a.f44494a;
            if (mediaApiResponse != null) {
                mediaEntity = (MediaEntity) C10075n.m14359S(data);
            }
            C12439a.a.m16366b(aVar2, mediaEntity, new C18883a(), editorialGroupingPageViewModel.getInternalGroupingsLiveResult(), editorialGroupingPageViewModel.getInternalExtrasLiveResult(), 16);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorialGroupingPageViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.epoxyBundle = C8535l.m11031b(new C5061g(3));
        this.internalGroupingsObs = new C7743s();
        this.internalGroupingsLiveResult = C8535l.m11031b(new C7744t(this, 0));
        this.internalExtrasLiveResult = C8535l.m11031b(new C5064j(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle epoxyBundle_delegate$lambda$0() {
        return new Bundle();
    }

    private final Bundle getEpoxyBundle() {
        return (Bundle) this.epoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C7739o0> getInternalExtrasLiveResult() {
        return (MutableLiveData) this.internalExtrasLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<List<EditorialElement>>> getInternalGroupingsLiveResult() {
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

    public final AbstractC9138H<C7739o0> getExtrasLiveResult() {
        return getInternalExtrasLiveResult();
    }

    public final AbstractC9138H<C11590T0<List<EditorialElement>>> getGroupingsLiveResult() {
        return getInternalGroupingsLiveResult();
    }

    /* JADX INFO: renamed from: getPageTitle, reason: from getter */
    public final String getGroupingPageTitle() {
        return this.groupingPageTitle;
    }

    public final AbstractC9138H<C11590T0<List<EditorialElement>>> loadGroupingsPageResponse() {
        C12426b c12426b = new C12426b(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c12426b), null, new C12427c(null), 2);
        return getGroupingsLiveResult();
    }

    @Override // androidx.lifecycle.AbstractC9159b0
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
