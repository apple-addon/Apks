package com.apple.android.music.common;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0326l0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4879n0;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0010\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R%\u0010'\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0\u00168\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010$R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00168\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010$R%\u0010,\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010!0!0\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010$R%\u0010.\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010)0)0\u00168\u0006¢\u0006\f\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010$R%\u00100\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b0\u0010$R%\u00101\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b1\u0010$R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010$R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u0010$R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010$R\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00168\u0006¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010$R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00168\u0006¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010$R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020?0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, m26487d2 = {"Lcom/apple/android/music/common/MainActivityViewModel;", "Lcom/apple/android/music/common/SystemBarsAwareViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "", "condition", "", "addInitializationCondition", "(Landroidx/lifecycle/H;)V", "onConsumptionOnlyResolved", "()V", "requestPlayerSheetCollapse", "requestPlayerSheetExpand", "com/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1", "initializationConditionObserver", "Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;", "", "initializationConditions", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "_liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/MutableLiveData;", "liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/H;", "getLiveIsConsumptionOnlyResolved", "()Landroidx/lifecycle/H;", "value", "isInitializationComplete", "Z", "()Z", "", "actionBarTitleTranslationY", "getActionBarTitleTranslationY", "()Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "actionBarTitleColor", "getActionBarTitleColor", "", "actionBarTitle", "getActionBarTitle", "actionBarMainTitleTextSize", "getActionBarMainTitleTextSize", "libraryTabName", "getLibraryTabName", "isTopGradientVisible", "isBottomGradientVisible", "musicContentContainerGradientsBaseColor", "getMusicContentContainerGradientsBaseColor", "musicContentContainerTopGradientOverlayColor", "getMusicContentContainerTopGradientOverlayColor", "musicContentContainerBottomGradientOverlayColor", "getMusicContentContainerBottomGradientOverlayColor", "LBa/l0;", "floatingElementColorScheme", "getFloatingElementColorScheme", "Lcom/apple/android/music/viewmodel/h;", "systemBarAppearance", "getSystemBarAppearance", "LQj/i0;", "Lcom/apple/android/music/common/MainActivityViewModel$b;", "mutablePlayerSheetSignalChannel", "LQj/i0;", "LQj/n0;", "playerSheetSignalChannel", "LQj/n0;", "getPlayerSheetSignalChannel", "()LQj/n0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MainActivityViewModel extends SystemBarsAwareViewModel {
    public static final int $stable = 8;
    private static final String TAG = "MainActivityViewModel";
    private final MutableLiveData<Boolean> _liveIsConsumptionOnlyResolved;
    private final MutableLiveData<Float> actionBarMainTitleTextSize;
    private final MutableLiveData<String> actionBarTitle;
    private final MutableLiveData<Integer> actionBarTitleColor;
    private final MutableLiveData<Float> actionBarTitleTranslationY;
    private final MutableLiveData<C0326l0> floatingElementColorScheme;
    private final MainActivityViewModel$initializationConditionObserver$1 initializationConditionObserver;
    private final List<AbstractC9138H<Boolean>> initializationConditions;
    private final MutableLiveData<Boolean> isBottomGradientVisible;
    private boolean isInitializationComplete;
    private final MutableLiveData<Boolean> isTopGradientVisible;
    private final MutableLiveData<String> libraryTabName;
    private final AbstractC9138H<Boolean> liveIsConsumptionOnlyResolved;
    private final MutableLiveData<Integer> musicContentContainerBottomGradientOverlayColor;
    private final MutableLiveData<Integer> musicContentContainerGradientsBaseColor;
    private final MutableLiveData<Integer> musicContentContainerTopGradientOverlayColor;
    private final InterfaceC4869i0<EnumC11538b> mutablePlayerSheetSignalChannel;
    private final InterfaceC4879n0<EnumC11538b> playerSheetSignalChannel;
    private final MutableLiveData<EnumC15621h> systemBarAppearance;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivityViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC11538b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC11538b[] $VALUES;
        public static final EnumC11538b COLLAPSE;
        public static final EnumC11538b EXPAND;

        static {
            EnumC11538b enumC11538b = new EnumC11538b("EXPAND", 0);
            EXPAND = enumC11538b;
            EnumC11538b enumC11538b2 = new EnumC11538b("COLLAPSE", 1);
            COLLAPSE = enumC11538b2;
            EnumC11538b[] enumC11538bArr = {enumC11538b, enumC11538b2};
            $VALUES = enumC11538bArr;
            $ENTRIES = C17167h0.m21477e(enumC11538bArr);
        }

        public EnumC11538b() {
            throw null;
        }

        public static EnumC11538b valueOf(String str) {
            return (EnumC11538b) Enum.valueOf(EnumC11538b.class, str);
        }

        public static EnumC11538b[] values() {
            return (EnumC11538b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivityViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetCollapse$1", m24904f = "MainActivityViewModel.kt", m24905l = {142}, m24906m = "invokeSuspend")
    public static final class C11539c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41731a;

        public C11539c(Continuation<? super C11539c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivityViewModel.this.new C11539c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11539c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41731a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = MainActivityViewModel.this.mutablePlayerSheetSignalChannel;
                EnumC11538b enumC11538b = EnumC11538b.COLLAPSE;
                this.f41731a = 1;
                if (interfaceC4869i0.emit(enumC11538b, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.MainActivityViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetExpand$1", m24904f = "MainActivityViewModel.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class C11540d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41733a;

        public C11540d(Continuation<? super C11540d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivityViewModel.this.new C11540d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11540d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41733a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = MainActivityViewModel.this.mutablePlayerSheetSignalChannel;
                EnumC11538b enumC11538b = EnumC11538b.EXPAND;
                this.f41733a = 1;
                if (interfaceC4869i0.emit(enumC11538b, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1] */
    public MainActivityViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.initializationConditionObserver = new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
                onChanged(bool.booleanValue());
            }

            public void onChanged(boolean value) {
                Iterator it = this.this$0.initializationConditions.iterator();
                while (it.hasNext()) {
                    if (!C19981l.m26521c(((AbstractC9138H) it.next()).getValue(), Boolean.TRUE)) {
                        return;
                    }
                }
                this.this$0.isInitializationComplete = true;
                Iterator it2 = this.this$0.initializationConditions.iterator();
                while (it2.hasNext()) {
                    ((AbstractC9138H) it2.next()).removeObserver(this);
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC9138H) it.next()).observeForever(this.initializationConditionObserver);
        }
        this.initializationConditions = arrayList;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._liveIsConsumptionOnlyResolved = mutableLiveData;
        this.liveIsConsumptionOnlyResolved = mutableLiveData;
        this.actionBarTitleTranslationY = new MutableLiveData<>();
        this.actionBarTitleColor = new MutableLiveData<>(Integer.valueOf(application.getApplicationContext().getColor(R.color.label_color)));
        this.actionBarTitle = new MutableLiveData<>();
        this.actionBarMainTitleTextSize = new MutableLiveData<>(Float.valueOf(application.getApplicationContext().getResources().getDimension(R.dimen.toolbar_text_size)));
        this.libraryTabName = new MutableLiveData<>(EnumC12179z.LIBRARY.m16209p());
        Boolean bool = Boolean.TRUE;
        this.isTopGradientVisible = new MutableLiveData<>(bool);
        this.isBottomGradientVisible = new MutableLiveData<>(bool);
        this.musicContentContainerGradientsBaseColor = new MutableLiveData<>();
        this.musicContentContainerTopGradientOverlayColor = new MutableLiveData<>();
        this.musicContentContainerBottomGradientOverlayColor = new MutableLiveData<>();
        this.floatingElementColorScheme = new MutableLiveData<>();
        this.systemBarAppearance = new MutableLiveData<>();
        C4881o0 c4881o0M7125b = C4885q0.m7125b(0, 0, null, 7);
        this.mutablePlayerSheetSignalChannel = c4881o0M7125b;
        this.playerSheetSignalChannel = C12947Q0.m16675e(c4881o0M7125b);
    }

    public final void addInitializationCondition(AbstractC9138H<Boolean> condition) {
        C19981l.m26525g(condition, "condition");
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

    public final MutableLiveData<C0326l0> getFloatingElementColorScheme() {
        return this.floatingElementColorScheme;
    }

    public final MutableLiveData<String> getLibraryTabName() {
        return this.libraryTabName;
    }

    public final AbstractC9138H<Boolean> getLiveIsConsumptionOnlyResolved() {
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

    public final InterfaceC4879n0<EnumC11538b> getPlayerSheetSignalChannel() {
        return this.playerSheetSignalChannel;
    }

    public final MutableLiveData<EnumC15621h> getSystemBarAppearance() {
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
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11539c(null), 3);
    }

    public final void requestPlayerSheetExpand() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11540d(null), 3);
    }
}
