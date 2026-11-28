package com.apple.android.music.widget.nowplaying;

import C4.f;
import J4.C1483x;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p506z0.InterfaceC7000t0;
import p509z3.C7059w;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "previewSubtitle$delegate", "getPreviewSubtitle", "setPreviewSubtitle", "previewSubtitle", "previewArtworkUrl$delegate", "getPreviewArtworkUrl", "setPreviewArtworkUrl", "previewArtworkUrl", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleMusicWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: previewArtworkUrl$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewArtworkUrl;

    /* JADX INFO: renamed from: previewSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewSubtitle;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p182ia.a.InterfaceC0705a {
        public a() {
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            y yVar;
            String string;
            l.g(mediaBrowser, "mediaBrowser");
            C7059w c7059wC = mediaBrowser.c();
            if (c7059wC == null || (yVar = c7059wC.f86992d) == null) {
                return;
            }
            CharSequence charSequence = yVar.f87170b;
            String string2 = charSequence != null ? charSequence.toString() : null;
            CharSequence charSequence2 = yVar.f87169a;
            if (charSequence2 == null || (string = charSequence2.toString()) == null) {
                string = "";
            }
            AppleMusicWidgetConfigViewModel appleMusicWidgetConfigViewModel = AppleMusicWidgetConfigViewModel.this;
            appleMusicWidgetConfigViewModel.setPreviewTitle(string);
            if (string2 == null || string2.length() == 0) {
                CharSequence charSequence3 = yVar.f87174f;
                string2 = charSequence3 != null ? charSequence3.toString() : null;
            }
            appleMusicWidgetConfigViewModel.setPreviewSubtitle(string2);
            Uri uri = yVar.f87181n;
            appleMusicWidgetConfigViewModel.setPreviewArtworkUrl(uri != null ? uri.toString() : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleMusicWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.previewTitle = f.h("");
        this.previewSubtitle = f.h(null);
        this.previewArtworkUrl = f.h(null);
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
        p182ia.a aVar = p182ia.a.f59741a;
        a aVar2 = new a();
        aVar.getClass();
        p182ia.a.c(aVar2);
        return Unit.f62964a;
    }
}
