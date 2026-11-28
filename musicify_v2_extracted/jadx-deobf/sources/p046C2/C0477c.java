package p046C2;

import android.content.Context;
import android.os.RemoteException;
import android.text.format.Formatter;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10568I;
import com.apple.android.music.C10577L;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings.services.DownloadManagerMigrationStepService;
import com.apple.android.music.utils.C15483B0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p006A6.C0076b;
import p047C3.C0497K;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p069D3.C0782j;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0873e;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p117F8.EnumC1351h;
import p118F9.C1356b;
import p126Fh.C1434a;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p159H8.C1909b;
import p177I6.AbstractC2287V;
import p177I6.C2280N;
import p196J4.C2694e1;
import p196J4.C2751n4;
import p196J4.C2754o1;
import p196J4.InterfaceC2770r;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p452Ve.InterfaceC7197g;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p521Z3.C8192f;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18831z;
import p712ja.C19379H;
import p712ja.C19383J;
import p870s8.C23119a;
import p877t4.C23269d;
import p987z3.C25721W;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import p992z8.C25755a;
import p992z8.C25758d;
import p992z8.C25762h;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: C2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0477c implements InterfaceC7197g, InterfaceC0871c, C0549w.a, C2694e1.c, InterfaceC0540o, InterfaceC0873e, InterfaceC10411b0, InterfaceC10427i0, C0782j.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1589a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1590b;

    public /* synthetic */ C0477c(Object obj, int i10) {
        this.f1589a = i10;
        this.f1590b = obj;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) throws Throwable {
        File file;
        AbstractC25927m abstractC25927mM32286e;
        Object obj2 = this.f1590b;
        switch (this.f1589a) {
            case 5:
                ((C2751n4) obj).mo4074E((C25746y) obj2);
                return;
            case 6:
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                int i10 = DownloadManagerMigrationStepService.f50584c;
                DownloadManagerMigrationStepService downloadManagerMigrationStepService = (DownloadManagerMigrationStepService) obj2;
                if (abstractC10525l.getItemCount() <= 0) {
                    downloadManagerMigrationStepService.f50585a = true;
                    return;
                }
                downloadManagerMigrationStepService.f50586b = new File(downloadManagerMigrationStepService.getApplicationContext().getCacheDir(), "downloaded_asset_file_size_migration.json");
                Context context = downloadManagerMigrationStepService.getApplicationContext();
                C18823r c18823r = C15483B0.f52437a;
                C19981l.m26525g(context, "context");
                int itemCount = abstractC10525l.getItemCount();
                C18810e c18810e = new C18810e();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i11);
                    if (itemAtIndex instanceof PlaybackItem) {
                        PlaybackItem playbackItem = (PlaybackItem) itemAtIndex;
                        int contentType = playbackItem.getContentType();
                        C12357a c12357a = C12357a.f44236a;
                        File file2 = (contentType == 2 || contentType == 30 || contentType == 27) ? new File(C12348a.m16286b(context), C0002c.m10d(playbackItem.getId(), ".m4v")) : C12348a.m16285a(context, playbackItem);
                        if (file2 == null || !file2.exists()) {
                            playbackItem.getId();
                            playbackItem.getPersistentId();
                            playbackItem.getContentType();
                        } else {
                            playbackItem.getId();
                            playbackItem.getPersistentId();
                            playbackItem.getContentType();
                            file2.getName();
                            Formatter.formatFileSize(context, file2.length());
                            C18831z c18831z = new C18831z();
                            c18831z.m25080b(C18818m.m25061c(String.valueOf(playbackItem.getPersistentId())), "item_pid");
                            c18831z.m25080b(C18818m.m25061c(String.valueOf(file2.length() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))), "file_size");
                            c18810e.m25055a(c18831z.m25079a());
                        }
                    } else {
                        itemAtIndex.getId();
                        itemAtIndex.getPersistentId();
                        itemAtIndex.getContentType();
                    }
                }
                C18809d c18809dM25056b = c18810e.m25056b();
                C18831z c18831z2 = new C18831z();
                c18831z2.m25080b(c18809dM25056b, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
                String string = c18831z2.m25079a().toString();
                try {
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(downloadManagerMigrationStepService.f50586b));
                        bufferedWriter.write(string);
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        downloadManagerMigrationStepService.f50585a = true;
                        break;
                    } catch (IOException e10) {
                        e10.getMessage();
                        downloadManagerMigrationStepService.f50585a = false;
                        break;
                    }
                    abstractC10525l.release();
                    boolean z10 = downloadManagerMigrationStepService.f50585a;
                    if (!z10 || (file = downloadManagerMigrationStepService.f50586b) == null) {
                        if (z10) {
                            C19383J c19383j = C19383J.f62054a;
                            C7858c c7858c = C4087Y.f13770a;
                            C4101g.m6222d(ExecutorC7857b.f26834b, new C19379H(true, null));
                            return;
                        }
                        return;
                    }
                    file.getAbsolutePath();
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null) {
                        return;
                    }
                    String absolutePath = downloadManagerMigrationStepService.f50586b.getAbsolutePath();
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.isReady()) {
                        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                        C2280N c2280n = new C2280N(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "N", c10503a);
                        c2280n.f7328f = sVMediaLibraryPtr;
                        c2280n.f7329g = absolutePath;
                        ExecutorService executorService = AbstractC2287V.f7345e;
                        C4518o c4518o = C7482a.f25397a;
                        C3761o c3761oM32296l = c2280n.m32296l(new C4507d(executorService));
                        C1002a c1002a = c10503a.f38368d;
                        abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2280n, c1002a)), new C1569h(c2280n, c1002a)), new C1571j(c2280n, c1002a));
                    } else {
                        abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("updateEntitiesMetadata error, state = " + c10503a.f38372h));
                    }
                    abstractC25927mM32286e.m32295j(new C1356b(4), C1434a.f4452e);
                    return;
                } catch (Throwable th2) {
                    abstractC10525l.release();
                    throw th2;
                }
            default:
                ((LibraryCollectionPlaybackQueueItemProvider) obj2).lambda$resolveCloudAlbumIds$1((Throwable) obj);
                return;
        }
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        EnumC1351h enumC1351h;
        C1909b queueItem = (C1909b) obj;
        InterfaceC25760f assetDownloadable = (InterfaceC25760f) obj2;
        C19981l.m26525g(queueItem, "queueItem");
        C19981l.m26525g(assetDownloadable, "assetDownloadable");
        ArrayList arrayList = new ArrayList();
        C25758d c25758d = assetDownloadable instanceof C25758d ? (C25758d) assetDownloadable : null;
        C25755a c25755a = c25758d != null ? c25758d.f89213y : null;
        if (c25755a == null || (enumC1351h = c25755a.f89204m) == null) {
            enumC1351h = EnumC1351h.STORE_ERROR;
        }
        EnumC1351h enumC1351h2 = enumC1351h;
        if ((c25755a != null ? c25755a.f89198g : null) != null) {
            arrayList.add(assetDownloadable);
            String str = c25755a.f89198g;
        } else {
            Objects.toString(enumC1351h2);
        }
        return new C25762h(queueItem, arrayList, (C23119a) this.f1590b, enumC1351h2, c25755a != null ? c25755a.f89205n : null);
    }

    @Override // p069D3.C0782j.b
    /* JADX INFO: renamed from: b */
    public void mo828b(long j10, C0497K c0497k) {
        C8192f.m10721a(j10, c0497k, ((C23269d) this.f1590b).f77659J);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4421X2(((C2694e1) this.f1590b).f8594c, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$20((AlbumPageController) this.f1590b, (C10577L) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f1589a) {
            case 2:
                cVar.onVideoSizeChanged((C25721W) this.f1590b);
                break;
            default:
                cVar.onPlayWhenReadyChanged(((C2754o1.c) this.f1590b).f8969a.f8920v, 4);
                break;
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        CollaboratorsEpoxyController.buildModels$lambda$14$lambda$13((CollaboratorsEpoxyController) this.f1590b, (C10568I) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30998c;
        ((C0484j) this.f1590b).invoke(obj);
    }
}
