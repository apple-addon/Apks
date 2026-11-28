package com.apple.android.music.room.epoxy;

import Gj.A;
import J9.a;
import Z6.f;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.M;
import com.airbnb.epoxy.X;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.apple.android.music.C3590f1;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.utils.C4175t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import p337q7.i;
import ya.k;
import ya.l;
import ya.m;
import ya.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002@AB)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00102\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00102\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105RD\u00109\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u000108070\u0019\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lya/l;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", LookupType.ITEM, "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "LZ6/f;", "dataSource", "updateViewController", "(LZ6/f;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "requestModelsVisibilityCheck", "()V", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "Lya/t;", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Lcom/apple/android/music/common/t0;", "mViewCtrl", "Lcom/apple/android/music/common/t0;", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "Ljava/util/Map;", "getBadgingMap", "()Ljava/util/Map;", "setBadgingMap", "(Ljava/util/Map;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginatedPathRoomEpoxyController extends PagedListEpoxyController<MediaEntity> implements l {
    public static final int $stable = 8;
    private static final String TAG = "PaginatedPathRoomEpoxyController";
    private Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap;
    private final t mAccumulatorFactory;
    private final C3492t0 mViewCtrl;
    private final M mVisibilityTracker;
    private final String pageTitle;
    private final PaginatedPathRoomViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AbstractC3235l f48628a;

        @Override // com.airbnb.epoxy.X
        public final void add(AbstractC3245w<?> abstractC3245w) {
            this.f48628a = (AbstractC3235l) abstractC3245w;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginatedPathRoomEpoxyController(Context ctx, PaginatedPathRoomViewModel viewModel, t mAccumulatorFactory, String str) {
        super(null, null, null, 7, null);
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        kotlin.jvm.internal.l.g(mAccumulatorFactory, "mAccumulatorFactory");
        this.viewModel = viewModel;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
        this.mVisibilityTracker = new p054c8.b(new p054c8.c());
        this.mViewCtrl = new C3492t0(ctx, null);
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(List<? extends AbstractC3245w<?>> models) {
        kotlin.jvm.internal.l.g(models, "models");
        String str = this.pageTitle;
        if (str != null && !A.Q(str)) {
            C3590f1 c3590f1 = new C3590f1();
            c3590f1.q("pageTitle:", this.pageTitle);
            String str2 = this.pageTitle;
            c3590f1.t();
            c3590f1.f43098k = str2;
            c3590f1.f37599h = new c();
            add(c3590f1);
        }
        this.mAccumulatorFactory.f85155i = getModelCountBuiltSoFar();
        super.addModels(models);
    }

    public final Map<String, List<C4175t0<String, SocialProfile>>> getBadgingMap() {
        return this.badgingMap;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        k.a aVar = this.mAccumulatorFactory.f85151e;
        removeModelBuildListener(aVar);
        addModelBuildListener(aVar);
        this.mVisibilityTracker.c(recyclerView);
        this.mVisibilityTracker.a(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mAccumulatorFactory.f85151e);
        this.mVisibilityTracker.c(recyclerView);
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(RuntimeException exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void requestModelsVisibilityCheck() {
        this.mVisibilityTracker.b();
        this.mVisibilityTracker.d(true);
    }

    public final void setBadgingMap(Map<String, ? extends List<C4175t0<String, SocialProfile>>> map) {
        this.badgingMap = map;
    }

    @Override // ya.l
    public void setPlaybackState(C3882a state) {
        kotlin.jvm.internal.l.g(state, "state");
        t tVar = this.mAccumulatorFactory;
        tVar.getClass();
        C3882a c3882a = tVar.f85152f;
        tVar.f85152f = state;
        if (state.e(c3882a)) {
            requestForcedModelBuild();
        }
    }

    public final void updateViewController(f dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.mViewCtrl.f41694a = dataSource;
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public AbstractC3245w<?> buildItemModel(int currentPosition, MediaEntity item) {
        if (item == null) {
            new Throwable();
            i iVar = new i();
            iVar.p(this.mAccumulatorFactory.a(item));
            return iVar;
        }
        int i10 = getAdapter().l;
        getSpanCount();
        item.getTitle();
        boolean z10 = getAdapter().l > currentPosition;
        b bVar = new b();
        t tVar = this.mAccumulatorFactory;
        if (getSpanCount() != 1 && z10) {
            currentPosition = getSpanSizeLookup().d(currentPosition, getSpanCount());
        }
        int i11 = currentPosition;
        C3492t0 viewCtrl = this.mViewCtrl;
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map = this.badgingMap;
        boolean isAddMusicMode = this.viewModel.getIsAddMusicMode();
        tVar.getClass();
        kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
        a aVar = tVar.f85185m;
        if (aVar != null) {
            viewCtrl.f41695b = aVar;
        }
        boolean zBooleanValue = ((Boolean) new m(tVar, item, viewCtrl, map, null, i11, isAddMusicMode).invoke(bVar)).booleanValue();
        if (!zBooleanValue) {
            item.getType();
            item.getId();
            new UnsupportedOperationException();
        }
        AbstractC3235l abstractC3235l = bVar.f48628a;
        if (abstractC3235l != null) {
            return abstractC3235l;
        }
        if (zBooleanValue) {
            item.getTitle();
            Objects.toString(item.getAttributes());
            new Throwable();
        }
        i iVar2 = new i();
        iVar2.p(this.mAccumulatorFactory.a(item));
        return iVar2;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
