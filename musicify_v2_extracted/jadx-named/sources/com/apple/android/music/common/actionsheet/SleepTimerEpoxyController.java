package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C14614s0;
import com.apple.android.music.C15342t0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.SleepTimer;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;", "Lcom/airbnb/epoxy/r;", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "viewModel", "Landroid/content/Context;", "context", "<init>", "(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V", "", "isSkipEntity", "()Z", "", "buildModels", "()V", "", "Lcom/apple/android/music/common/actionsheet/d0$a;", "options", "setData", "([Lcom/apple/android/music/common/actionsheet/d0$a;)V", "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;", "Landroid/content/Context;", "", "TAG", "Ljava/lang/String;", "sleepTimerOptions", "[Lcom/apple/android/music/common/actionsheet/d0$a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SleepTimerEpoxyController extends AbstractC10449r {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private C11662d0.a[] sleepTimerOptions;
    private final SleepTimerViewModel viewModel;

    public SleepTimerEpoxyController(SleepTimerViewModel viewModel, Context context) {
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(context, "context");
        this.viewModel = viewModel;
        this.context = context;
        this.TAG = "SleepTimerEpoxyController";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(final C11662d0.a aVar, final SleepTimer sleepTimer, final SleepTimerEpoxyController sleepTimerEpoxyController, C14614s0 c14614s0, AbstractC10432l.a aVar2, int i10) {
        aVar2.f38088a.f31017d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.Z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepTimerEpoxyController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1(aVar, sleepTimer, sleepTimerEpoxyController, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(C11662d0.a aVar, SleepTimer sleepTimer, SleepTimerEpoxyController sleepTimerEpoxyController, View view) {
        if (aVar != sleepTimer.getCurrentlySelectedOption()) {
            aVar.mo15920s(sleepTimerEpoxyController.viewModel.getEntity(), sleepTimerEpoxyController.viewModel.getContainer());
        } else {
            String str = sleepTimerEpoxyController.TAG;
        }
        SleepTimerViewModel sleepTimerViewModel = sleepTimerEpoxyController.viewModel;
        SleepTimerViewModel.INSTANCE.getClass();
        sleepTimerViewModel.postEvent(SleepTimerViewModel.CLOSE_DIALOG);
        InterfaceC3945q interfaceC3945qM16917p = EnumC13331b.m16917p(sleepTimerEpoxyController.context);
        C19981l.m26524f(interfaceC3945qM16917p, "getMetricsProvider(...)");
        EnumC13331b.m16922u(sleepTimerEpoxyController.context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, aVar.mo15917p(sleepTimerEpoxyController.viewModel.getContainer()), null, null, null, interfaceC3945qM16917p.getMetricPageContext(), "sleepTimer");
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

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void buildModels() {
        MediaEntity container;
        MediaEntity container2;
        int i10 = 0;
        SleepTimer.Companion companion = SleepTimer.INSTANCE;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        SleepTimer companion2 = companion.getInstance(AppleMusicApplication.C10541a.m15195c());
        C15342t0 c15342t0 = new C15342t0();
        c15342t0.m14988p("timerVal_title");
        String string = this.context.getString(R.string.sleep_timer);
        c15342t0.m14991t();
        c15342t0.f51968k = string;
        add(c15342t0);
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
        C11662d0.a[] aVarArr = this.sleepTimerOptions;
        if (aVarArr != null) {
            int length = aVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                C11662d0.a aVar = aVarArr[i11];
                if ((!z10 || aVar != C11662d0.a.END_OF_CONTAINER) && (!zIsSkipEntity || aVar != C11662d0.a.END_OF_ITEM)) {
                    C14614s0 c14614s0 = new C14614s0();
                    String strMo15919r = aVar.mo15919r(this.viewModel.getContainer());
                    c14614s0.m14991t();
                    c14614s0.f50062l = strMo15919r;
                    c14614s0.m14988p(aVar.mo15919r(this.viewModel.getContainer()));
                    boolean z11 = aVar == companion2.getCurrentlySelectedOption();
                    c14614s0.m14991t();
                    c14614s0.f50063x = z11;
                    C11656a0 c11656a0 = new C11656a0(i10, aVar, companion2, this);
                    c14614s0.m14991t();
                    c14614s0.f50061k = c11656a0;
                    add(c14614s0);
                }
            }
        }
    }

    public final SleepTimerViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setData(C11662d0.a[] options) {
        this.sleepTimerOptions = options;
        requestModelBuild();
    }
}
