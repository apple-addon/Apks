package com.apple.android.music.room.epoxy;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.InterfaceC10405X;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.apple.android.music.C12376f1;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.utils.C15588t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p201J9.InterfaceC2854a;
import p524Z6.InterfaceC8239f;
import p579c8.C10151b;
import p579c8.C10152c;
import p828q7.C21865i;
import p973ya.C25359k;
import p973ya.C25361m;
import p973ya.C25368t;
import p973ya.InterfaceC25360l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002@AB)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00102\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00102\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105RD\u00109\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u000108070\u0019\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lya/l;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", LookupType.ITEM, "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "LZ6/f;", "dataSource", "updateViewController", "(LZ6/f;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "requestModelsVisibilityCheck", "()V", "Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "Lya/t;", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Lcom/apple/android/music/common/t0;", "mViewCtrl", "Lcom/apple/android/music/common/t0;", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "Ljava/util/Map;", "getBadgingMap", "()Ljava/util/Map;", "setBadgingMap", "(Ljava/util/Map;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PaginatedPathRoomEpoxyController extends PagedListEpoxyController<MediaEntity> implements InterfaceC25360l {
    public static final int $stable = 8;
    private static final String TAG = "PaginatedPathRoomEpoxyController";
    private Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap;
    private final C25368t mAccumulatorFactory;
    private final C11950t0 mViewCtrl;
    private final C10395M mVisibilityTracker;
    private final String pageTitle;
    private final PaginatedPathRoomViewModel viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14574b implements InterfaceC10405X {

        /* JADX INFO: renamed from: a */
        public AbstractC10432l f49989a;

        @Override // com.airbnb.epoxy.InterfaceC10405X
        public final void add(AbstractC10469w<?> abstractC10469w) {
            this.f49989a = (AbstractC10432l) abstractC10469w;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginatedPathRoomEpoxyController(Context ctx, PaginatedPathRoomViewModel viewModel, C25368t mAccumulatorFactory, String str) {
        super(null, null, null, 7, null);
        C19981l.m26525g(ctx, "ctx");
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(mAccumulatorFactory, "mAccumulatorFactory");
        this.viewModel = viewModel;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
        this.mVisibilityTracker = new C10151b(new C10152c());
        this.mViewCtrl = new C11950t0(ctx, null);
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(List<? extends AbstractC10469w<?>> models) {
        C19981l.m26525g(models, "models");
        String str = this.pageTitle;
        if (str != null && !C1708A.m2860Q(str)) {
            C12376f1 c12376f1 = new C12376f1();
            c12376f1.m14989q("pageTitle:", this.pageTitle);
            String str2 = this.pageTitle;
            c12376f1.m14991t();
            c12376f1.f44311k = str2;
            c12376f1.f38188h = new C14575c();
            add(c12376f1);
        }
        this.mAccumulatorFactory.f87047i = getModelCountBuiltSoFar();
        super.addModels(models);
    }

    public final Map<String, List<C15588t0<String, SocialProfile>>> getBadgingMap() {
        return this.badgingMap;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C25359k.a aVar = this.mAccumulatorFactory.f87043e;
        removeModelBuildListener(aVar);
        addModelBuildListener(aVar);
        this.mVisibilityTracker.mo14697c(recyclerView);
        this.mVisibilityTracker.mo14696a(recyclerView);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mAccumulatorFactory.f87043e);
        this.mVisibilityTracker.mo14697c(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onExceptionSwallowed(RuntimeException exception) {
        C19981l.m26525g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void requestModelsVisibilityCheck() {
        this.mVisibilityTracker.m14899b();
        this.mVisibilityTracker.m14900d(true);
    }

    public final void setBadgingMap(Map<String, ? extends List<C15588t0<String, SocialProfile>>> map) {
        this.badgingMap = map;
    }

    @Override // p973ya.InterfaceC25360l
    public void setPlaybackState(C13641a state) {
        C19981l.m26525g(state, "state");
        C25368t c25368t = this.mAccumulatorFactory;
        c25368t.getClass();
        C13641a c13641a = c25368t.f87044f;
        c25368t.f87044f = state;
        if (state.m17281e(c13641a)) {
            requestForcedModelBuild();
        }
    }

    public final void updateViewController(InterfaceC8239f dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.mViewCtrl.f42887a = dataSource;
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public AbstractC10469w<?> buildItemModel(int currentPosition, MediaEntity item) {
        if (item == null) {
            new Throwable();
            C21865i c21865i = new C21865i();
            c21865i.m14988p(this.mAccumulatorFactory.m31387a(item));
            return c21865i;
        }
        int i10 = getAdapter().f38124l;
        getSpanCount();
        item.getTitle();
        boolean z10 = getAdapter().f38124l > currentPosition;
        C14574b c14574b = new C14574b();
        C25368t c25368t = this.mAccumulatorFactory;
        if (getSpanCount() != 1 && z10) {
            currentPosition = getSpanSizeLookup().m13367d(currentPosition, getSpanCount());
        }
        int i11 = currentPosition;
        C11950t0 viewCtrl = this.mViewCtrl;
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map = this.badgingMap;
        boolean isAddMusicMode = this.viewModel.getIsAddMusicMode();
        c25368t.getClass();
        C19981l.m26525g(viewCtrl, "viewCtrl");
        InterfaceC2854a interfaceC2854a = c25368t.f87078m;
        if (interfaceC2854a != null) {
            viewCtrl.f42888b = interfaceC2854a;
        }
        boolean zBooleanValue = ((Boolean) new C25361m(c25368t, item, viewCtrl, map, null, i11, isAddMusicMode).invoke(c14574b)).booleanValue();
        if (!zBooleanValue) {
            item.getType();
            item.getId();
            new UnsupportedOperationException();
        }
        AbstractC10432l abstractC10432l = c14574b.f49989a;
        if (abstractC10432l != null) {
            return abstractC10432l;
        }
        if (zBooleanValue) {
            item.getTitle();
            Objects.toString(item.getAttributes());
            new Throwable();
        }
        C21865i c21865i2 = new C21865i();
        c21865i2.m14988p(this.mAccumulatorFactory.m31387a(item));
        return c21865i2;
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14575c implements AbstractC10469w.b {
        @Override // com.airbnb.epoxy.AbstractC10469w.b
        /* JADX INFO: renamed from: b */
        public final int mo13b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
