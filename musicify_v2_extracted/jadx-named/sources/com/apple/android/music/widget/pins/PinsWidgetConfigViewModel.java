package com.apple.android.music.widget.pins;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p347Qb.C4777a;
import p853rc.C22953k;
import p984z0.InterfaceC25623t0;
import sc.C23170k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/widget/pins/PinsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PinsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;
    private static final int PREVIEW_ITEM_COUNT = 6;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewTitle;

    /* JADX INFO: renamed from: com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidgetConfigViewModel", m24904f = "PinsWidgetConfigViewModel.kt", m24905l = {35}, m24906m = "loadPreview")
    public static final class C15646b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public PinsWidgetConfigViewModel f53035a;

        /* JADX INFO: renamed from: b */
        public C22953k f53036b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f53037c;

        /* JADX INFO: renamed from: e */
        public int f53039e;

        public C15646b(Continuation<? super C15646b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f53037c = obj;
            this.f53039e |= Integer.MIN_VALUE;
            return PinsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.previewTitle = C0558f.m1093h("");
        this.previewItems = C0558f.m1093h(C10085x.f36819a);
        this.previewErrorReason = C0558f.m1093h(null);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewItems(List<C23170k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewErrorReason() {
        return (Integer) this.previewErrorReason.getValue();
    }

    public final List<C23170k> getPreviewItems() {
        return (List) this.previewItems.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewTitle() {
        return (String) this.previewTitle.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) {
        C15646b c15646b;
        PinsWidgetConfigViewModel pinsWidgetConfigViewModel;
        C22953k c22953k;
        if (continuation instanceof C15646b) {
            c15646b = (C15646b) continuation;
            int i10 = c15646b.f53039e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15646b.f53039e = i10 - Integer.MIN_VALUE;
            } else {
                c15646b = new C15646b(continuation);
            }
        } else {
            c15646b = new C15646b(continuation);
        }
        Object obj = c15646b.f53037c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15646b.f53039e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            setPreviewTitleRes(new Integer(R.string.appwidget_name_pins));
            C20618O.f66915a.getClass();
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f64582a;
            }
            C22953k c22953k2 = C22953k.f76661c;
            c15646b.f53035a = this;
            c15646b.f53036b = c22953k2;
            c15646b.f53039e = 1;
            Serializable serializableM29269l = c22953k2.m29269l(c15646b);
            if (serializableM29269l == enumC18475a) {
                return enumC18475a;
            }
            pinsWidgetConfigViewModel = this;
            c22953k = c22953k2;
            obj = serializableM29269l;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c22953k = c15646b.f53036b;
            pinsWidgetConfigViewModel = c15646b.f53035a;
            C8541r.m11034b(obj);
        }
        List listM29267j = c22953k.m29267j((List) obj);
        if (listM29267j == null) {
            listM29267j = C10085x.f36819a;
        }
        if (listM29267j.isEmpty()) {
            pinsWidgetConfigViewModel.setPreviewErrorReason(new Integer(R.string.appwidget_state_no_pins));
            return Unit.f64582a;
        }
        pinsWidgetConfigViewModel.setPreviewErrorReason(null);
        pinsWidgetConfigViewModel.setPreviewItems(C1151k0.m1888k(6, listM29267j));
        return Unit.f64582a;
    }
}
