package p870s8;

import android.content.Context;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.event.ShowSongRevokedDialogEvent;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.download.events.ShowDownloadExplicitDialog;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p030B8.InterfaceC0266b;
import p083Dh.InterfaceC0873e;
import p118F9.C1369o;
import p712ja.C19404U;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p979yh.C25431a;

/* JADX INFO: renamed from: s8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C23121c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseContentItem f77192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f77193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f77194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f77195d;

    public /* synthetic */ C23121c(BaseContentItem baseContentItem, Context context, boolean z10, boolean z11) {
        this.f77192a = baseContentItem;
        this.f77193b = context;
        this.f77194c = z10;
        this.f77195d = z11;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        final BaseContentItem baseContentItem = this.f77192a;
        Object obj = this.f77193b;
        final boolean z10 = this.f77194c;
        final boolean z11 = this.f77195d;
        Thread.currentThread().getName();
        if (!baseContentItem.isAvailable()) {
            C20390b c20390bM26863b = C20390b.m26863b();
            baseContentItem.getTitle();
            c20390bM26863b.m26867f(new ShowSongRevokedDialogEvent());
            return Unit.f64582a;
        }
        if (!C19404U.m25731c() && baseContentItem.isExplicit()) {
            C20390b.m26863b().m26867f(new ShowDownloadExplicitDialog());
            return Unit.f64582a;
        }
        C12357a.f44236a.getClass();
        if (obj instanceof InterfaceC0266b) {
            InterfaceC0266b interfaceC0266b = (InterfaceC0266b) obj;
            DownloadService.BinderC12354d binderC12354d = C12357a.f44238c;
            if (binderC12354d != null) {
                binderC12354d.m16302c(interfaceC0266b);
            } else {
                C12357a.f44240e.add(interfaceC0266b);
            }
        }
        C1369o.m2327x(baseContentItem).m32295j(new InterfaceC0873e() { // from class: s8.d
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj2) {
                C10530b c10530b = (C10530b) obj2;
                if (c10530b == null || c10530b.m15175b()) {
                    return;
                }
                CollectionItemView collectionItemView = (CollectionItemView) c10530b.m15174a();
                final BaseContentItem baseContentItem2 = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                if (baseContentItem2 != null) {
                    BaseContentItem baseContentItem3 = (BaseContentItem) collectionItemView;
                    boolean zM2320q = C1369o.m2320q(baseContentItem3.getContentType());
                    final boolean z12 = z10;
                    final BaseContentItem baseContentItem4 = baseContentItem;
                    final boolean z13 = z11;
                    if (zM2320q) {
                        C1369o.m2319p(baseContentItem3.getContentType(), Long.valueOf(baseContentItem3.getPersistentId()), true).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: s8.e
                            @Override // p083Dh.InterfaceC0873e
                            public final void accept(Object obj3) {
                                Boolean bool = (Boolean) obj3;
                                if (z12 || !(C19981l.m26521c(bool, Boolean.TRUE) || baseContentItem2.isDownloading())) {
                                    C12357a.f44236a.getClass();
                                    C12357a.m16309e(baseContentItem4, z13);
                                }
                            }
                        }, C1369o.m2308e());
                        return;
                    }
                    if (z12 || !(baseContentItem3.isDownloaded() || baseContentItem2.isDownloading())) {
                        C12357a.f44236a.getClass();
                        C12357a.m16309e(baseContentItem4, z13);
                    } else {
                        baseContentItem3.isDownloaded();
                        baseContentItem2.isDownloading();
                    }
                }
            }
        }, C1369o.m2308e());
        return Unit.f64582a;
    }
}
