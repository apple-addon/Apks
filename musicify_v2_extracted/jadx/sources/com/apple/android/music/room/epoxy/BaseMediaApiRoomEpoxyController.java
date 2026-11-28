package com.apple.android.music.room.epoxy;

import C3.C0993k;
import Kh.o;
import L0.p;
import Sh.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.M;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C3590f1;
import com.apple.android.music.common.D0;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.utils.C4175t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import ya.k;
import ya.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 8*\u0004\b\u0000\u0010\u000120\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u00030\u00022\u00020\b:\u00019B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00028\u00002(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010\"\u001a\u00020\u000f2\n\u0010!\u001a\u00060\u001fj\u0002` H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0004H\u0004¢\u0006\u0004\b&\u0010'R \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103RF\u00106\u001a2\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "T", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lya/l;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "mViewModel", "Lya/k;", "mAccumulatorFactory", "<init>", "(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V", "", "rebuildModels", "()V", "data1", "data2", "setData", "(Ljava/lang/Object;Ljava/util/Map;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "listenToMediaLibraryState", "pageTitle", "buildTitleModel", "(Ljava/lang/String;)V", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "getMViewModel", "()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lya/k;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LAh/a;", "mCompDisposable$delegate", "Lai/k;", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "Lkotlin/Pair;", "mCurrentData", "Lkotlin/Pair;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomEpoxyController<T> extends Typed2EpoxyController<T, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>>> implements l {
    public static final int $stable = 8;
    private static final String TAG = "BaseMediaApiRoomEpoxyController";
    private final k mAccumulatorFactory;

    /* JADX INFO: renamed from: mCompDisposable$delegate, reason: from kotlin metadata */
    private final p020ai.k mCompDisposable;
    private Pair<? extends T, ? extends Map<String, ? extends List<C4175t0<String, SocialProfile>>>> mCurrentData;
    private final BaseMediaApiRoomViewModel<T> mViewModel;
    private final M mVisibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a<MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f48626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseMediaApiRoomEpoxyController<T> f48627c;

        public c(BaseMediaApiRoomEpoxyController<T> baseMediaApiRoomEpoxyController) {
            this.f48627c = baseMediaApiRoomEpoxyController;
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f48626b) {
                return;
            }
            String unused = BaseMediaApiRoomEpoxyController.TAG;
        }

        @Override // p522zh.k
        public final void c(Object obj) {
            MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
            kotlin.jvm.internal.l.g(state, "state");
            if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
                this.f48626b = true;
                String unused = BaseMediaApiRoomEpoxyController.TAG;
                this.f48627c.getMViewModel().reload();
                dispose();
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            String unused = BaseMediaApiRoomEpoxyController.TAG;
            e10.getMessage();
        }
    }

    public BaseMediaApiRoomEpoxyController(BaseMediaApiRoomViewModel<T> mViewModel, k mAccumulatorFactory) {
        kotlin.jvm.internal.l.g(mViewModel, "mViewModel");
        kotlin.jvm.internal.l.g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mViewModel = mViewModel;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.mVisibilityTracker = new p054c8.b(new p054c8.c());
        this.mCompDisposable = p020ai.l.b(new p(7));
    }

    private final Ah.a getMCompDisposable() {
        return (Ah.a) this.mCompDisposable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.a mCompDisposable_delegate$lambda$0() {
        return new Ah.a();
    }

    private final void rebuildModels() {
        Pair<? extends T, ? extends Map<String, ? extends List<C4175t0<String, SocialProfile>>>> pair = this.mCurrentData;
        if (pair != null) {
            setData2((Object) pair.component1(), pair.component2());
        }
    }

    public final void buildTitleModel(String pageTitle) {
        kotlin.jvm.internal.l.g(pageTitle, "pageTitle");
        C3590f1 c3590f1 = new C3590f1();
        c3590f1.q("pageTitle:", pageTitle);
        c3590f1.t();
        c3590f1.f43098k = pageTitle;
        c3590f1.f37599h = new b();
        add(c3590f1);
    }

    public final BaseMediaApiRoomViewModel<T> getMViewModel() {
        return this.mViewModel;
    }

    public final void listenToMediaLibraryState() {
        getMCompDisposable().d();
        o oVarL = F9.o.l(null, new c(this));
        C0993k c0993k = new C0993k();
        TAG.getClass();
        getMCompDisposable().c(oVarL.j(c0993k, new D0().a()));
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
        getMCompDisposable().d();
        removeModelBuildListener(this.mAccumulatorFactory.f85151e);
        this.mVisibilityTracker.c(recyclerView);
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(RuntimeException exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void setData(Object obj, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map) {
        setData2(obj, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map);
    }

    @Override // ya.l
    public void setPlaybackState(C3882a state) {
        kotlin.jvm.internal.l.g(state, "state");
        k kVar = this.mAccumulatorFactory;
        kVar.getClass();
        C3882a c3882a = kVar.f85152f;
        kVar.f85152f = state;
        if (state.e(c3882a)) {
            rebuildModels();
        }
    }

    /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
    public void setData2(T data1, Map<String, ? extends List<C4175t0<String, SocialProfile>>> data2) {
        this.mCurrentData = new Pair<>(data1, data2);
        super.setData((Object) data1, data2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
