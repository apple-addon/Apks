package com.apple.android.music.widget.nowplaying;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p196J4.C2806x;
import p692ia.C19132a;
import p984z0.InterfaceC25623t0;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "previewSubtitle$delegate", "getPreviewSubtitle", "setPreviewSubtitle", "previewSubtitle", "previewArtworkUrl$delegate", "getPreviewArtworkUrl", "setPreviewArtworkUrl", "previewArtworkUrl", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleMusicWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: previewArtworkUrl$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewArtworkUrl;

    /* JADX INFO: renamed from: previewSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewSubtitle;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewTitle;

    /* JADX INFO: renamed from: com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15644a implements C19132a.a {
        public C15644a() {
        }

        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C25746y c25746y;
            String string;
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            C25744w c25744wMo4100c = mediaBrowser.mo4100c();
            if (c25744wMo4100c == null || (c25746y = c25744wMo4100c.f88928d) == null) {
                return;
            }
            CharSequence charSequence = c25746y.f89111b;
            String string2 = charSequence != null ? charSequence.toString() : null;
            CharSequence charSequence2 = c25746y.f89110a;
            if (charSequence2 == null || (string = charSequence2.toString()) == null) {
                string = "";
            }
            AppleMusicWidgetConfigViewModel appleMusicWidgetConfigViewModel = AppleMusicWidgetConfigViewModel.this;
            appleMusicWidgetConfigViewModel.setPreviewTitle(string);
            if (string2 == null || string2.length() == 0) {
                CharSequence charSequence3 = c25746y.f89115f;
                string2 = charSequence3 != null ? charSequence3.toString() : null;
            }
            appleMusicWidgetConfigViewModel.setPreviewSubtitle(string2);
            Uri uri = c25746y.f89123n;
            appleMusicWidgetConfigViewModel.setPreviewArtworkUrl(uri != null ? uri.toString() : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleMusicWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.previewTitle = C0558f.m1093h("");
        this.previewSubtitle = C0558f.m1093h(null);
        this.previewArtworkUrl = C0558f.m1093h(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreviewArtworkUrl(String str) {
        this.previewArtworkUrl.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreviewSubtitle(String str) {
        this.previewSubtitle.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewArtworkUrl() {
        return (String) this.previewArtworkUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewSubtitle() {
        return (String) this.previewSubtitle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewTitle() {
        return (String) this.previewTitle.getValue();
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) {
        setPreviewReady(true);
        C19132a c19132a = C19132a.f61309a;
        C15644a c15644a = new C15644a();
        c19132a.getClass();
        C19132a.m25374c(c15644a);
        return Unit.f64582a;
    }
}
