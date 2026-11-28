package com.apple.android.music.widget.pins;

import C4.f;
import Ei.k0;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.R;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.x;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p263mc.O;
import p362rc.k;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/apple/android/music/widget/pins/PinsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;
    private static final int PREVIEW_ITEM_COUNT = 6;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewTitle;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.pins.PinsWidgetConfigViewModel", f = "PinsWidgetConfigViewModel.kt", l = {35}, m = "loadPreview")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PinsWidgetConfigViewModel f51647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k f51648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51649c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51651e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51649c = obj;
            this.f51651e |= Integer.MIN_VALUE;
            return PinsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.previewTitle = f.h("");
        this.previewItems = f.h(x.f36258a);
        this.previewErrorReason = f.h(null);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewItems(List<p383sc.k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewErrorReason() {
        return (Integer) this.previewErrorReason.getValue();
    }

    public final List<p383sc.k> getPreviewItems() {
        return (List) this.previewItems.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewTitle() {
        return (String) this.previewTitle.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) {
        b bVar;
        PinsWidgetConfigViewModel pinsWidgetConfigViewModel;
        k kVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f51651e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f51651e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f51649c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = bVar.f51651e;
        if (i11 == 0) {
            r.b(obj);
            setPreviewTitleRes(new Integer(R.string.appwidget_name_pins));
            O.f65263a.getClass();
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f62964a;
            }
            k kVar2 = k.f74939c;
            bVar.f51647a = this;
            bVar.f51648b = kVar2;
            bVar.f51651e = 1;
            Serializable serializableL = kVar2.l(bVar);
            if (serializableL == aVar) {
                return aVar;
            }
            pinsWidgetConfigViewModel = this;
            kVar = kVar2;
            obj = serializableL;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = bVar.f51648b;
            pinsWidgetConfigViewModel = bVar.f51647a;
            r.b(obj);
        }
        List listJ = kVar.j((List) obj);
        if (listJ == null) {
            listJ = x.f36258a;
        }
        if (listJ.isEmpty()) {
            pinsWidgetConfigViewModel.setPreviewErrorReason(new Integer(R.string.appwidget_state_no_pins));
            return Unit.f62964a;
        }
        pinsWidgetConfigViewModel.setPreviewErrorReason(null);
        pinsWidgetConfigViewModel.setPreviewItems(k0.k(6, listJ));
        return Unit.f62964a;
    }
}
