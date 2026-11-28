package p379s8;

import Dh.e;
import F9.o;
import android.content.Context;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.download.events.ShowDownloadExplicitDialog;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p202ja.U;
import p248lh.b;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseContentItem f75461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f75462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f75463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f75464d;

    public /* synthetic */ c(BaseContentItem baseContentItem, Context context, boolean z10, boolean z11) {
        this.f75461a = baseContentItem;
        this.f75462b = context;
        this.f75463c = z10;
        this.f75464d = z11;
    }

    @Override // p308oi.a
    public final Object invoke() {
        final BaseContentItem baseContentItem = this.f75461a;
        Object obj = this.f75462b;
        final boolean z10 = this.f75463c;
        final boolean z11 = this.f75464d;
        Thread.currentThread().getName();
        if (!baseContentItem.isAvailable()) {
            b bVarB = b.b();
            baseContentItem.getTitle();
            bVarB.f(new ShowSongRevokedDialogEvent());
            return Unit.f62964a;
        }
        if (!U.c() && baseContentItem.isExplicit()) {
            b.b().f(new ShowDownloadExplicitDialog());
            return Unit.f62964a;
        }
        com.apple.android.music.download.controller.a.f43025a.getClass();
        if (obj instanceof B8.b) {
            B8.b bVar = (B8.b) obj;
            DownloadService.d dVar = com.apple.android.music.download.controller.a.f43027c;
            if (dVar != null) {
                dVar.c(bVar);
            } else {
                com.apple.android.music.download.controller.a.f43029e.add(bVar);
            }
        }
        o.x(baseContentItem).j(new e() { // from class: s8.d
            @Override // Dh.e
            public final void accept(Object obj2) {
                com.apple.android.mediaservices.utils.b bVar2 = (com.apple.android.mediaservices.utils.b) obj2;
                if (bVar2 == null || bVar2.b()) {
                    return;
                }
                CollectionItemView collectionItemView = (CollectionItemView) bVar2.a();
                final BaseContentItem baseContentItem2 = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                if (baseContentItem2 != null) {
                    BaseContentItem baseContentItem3 = (BaseContentItem) collectionItemView;
                    boolean zQ = o.q(baseContentItem3.getContentType());
                    final boolean z12 = z10;
                    final BaseContentItem baseContentItem4 = baseContentItem;
                    final boolean z13 = z11;
                    if (zQ) {
                        o.p(baseContentItem3.getContentType(), Long.valueOf(baseContentItem3.getPersistentId()), true).i(p502yh.a.a()).j(new e() { // from class: s8.e
                            @Override // Dh.e
                            public final void accept(Object obj3) {
                                Boolean bool = (Boolean) obj3;
                                if (z12 || !(l.c(bool, Boolean.TRUE) || baseContentItem2.isDownloading())) {
                                    com.apple.android.music.download.controller.a.f43025a.getClass();
                                    com.apple.android.music.download.controller.a.e(baseContentItem4, z13);
                                }
                            }
                        }, o.e());
                        return;
                    }
                    if (z12 || !(baseContentItem3.isDownloaded() || baseContentItem2.isDownloading())) {
                        com.apple.android.music.download.controller.a.f43025a.getClass();
                        com.apple.android.music.download.controller.a.e(baseContentItem4, z13);
                    } else {
                        baseContentItem3.isDownloaded();
                        baseContentItem2.isDownloading();
                    }
                }
            }
        }, o.e());
        return Unit.f62964a;
    }
}
