package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4061s0;
import com.apple.android.music.C4083t0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.SleepTimer;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;", "Lcom/airbnb/epoxy/r;", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "viewModel", "Landroid/content/Context;", "context", "<init>", "(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V", "", "isSkipEntity", "()Z", "", "buildModels", "()V", "", "Lcom/apple/android/music/common/actionsheet/d0$a;", "options", "setData", "([Lcom/apple/android/music/common/actionsheet/d0$a;)V", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "Landroid/content/Context;", "", "TAG", "Ljava/lang/String;", "sleepTimerOptions", "[Lcom/apple/android/music/common/actionsheet/d0$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimerEpoxyController extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private d0.a[] sleepTimerOptions;
    private final SleepTimerViewModel viewModel;

    public SleepTimerEpoxyController(SleepTimerViewModel viewModel, Context context) {
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        kotlin.jvm.internal.l.g(context, "context");
        this.viewModel = viewModel;
        this.context = context;
        this.TAG = "SleepTimerEpoxyController";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(final d0.a aVar, final SleepTimer sleepTimer, final SleepTimerEpoxyController sleepTimerEpoxyController, C4061s0 c4061s0, AbstractC3235l.a aVar2, int i10) {
        aVar2.f37500a.f30564d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.Z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepTimerEpoxyController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1(aVar, sleepTimer, sleepTimerEpoxyController, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(d0.a aVar, SleepTimer sleepTimer, SleepTimerEpoxyController sleepTimerEpoxyController, View view) {
        if (aVar != sleepTimer.getCurrentlySelectedOption()) {
            aVar.s(sleepTimerEpoxyController.viewModel.getEntity(), sleepTimerEpoxyController.viewModel.getContainer());
        } else {
            String str = sleepTimerEpoxyController.TAG;
        }
        SleepTimerViewModel sleepTimerViewModel = sleepTimerEpoxyController.viewModel;
        SleepTimerViewModel.INSTANCE.getClass();
        sleepTimerViewModel.postEvent(SleepTimerViewModel.CLOSE_DIALOG);
        N8.q qVarP = com.apple.android.music.metrics.b.p(sleepTimerEpoxyController.context);
        kotlin.jvm.internal.l.f(qVarP, "getMetricsProvider(...)");
        com.apple.android.music.metrics.b.u(sleepTimerEpoxyController.context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, aVar.p(sleepTimerEpoxyController.viewModel.getContainer()), null, null, null, qVarP.getMetricPageContext(), "sleepTimer");
    }

    private final boolean isSkipEntity() {
        MediaEntity entity;
        Integer trackNumber;
        MediaEntity entity2 = this.viewModel.getEntity();
        if (entity2 == null || entity2.getContentType() != 9) {
            MediaEntity entity3 = this.viewModel.getEntity();
            if ((entity3 != null && entity3.getContentType() == 1) || ((entity = this.viewModel.getEntity()) != null && entity.getContentType() == 27)) {
                return false;
            }
        } else {
            MediaEntity entity4 = this.viewModel.getEntity();
            RadioStation radioStation = entity4 instanceof RadioStation ? (RadioStation) entity4 : null;
            Attributes attributes = radioStation != null ? radioStation.getAttributes() : null;
            if (attributes != null) {
                attributes.getStreamingRadioSubType();
                if ((attributes.getStreamingRadioSubType() != null && "EPISODE".equals(attributes.getStreamingRadioSubType())) || (trackNumber = attributes.getTrackNumber()) == null || trackNumber.intValue() != -1) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
        MediaEntity container;
        MediaEntity container2;
        int i10 = 0;
        SleepTimer.Companion companion = SleepTimer.INSTANCE;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        SleepTimer companion2 = companion.getInstance(AppleMusicApplication.a.c());
        C4083t0 c4083t0 = new C4083t0();
        c4083t0.p("timerVal_title");
        String string = this.context.getString(R.string.sleep_timer);
        c4083t0.t();
        c4083t0.f50597k = string;
        add(c4083t0);
        MediaEntity entity = this.viewModel.getEntity();
        if (entity != null) {
            entity.getTitle();
        }
        MediaEntity entity2 = this.viewModel.getEntity();
        if (entity2 != null) {
            entity2.getContentType();
        }
        MediaEntity container3 = this.viewModel.getContainer();
        if (container3 != null) {
            container3.getTitle();
        }
        MediaEntity container4 = this.viewModel.getContainer();
        if (container4 != null) {
            container4.getContentType();
        }
        MediaEntity container5 = this.viewModel.getContainer();
        boolean z10 = (container5 != null ? Integer.valueOf(container5.getContentType()) : null) == null || (((container = this.viewModel.getContainer()) == null || container.getContentType() != 4) && ((container2 = this.viewModel.getContainer()) == null || container2.getContentType() != 3));
        MediaEntity container6 = this.viewModel.getContainer();
        if (container6 != null) {
            container6.getContentType();
        }
        MediaEntity entity3 = this.viewModel.getEntity();
        if (entity3 != null) {
            entity3.getContentType();
        }
        boolean zIsSkipEntity = isSkipEntity();
        MediaEntity entity4 = this.viewModel.getEntity();
        if (entity4 != null) {
            entity4.getContentType();
        }
        d0.a[] aVarArr = this.sleepTimerOptions;
        if (aVarArr != null) {
            int length = aVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                d0.a aVar = aVarArr[i11];
                if ((!z10 || aVar != d0.a.END_OF_CONTAINER) && (!zIsSkipEntity || aVar != d0.a.END_OF_ITEM)) {
                    C4061s0 c4061s0 = new C4061s0();
                    String strR = aVar.r(this.viewModel.getContainer());
                    c4061s0.t();
                    c4061s0.l = strR;
                    c4061s0.p(aVar.r(this.viewModel.getContainer()));
                    boolean z11 = aVar == companion2.getCurrentlySelectedOption();
                    c4061s0.t();
                    c4061s0.f48701x = z11;
                    a0 a0Var = new a0(i10, aVar, companion2, this);
                    c4061s0.t();
                    c4061s0.f48700k = a0Var;
                    add(c4061s0);
                }
            }
        }
    }

    public final SleepTimerViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setData(d0.a[] options) {
        this.sleepTimerOptions = options;
        requestModelBuild();
    }
}
