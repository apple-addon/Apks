package com.apple.android.music.room.epoxy;

import ai.C8535l;
import ai.InterfaceC8534k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C12376f1;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.utils.C15588t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p047C3.C0532k;
import p118F9.C1369o;
import p230Kh.C3334o;
import p234L0.C3423p;
import p394Sh.AbstractC6205a;
import p579c8.C10151b;
import p579c8.C10152c;
import p973ya.C25359k;
import p973ya.InterfaceC25360l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 8*\u0004\b\u0000\u0010\u000120\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u00030\u00022\u00020\b:\u00019B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00028\u00002(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0015¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010\"\u001a\u00020\u000f2\n\u0010!\u001a\u00060\u001fj\u0002` H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0004H\u0004¢\u0006\u0004\b&\u0010'R \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103RF\u00106\u001a2\u0012\u0004\u0012\u00028\u0000\u0012&\u0012$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0018\u00010\u0003\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, m26487d2 = {"Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "T", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lya/l;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "mViewModel", "Lya/k;", "mAccumulatorFactory", "<init>", "(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V", "", "rebuildModels", "()V", "data1", "data2", "setData", "(Ljava/lang/Object;Ljava/util/Map;)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "listenToMediaLibraryState", "pageTitle", "buildTitleModel", "(Ljava/lang/String;)V", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "getMViewModel", "()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lya/k;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LAh/a;", "mCompDisposable$delegate", "Lai/k;", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "Lkotlin/Pair;", "mCurrentData", "Lkotlin/Pair;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseMediaApiRoomEpoxyController<T> extends Typed2EpoxyController<T, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>>> implements InterfaceC25360l {
    public static final int $stable = 8;
    private static final String TAG = "BaseMediaApiRoomEpoxyController";
    private final C25359k mAccumulatorFactory;

    /* JADX INFO: renamed from: mCompDisposable$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mCompDisposable;
    private Pair<? extends T, ? extends Map<String, ? extends List<C15588t0<String, SocialProfile>>>> mCurrentData;
    private final BaseMediaApiRoomViewModel<T> mViewModel;
    private final C10395M mVisibilityTracker;

    /* JADX INFO: renamed from: com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14572c extends AbstractC6205a<MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b */
        public boolean f49987b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseMediaApiRoomEpoxyController<T> f49988c;

        public C14572c(BaseMediaApiRoomEpoxyController<T> baseMediaApiRoomEpoxyController) {
            this.f49988c = baseMediaApiRoomEpoxyController;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f49987b) {
                return;
            }
            String unused = BaseMediaApiRoomEpoxyController.TAG;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
            C19981l.m26525g(state, "state");
            if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
                this.f49987b = true;
                String unused = BaseMediaApiRoomEpoxyController.TAG;
                this.f49988c.getMViewModel().reload();
                dispose();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            String unused = BaseMediaApiRoomEpoxyController.TAG;
            e10.getMessage();
        }
    }

    public BaseMediaApiRoomEpoxyController(BaseMediaApiRoomViewModel<T> mViewModel, C25359k mAccumulatorFactory) {
        C19981l.m26525g(mViewModel, "mViewModel");
        C19981l.m26525g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mViewModel = mViewModel;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.mVisibilityTracker = new C10151b(new C10152c());
        this.mCompDisposable = C8535l.m11031b(new C3423p(7));
    }

    private final C0135a getMCompDisposable() {
        return (C0135a) this.mCompDisposable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0135a mCompDisposable_delegate$lambda$0() {
        return new C0135a();
    }

    private final void rebuildModels() {
        Pair<? extends T, ? extends Map<String, ? extends List<C15588t0<String, SocialProfile>>>> pair = this.mCurrentData;
        if (pair != null) {
            setData2((Object) pair.component1(), pair.component2());
        }
    }

    public final void buildTitleModel(String pageTitle) {
        C19981l.m26525g(pageTitle, "pageTitle");
        C12376f1 c12376f1 = new C12376f1();
        c12376f1.m14989q("pageTitle:", pageTitle);
        c12376f1.m14991t();
        c12376f1.f44311k = pageTitle;
        c12376f1.f38188h = new C14571b();
        add(c12376f1);
    }

    public final BaseMediaApiRoomViewModel<T> getMViewModel() {
        return this.mViewModel;
    }

    public final void listenToMediaLibraryState() {
        getMCompDisposable().m317d();
        C3334o c3334oM2315l = C1369o.m2315l(null, new C14572c(this));
        C0532k c0532k = new C0532k();
        TAG.getClass();
        getMCompDisposable().mo316c(c3334oM2315l.m32279j(c0532k, new C11497D0().m15767a()));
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
        getMCompDisposable().m317d();
        removeModelBuildListener(this.mAccumulatorFactory.f87043e);
        this.mVisibilityTracker.mo14697c(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onExceptionSwallowed(RuntimeException exception) {
        C19981l.m26525g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void setData(Object obj, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map) {
        setData2(obj, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map);
    }

    @Override // p973ya.InterfaceC25360l
    public void setPlaybackState(C13641a state) {
        C19981l.m26525g(state, "state");
        C25359k c25359k = this.mAccumulatorFactory;
        c25359k.getClass();
        C13641a c13641a = c25359k.f87044f;
        c25359k.f87044f = state;
        if (state.m17281e(c13641a)) {
            rebuildModels();
        }
    }

    /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
    public void setData2(T data1, Map<String, ? extends List<C15588t0<String, SocialProfile>>> data2) {
        this.mCurrentData = new Pair<>(data1, data2);
        super.setData((Object) data1, data2);
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14571b implements AbstractC10469w.b {
        @Override // com.airbnb.epoxy.AbstractC10469w.b
        /* JADX INFO: renamed from: b */
        public final int mo13b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
