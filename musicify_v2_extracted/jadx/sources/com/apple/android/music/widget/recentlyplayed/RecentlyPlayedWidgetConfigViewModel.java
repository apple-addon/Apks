package com.apple.android.music.widget.recentlyplayed;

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
import p042bi.v;
import p042bi.x;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p383sc.k;
import p421uc.J;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R+\u0010\"\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R7\u0010*\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020$0#8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R/\u00100\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewHeaderTitle$delegate", "Lz0/t0;", "getPreviewHeaderTitle", "()Ljava/lang/String;", "setPreviewHeaderTitle", "(Ljava/lang/String;)V", "previewHeaderTitle", "previewHeaderSubtitle$delegate", "getPreviewHeaderSubtitle", "setPreviewHeaderSubtitle", "previewHeaderSubtitle", "previewHeaderArtworkUrl$delegate", "getPreviewHeaderArtworkUrl", "setPreviewHeaderArtworkUrl", "previewHeaderArtworkUrl", "", "previewHeaderPlaceholderRes$delegate", "getPreviewHeaderPlaceholderRes", "()I", "setPreviewHeaderPlaceholderRes", "(I)V", "previewHeaderPlaceholderRes", "", "Lsc/k;", "previewListItems$delegate", "getPreviewListItems", "()Ljava/util/List;", "setPreviewListItems", "(Ljava/util/List;)V", "previewListItems", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;
    private static final int PREVIEW_LIST_ITEM_COUNT = 3;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewErrorReason;

    /* JADX INFO: renamed from: previewHeaderArtworkUrl$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewHeaderArtworkUrl;

    /* JADX INFO: renamed from: previewHeaderPlaceholderRes$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewHeaderPlaceholderRes;

    /* JADX INFO: renamed from: previewHeaderSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewHeaderSubtitle;

    /* JADX INFO: renamed from: previewHeaderTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewHeaderTitle;

    /* JADX INFO: renamed from: previewListItems$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewListItems;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel", f = "RecentlyPlayedWidgetConfigViewModel.kt", l = {43}, m = "loadPreview")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecentlyPlayedWidgetConfigViewModel f51659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public J f51660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51661c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51663e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51661c = obj;
            this.f51663e |= Integer.MIN_VALUE;
            return RecentlyPlayedWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyPlayedWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.previewHeaderTitle = f.h(null);
        this.previewHeaderSubtitle = f.h(null);
        this.previewHeaderArtworkUrl = f.h(null);
        this.previewHeaderPlaceholderRes = f.h(Integer.valueOf(R.drawable.placeholder_music_default_artwork));
        this.previewListItems = f.h(x.f36258a);
        this.previewErrorReason = f.h(null);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewHeaderArtworkUrl(String str) {
        this.previewHeaderArtworkUrl.setValue(str);
    }

    private final void setPreviewHeaderPlaceholderRes(int i10) {
        this.previewHeaderPlaceholderRes.setValue(Integer.valueOf(i10));
    }

    private final void setPreviewHeaderSubtitle(String str) {
        this.previewHeaderSubtitle.setValue(str);
    }

    private final void setPreviewHeaderTitle(String str) {
        this.previewHeaderTitle.setValue(str);
    }

    private final void setPreviewListItems(List<k> list) {
        this.previewListItems.setValue(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewErrorReason() {
        return (Integer) this.previewErrorReason.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewHeaderArtworkUrl() {
        return (String) this.previewHeaderArtworkUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getPreviewHeaderPlaceholderRes() {
        return ((Number) this.previewHeaderPlaceholderRes.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewHeaderSubtitle() {
        return (String) this.previewHeaderSubtitle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewHeaderTitle() {
        return (String) this.previewHeaderTitle.getValue();
    }

    public final List<k> getPreviewListItems() {
        return (List) this.previewListItems.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) {
        b bVar;
        RecentlyPlayedWidgetConfigViewModel recentlyPlayedWidgetConfigViewModel;
        J j10;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f51663e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f51663e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f51661c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = bVar.f51663e;
        if (i11 == 0) {
            r.b(obj);
            O.f65263a.getClass();
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f62964a;
            }
            J j11 = J.f76574c;
            bVar.f51659a = this;
            bVar.f51660b = j11;
            bVar.f51663e = 1;
            Serializable serializableK = j11.k(false, bVar);
            if (serializableK == aVar) {
                return aVar;
            }
            recentlyPlayedWidgetConfigViewModel = this;
            j10 = j11;
            obj = serializableK;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = bVar.f51660b;
            recentlyPlayedWidgetConfigViewModel = bVar.f51659a;
            r.b(obj);
        }
        List listJ = j10.j((List) obj);
        if (listJ == null) {
            listJ = x.f36258a;
        }
        if (listJ.isEmpty()) {
            recentlyPlayedWidgetConfigViewModel.setPreviewErrorReason(new Integer(R.string.appwidget_state_no_recently_played));
            return Unit.f62964a;
        }
        recentlyPlayedWidgetConfigViewModel.setPreviewErrorReason(null);
        k kVarJ = k0.j((InterfaceC5482a) v.b0(listJ));
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderTitle(kVarJ.f75616a);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderSubtitle(kVarJ.f75617b);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderArtworkUrl(kVarJ.f75619d);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderPlaceholderRes(kVarJ.f75624i);
        recentlyPlayedWidgetConfigViewModel.setPreviewListItems(k0.k(3, v.V(listJ, 1)));
        return Unit.f62964a;
    }
}
