package com.apple.android.music.common;

import Nj.C1699g;
import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0010\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R%\u0010'\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0\u00168\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010$R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00168\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010$R%\u0010,\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010!0!0\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010$R%\u0010.\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010)0)0\u00168\u0006¢\u0006\f\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010$R%\u00100\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b0\u0010$R%\u00101\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b1\u0010$R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010$R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u0010$R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010$R\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00168\u0006¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010$R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00168\u0006¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010$R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020?0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/apple/android/music/common/MainActivityViewModel;", "Lcom/apple/android/music/common/SystemBarsAwareViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "", "condition", "", "addInitializationCondition", "(Landroidx/lifecycle/H;)V", "onConsumptionOnlyResolved", "()V", "requestPlayerSheetCollapse", "requestPlayerSheetExpand", "com/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1", "initializationConditionObserver", "Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;", "", "initializationConditions", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "_liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/MutableLiveData;", "liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/H;", "getLiveIsConsumptionOnlyResolved", "()Landroidx/lifecycle/H;", "value", "isInitializationComplete", "Z", "()Z", "", "actionBarTitleTranslationY", "getActionBarTitleTranslationY", "()Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "actionBarTitleColor", "getActionBarTitleColor", "", "actionBarTitle", "getActionBarTitle", "actionBarMainTitleTextSize", "getActionBarMainTitleTextSize", "libraryTabName", "getLibraryTabName", "isTopGradientVisible", "isBottomGradientVisible", "musicContentContainerGradientsBaseColor", "getMusicContentContainerGradientsBaseColor", "musicContentContainerTopGradientOverlayColor", "getMusicContentContainerTopGradientOverlayColor", "musicContentContainerBottomGradientOverlayColor", "getMusicContentContainerBottomGradientOverlayColor", "LBa/l0;", "floatingElementColorScheme", "getFloatingElementColorScheme", "Lcom/apple/android/music/viewmodel/h;", "systemBarAppearance", "getSystemBarAppearance", "LQj/i0;", "Lcom/apple/android/music/common/MainActivityViewModel$b;", "mutablePlayerSheetSignalChannel", "LQj/i0;", "LQj/n0;", "playerSheetSignalChannel", "LQj/n0;", "getPlayerSheetSignalChannel", "()LQj/n0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivityViewModel extends SystemBarsAwareViewModel {
    public static final int $stable = 8;
    private static final String TAG = "MainActivityViewModel";
    private final MutableLiveData<Boolean> _liveIsConsumptionOnlyResolved;
    private final MutableLiveData<Float> actionBarMainTitleTextSize;
    private final MutableLiveData<String> actionBarTitle;
    private final MutableLiveData<Integer> actionBarTitleColor;
    private final MutableLiveData<Float> actionBarTitleTranslationY;
    private final MutableLiveData<Ba.l0> floatingElementColorScheme;
    private final MainActivityViewModel$initializationConditionObserver$1 initializationConditionObserver;
    private final List<androidx.lifecycle.H<Boolean>> initializationConditions;
    private final MutableLiveData<Boolean> isBottomGradientVisible;
    private boolean isInitializationComplete;
    private final MutableLiveData<Boolean> isTopGradientVisible;
    private final MutableLiveData<String> libraryTabName;
    private final androidx.lifecycle.H<Boolean> liveIsConsumptionOnlyResolved;
    private final MutableLiveData<Integer> musicContentContainerBottomGradientOverlayColor;
    private final MutableLiveData<Integer> musicContentContainerGradientsBaseColor;
    private final MutableLiveData<Integer> musicContentContainerTopGradientOverlayColor;
    private final Qj.i0<b> mutablePlayerSheetSignalChannel;
    private final Qj.n0<b> playerSheetSignalChannel;
    private final MutableLiveData<com.apple.android.music.viewmodel.h> systemBarAppearance;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b COLLAPSE;
        public static final b EXPAND;

        static {
            b bVar = new b("EXPAND", 0);
            EXPAND = bVar;
            b bVar2 = new b("COLLAPSE", 1);
            COLLAPSE = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetCollapse$1", f = "MainActivityViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40545a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivityViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40545a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qj.i0 i0Var = MainActivityViewModel.this.mutablePlayerSheetSignalChannel;
                b bVar = b.COLLAPSE;
                this.f40545a = 1;
                if (i0Var.emit(bVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetExpand$1", f = "MainActivityViewModel.kt", l = {BR.fullName}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40547a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivityViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40547a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qj.i0 i0Var = MainActivityViewModel.this.mutablePlayerSheetSignalChannel;
                b bVar = b.EXPAND;
                this.f40547a = 1;
                if (i0Var.emit(bVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1] */
    public MainActivityViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.initializationConditionObserver = new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1
            @Override // androidx.lifecycle.K
            public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
                onChanged(bool.booleanValue());
            }

            public void onChanged(boolean value) {
                Iterator it = this.this$0.initializationConditions.iterator();
                while (it.hasNext()) {
                    if (!kotlin.jvm.internal.l.c(((androidx.lifecycle.H) it.next()).getValue(), Boolean.TRUE)) {
                        return;
                    }
                }
                this.this$0.isInitializationComplete = true;
                Iterator it2 = this.this$0.initializationConditions.iterator();
                while (it2.hasNext()) {
                    ((androidx.lifecycle.H) it2.next()).removeObserver(this);
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.H) it.next()).observeForever(this.initializationConditionObserver);
        }
        this.initializationConditions = arrayList;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._liveIsConsumptionOnlyResolved = mutableLiveData;
        this.liveIsConsumptionOnlyResolved = mutableLiveData;
        this.actionBarTitleTranslationY = new MutableLiveData<>();
        this.actionBarTitleColor = new MutableLiveData<>(Integer.valueOf(application.getApplicationContext().getColor(R.color.label_color)));
        this.actionBarTitle = new MutableLiveData<>();
        this.actionBarMainTitleTextSize = new MutableLiveData<>(Float.valueOf(application.getApplicationContext().getResources().getDimension(R.dimen.toolbar_text_size)));
        this.libraryTabName = new MutableLiveData<>(EnumC3570z.LIBRARY.p());
        Boolean bool = Boolean.TRUE;
        this.isTopGradientVisible = new MutableLiveData<>(bool);
        this.isBottomGradientVisible = new MutableLiveData<>(bool);
        this.musicContentContainerGradientsBaseColor = new MutableLiveData<>();
        this.musicContentContainerTopGradientOverlayColor = new MutableLiveData<>();
        this.musicContentContainerBottomGradientOverlayColor = new MutableLiveData<>();
        this.floatingElementColorScheme = new MutableLiveData<>();
        this.systemBarAppearance = new MutableLiveData<>();
        Qj.o0 o0VarB = Qj.q0.b(0, 0, null, 7);
        this.mutablePlayerSheetSignalChannel = o0VarB;
        this.playerSheetSignalChannel = com.apple.android.music.library3.Q0.e(o0VarB);
    }

    public final void addInitializationCondition(androidx.lifecycle.H<Boolean> condition) {
        kotlin.jvm.internal.l.g(condition, "condition");
        condition.observeForever(this.initializationConditionObserver);
        this.initializationConditions.add(condition);
    }

    public final MutableLiveData<Float> getActionBarMainTitleTextSize() {
        return this.actionBarMainTitleTextSize;
    }

    public final MutableLiveData<String> getActionBarTitle() {
        return this.actionBarTitle;
    }

    public final MutableLiveData<Integer> getActionBarTitleColor() {
        return this.actionBarTitleColor;
    }

    public final MutableLiveData<Float> getActionBarTitleTranslationY() {
        return this.actionBarTitleTranslationY;
    }

    public final MutableLiveData<Ba.l0> getFloatingElementColorScheme() {
        return this.floatingElementColorScheme;
    }

    public final MutableLiveData<String> getLibraryTabName() {
        return this.libraryTabName;
    }

    public final androidx.lifecycle.H<Boolean> getLiveIsConsumptionOnlyResolved() {
        return this.liveIsConsumptionOnlyResolved;
    }

    public final MutableLiveData<Integer> getMusicContentContainerBottomGradientOverlayColor() {
        return this.musicContentContainerBottomGradientOverlayColor;
    }

    public final MutableLiveData<Integer> getMusicContentContainerGradientsBaseColor() {
        return this.musicContentContainerGradientsBaseColor;
    }

    public final MutableLiveData<Integer> getMusicContentContainerTopGradientOverlayColor() {
        return this.musicContentContainerTopGradientOverlayColor;
    }

    public final Qj.n0<b> getPlayerSheetSignalChannel() {
        return this.playerSheetSignalChannel;
    }

    public final MutableLiveData<com.apple.android.music.viewmodel.h> getSystemBarAppearance() {
        return this.systemBarAppearance;
    }

    public final MutableLiveData<Boolean> isBottomGradientVisible() {
        return this.isBottomGradientVisible;
    }

    /* JADX INFO: renamed from: isInitializationComplete, reason: from getter */
    public final boolean getIsInitializationComplete() {
        return this.isInitializationComplete;
    }

    public final MutableLiveData<Boolean> isTopGradientVisible() {
        return this.isTopGradientVisible;
    }

    public final void onConsumptionOnlyResolved() {
        this._liveIsConsumptionOnlyResolved.setValue(Boolean.TRUE);
    }

    public final void requestPlayerSheetCollapse() {
        C1699g.c(androidx.lifecycle.c0.a(this), null, null, new c(null), 3);
    }

    public final void requestPlayerSheetExpand() {
        C1699g.c(androidx.lifecycle.c0.a(this), null, null, new d(null), 3);
    }
}
