package com.apple.android.music.widget.recentlyplayed;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import bi.C10083v;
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
import mc.InterfaceC20626a;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p347Qb.C4777a;
import p897uc.C23453J;
import p984z0.InterfaceC25623t0;
import sc.C23170k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R+\u0010\"\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R7\u0010*\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020$0#8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R/\u00100\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m26487d2 = {"Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewHeaderTitle$delegate", "Lz0/t0;", "getPreviewHeaderTitle", "()Ljava/lang/String;", "setPreviewHeaderTitle", "(Ljava/lang/String;)V", "previewHeaderTitle", "previewHeaderSubtitle$delegate", "getPreviewHeaderSubtitle", "setPreviewHeaderSubtitle", "previewHeaderSubtitle", "previewHeaderArtworkUrl$delegate", "getPreviewHeaderArtworkUrl", "setPreviewHeaderArtworkUrl", "previewHeaderArtworkUrl", "", "previewHeaderPlaceholderRes$delegate", "getPreviewHeaderPlaceholderRes", "()I", "setPreviewHeaderPlaceholderRes", "(I)V", "previewHeaderPlaceholderRes", "", "Lsc/k;", "previewListItems$delegate", "getPreviewListItems", "()Ljava/util/List;", "setPreviewListItems", "(Ljava/util/List;)V", "previewListItems", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlyPlayedWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;
    private static final int PREVIEW_LIST_ITEM_COUNT = 3;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewErrorReason;

    /* JADX INFO: renamed from: previewHeaderArtworkUrl$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewHeaderArtworkUrl;

    /* JADX INFO: renamed from: previewHeaderPlaceholderRes$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewHeaderPlaceholderRes;

    /* JADX INFO: renamed from: previewHeaderSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewHeaderSubtitle;

    /* JADX INFO: renamed from: previewHeaderTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewHeaderTitle;

    /* JADX INFO: renamed from: previewListItems$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewListItems;

    /* JADX INFO: renamed from: com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel", m24904f = "RecentlyPlayedWidgetConfigViewModel.kt", m24905l = {43}, m24906m = "loadPreview")
    public static final class C15650b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RecentlyPlayedWidgetConfigViewModel f53047a;

        /* JADX INFO: renamed from: b */
        public C23453J f53048b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f53049c;

        /* JADX INFO: renamed from: e */
        public int f53051e;

        public C15650b(Continuation<? super C15650b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f53049c = obj;
            this.f53051e |= Integer.MIN_VALUE;
            return RecentlyPlayedWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyPlayedWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.previewHeaderTitle = C0558f.m1093h(null);
        this.previewHeaderSubtitle = C0558f.m1093h(null);
        this.previewHeaderArtworkUrl = C0558f.m1093h(null);
        this.previewHeaderPlaceholderRes = C0558f.m1093h(Integer.valueOf(R.drawable.placeholder_music_default_artwork));
        this.previewListItems = C0558f.m1093h(C10085x.f36819a);
        this.previewErrorReason = C0558f.m1093h(null);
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

    private final void setPreviewListItems(List<C23170k> list) {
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

    public final List<C23170k> getPreviewListItems() {
        return (List) this.previewListItems.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) {
        C15650b c15650b;
        RecentlyPlayedWidgetConfigViewModel recentlyPlayedWidgetConfigViewModel;
        C23453J c23453j;
        if (continuation instanceof C15650b) {
            c15650b = (C15650b) continuation;
            int i10 = c15650b.f53051e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15650b.f53051e = i10 - Integer.MIN_VALUE;
            } else {
                c15650b = new C15650b(continuation);
            }
        } else {
            c15650b = new C15650b(continuation);
        }
        Object obj = c15650b.f53049c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15650b.f53051e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C20618O.f66915a.getClass();
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f64582a;
            }
            C23453J c23453j2 = C23453J.f78323c;
            c15650b.f53047a = this;
            c15650b.f53048b = c23453j2;
            c15650b.f53051e = 1;
            Serializable serializableM29747k = c23453j2.m29747k(false, c15650b);
            if (serializableM29747k == enumC18475a) {
                return enumC18475a;
            }
            recentlyPlayedWidgetConfigViewModel = this;
            c23453j = c23453j2;
            obj = serializableM29747k;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c23453j = c15650b.f53048b;
            recentlyPlayedWidgetConfigViewModel = c15650b.f53047a;
            C8541r.m11034b(obj);
        }
        List listM29746j = c23453j.m29746j((List) obj);
        if (listM29746j == null) {
            listM29746j = C10085x.f36819a;
        }
        if (listM29746j.isEmpty()) {
            recentlyPlayedWidgetConfigViewModel.setPreviewErrorReason(new Integer(R.string.appwidget_state_no_recently_played));
            return Unit.f64582a;
        }
        recentlyPlayedWidgetConfigViewModel.setPreviewErrorReason(null);
        C23170k c23170kM1887j = C1151k0.m1887j((InterfaceC20626a) C10083v.m14446b0(listM29746j));
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderTitle(c23170kM1887j.f77350a);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderSubtitle(c23170kM1887j.f77351b);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderArtworkUrl(c23170kM1887j.f77353d);
        recentlyPlayedWidgetConfigViewModel.setPreviewHeaderPlaceholderRes(c23170kM1887j.f77358i);
        recentlyPlayedWidgetConfigViewModel.setPreviewListItems(C1151k0.m1888k(3, C10083v.m14440V(listM29746j, 1)));
        return Unit.f64582a;
    }
}
