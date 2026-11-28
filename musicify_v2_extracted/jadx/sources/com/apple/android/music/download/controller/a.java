package com.apple.android.music.download.controller;

import D8.f;
import G8.A;
import M5.B;
import M5.C1645e;
import M5.EnumC1649i;
import M5.s;
import N5.Z;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.K;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import androidx.work.impl.utils.h;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.download.g;
import com.apple.android.music.download.v3.artwork.ArtworkRepairWorker;
import com.apple.android.music.download.v3.lyrics.OfflineLyricsBackFillWorker;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4172s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p144gc.d;
import p150gi.i;
import p202ja.C5143u0;
import p202ja.J;
import p297o7.ViewOnClickListenerC5602l;
import p297o7.ViewOnClickListenerC5603m;
import p308oi.p;
import p398t8.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile DownloadService.d f43027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f43028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f43029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f43030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ServiceConnectionC0514a f43031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f43032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f43033i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C2505d f43035k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43025a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f43026b = a.class.getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f43034j = new Object();

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ServiceConnectionC0514a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName name, IBinder service) {
            l.g(name, "name");
            l.g(service, "service");
            DownloadService.d dVar = service instanceof DownloadService.d ? (DownloadService.d) service : null;
            if (dVar == null) {
                synchronized (a.f43034j) {
                    a.f43032h = false;
                    Unit unit = Unit.f62964a;
                }
                return;
            }
            synchronized (a.f43034j) {
                try {
                    a.f43027c = dVar;
                    dVar.e();
                    a.f43032h = false;
                    Iterator it = a.f43030f.iterator();
                    l.f(it, "iterator(...)");
                    while (it.hasNext()) {
                        dVar.d((p398t8.c) it.next());
                    }
                    a.f43030f.clear();
                    dVar.d(e.f76164b.a());
                    ConcurrentLinkedQueue concurrentLinkedQueue = a.f43028d;
                    boolean zIsEmpty = concurrentLinkedQueue.isEmpty();
                    Iterator it2 = concurrentLinkedQueue.iterator();
                    while (it2.hasNext()) {
                        dVar.a((BaseContentItem) it2.next(), a.f43033i);
                    }
                    a.f43028d.clear();
                    Iterator it3 = a.f43029e.iterator();
                    while (it3.hasNext()) {
                        dVar.c((B8.b) it3.next());
                    }
                    a.f43029e.clear();
                    J.f60481a.getClass();
                    J.g().h(J.f60490j, Boolean.TRUE);
                    if (zIsEmpty) {
                        dVar.b(a.k());
                    }
                    Unit unit2 = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C4172s.b bVar = C4172s.f51405c;
            Objects.toString(bVar.a().f51410b);
            if (bVar.a().f51410b == C4172s.c.WAITING_TO_DOWNLOAD) {
                dVar.d(bVar.a());
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            l.g(name, "name");
            synchronized (a.f43034j) {
                a.f43027c = null;
                a.f43032h = false;
                Unit unit = Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43036a;

        static {
            int[] iArr = new int[B8.a.EnumC0014a.values().length];
            try {
                iArr[B8.a.EnumC0014a.ERROR_LOW_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B8.a.EnumC0014a.SERVER_SLOT_UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B8.a.EnumC0014a.SERVER_ERROR_ITEMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[B8.a.EnumC0014a.SERVER_CONSTRAINT_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[B8.a.EnumC0014a.ERROR_EXPLICIT_ITEM_DETECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f43036a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.controller.DownloadHelper$download$4", f = "DownloadHelper.kt", l = {BR.offline}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseContentItem f43038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f43039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p379s8.c f43040d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseContentItem baseContentItem, Context context, p379s8.c cVar, Continuation continuation) {
            super(2, continuation);
            this.f43038b = baseContentItem;
            this.f43039c = context;
            this.f43040d = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f43038b, this.f43039c, this.f43040d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43037a;
            if (i10 == 0) {
                r.b(obj);
                this.f43037a = 1;
                obj = C4153i.b(this.f43038b, this.f43039c, true, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.f43040d.invoke();
            } else {
                K.c(Log.d(a.f43026b, "Not allowed, content ratings"));
            }
            return Unit.f62964a;
        }
    }

    static {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        f43035k = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        s sVar = s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        s networkType = s.UNMETERED;
        l.g(networkType, "networkType");
        C1645e c1645e = new C1645e(new h(null), networkType, false, true, false, false, -1L, -1L, v.R0(linkedHashSet));
        B.a aVar = new B.a(ArtworkRepairWorker.class, 24L, TimeUnit.HOURS);
        aVar.f12244b.f22178j = c1645e;
        aVar.f12245c.add("ArtworkRepairWorker");
        B bA = aVar.a();
        Z zF = Z.f(contextA);
        l.f(zF, "getInstance(...)");
        zF.d("ArtworkRepairWorker", EnumC1649i.KEEP, bA);
        l.f(Z.f(AppleMusicApplication.a.a()), "getInstance(...)");
        new C1645e(new h(null), networkType, false, false, false, false, -1L, -1L, v.R0(new LinkedHashSet()));
        int i10 = OfflineLyricsBackFillWorker.f43059a;
        f43028d = new ConcurrentLinkedQueue();
        f43029e = new ConcurrentLinkedQueue();
        f43030f = new ConcurrentLinkedQueue();
        f43031g = new ServiceConnectionC0514a();
    }

    public static final void a() {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        if (dVar == null || (downloadService = dVar.f43022f.get()) == null) {
            return;
        }
        int i10 = DownloadService.f43003M;
        downloadService.b();
    }

    public static final void b(BaseContentItem item) {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        if (dVar == null || (downloadService = dVar.f43022f.get()) == null) {
            return;
        }
        E8.e eVar = downloadService.f43008c;
        eVar.getClass();
        l.g(item, "item");
        eVar.f3273f.w(item);
        f fVar = f.f2775a;
        String id2 = item.getId();
        l.f(id2, "getId(...)");
        fVar.getClass();
        ConcurrentHashMap<String, InterfaceC1721r0> concurrentHashMap = f.f2778d;
        InterfaceC1721r0 interfaceC1721r0 = concurrentHashMap.get(id2);
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        concurrentHashMap.remove(id2);
        f.f2777c.remove(id2);
    }

    public static final void c(final Context context, BaseContentItem downloadItem, boolean z10, boolean z11, boolean z12) {
        boolean zBooleanValue;
        BaseActivity baseActivity;
        l.g(context, "context");
        l.g(downloadItem, "downloadItem");
        downloadItem.getId();
        downloadItem.getTitle();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return;
        }
        Qb.a.f15781a.getClass();
        if (!Qb.a.j()) {
            p248lh.b.b().f(new UpsellEvent(downloadItem));
            return;
        }
        if (MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
            if (context instanceof Activity) {
                baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                if (baseActivity != null) {
                    C3368b.c cVar = new C3368b.c();
                    BaseActivity baseActivity2 = (BaseActivity) context;
                    cVar.f40223a = baseActivity2.getResources().getString(R.string.move_offline_assets_while_downloading_alert_title);
                    cVar.f40224b = MediaTransferService.f49219e == g.SDCARD ? baseActivity2.getResources().getString(R.string.move_offline_assets_to_sdcard_while_downloading_alert_message) : baseActivity2.getResources().getString(R.string.move_offline_assets_to_device_while_downloading_alert_message);
                    baseActivity.l0(cVar);
                    return;
                }
                return;
            }
            return;
        }
        f43025a.getClass();
        d.d().getClass();
        boolean z13 = false;
        if (d.g()) {
            zBooleanValue = false;
        } else {
            C5143u0.f60961a.getClass();
            zBooleanValue = ((Boolean) C5143u0.j().d(C5143u0.f60974o, Boolean.FALSE)).booleanValue();
        }
        if (zBooleanValue && !z10) {
            ArrayList arrayList = new ArrayList();
            Resources resources = context.getResources();
            int i10 = 1;
            arrayList.add(new C3368b.d(resources.getString(R.string.disable_data_saver_download_dialog_positive), new ViewOnClickListenerC5602l(context, i10, downloadItem)));
            arrayList.add(new C3368b.d(resources.getString(R.string.disable_data_saver_download_dialog_negative), new ViewOnClickListenerC5603m(context, i10, downloadItem)));
            baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
            if (baseActivity != null) {
                baseActivity.n0(resources.getString(R.string.disable_data_saver_download_dialog_title), arrayList, resources.getString(R.string.disable_data_saver_download_dialog_message));
                return;
            }
            return;
        }
        if (z11 && z12) {
            z13 = true;
        }
        d.d().getClass();
        if (!d.f(context)) {
            if (z13) {
                e(downloadItem, true);
                return;
            } else {
                d.d().getClass();
                d.i(context);
                return;
            }
        }
        if (!J.d()) {
            d.d().getClass();
            if (d.e(context)) {
                if (context instanceof BaseActivity) {
                    ArrayList arrayList2 = new ArrayList();
                    BaseActivity baseActivity3 = (BaseActivity) context;
                    arrayList2.add(new C3368b.d(baseActivity3.getResources().getString(R.string.ok), null));
                    arrayList2.add(new C3368b.d(baseActivity3.getResources().getString(R.string.connect_to_wifi_btn_title), new View.OnClickListener() { // from class: s8.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            M9.p.d(context, R.id.action_settings, null, 6);
                        }
                    }));
                    baseActivity3.n0(baseActivity3.getResources().getString(R.string.connect_to_wifi_to_download_title), arrayList2, baseActivity3.getResources().getString(R.string.connect_to_wifi_to_download_description));
                    return;
                }
                return;
            }
        }
        p379s8.c cVar2 = new p379s8.c(downloadItem, context, z11, z12);
        if (downloadItem.getContentType() == 30 || downloadItem.getContentType() == 27) {
            C1699g.c(f43035k, null, null, new c(downloadItem, context, cVar2, null), 3);
        } else {
            cVar2.invoke();
        }
    }

    public static /* synthetic */ void d(Context context, BaseContentItem baseContentItem, boolean z10, int i10) {
        boolean z11 = (i10 & 4) == 0;
        boolean z12 = (i10 & 8) == 0;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        c(context, baseContentItem, z11, z12, z10);
    }

    public static void e(BaseContentItem baseContentItem, boolean z10) {
        baseContentItem.getId();
        baseContentItem.getTitle();
        synchronized (f43034j) {
            try {
                DownloadService.d dVar = f43027c;
                if (dVar == null) {
                    f43033i = z10;
                    f43028d.add(baseContentItem);
                    s();
                } else {
                    dVar.a(baseContentItem, z10);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final p398t8.d f() {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        if (dVar == null || (downloadService = dVar.f43022f.get()) == null) {
            return null;
        }
        return downloadService.f43006a.f75483k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final float g(String str) {
        DownloadService.d dVar = f43027c;
        if (dVar == null) {
            return -1.0f;
        }
        DownloadService downloadService = dVar.f43022f.get();
        if (downloadService == null) {
            return 0.0f;
        }
        p379s8.g gVar = downloadService.f43006a;
        if (gVar.f75482j.containsKey(str)) {
            return ((Float) gVar.f75482j.get(str)).floatValue();
        }
        return 0.0f;
    }

    public static int h(int i10) {
        if (i10 == 3) {
            return R.drawable.ic_actionitem_downloaded;
        }
        if (i10 == 4 || i10 == 8) {
            return R.drawable.ic_actionitem_queued_download;
        }
        if (i10 != 9) {
            return 0;
        }
        return R.drawable.ic_actionitem_pause;
    }

    public static int i(MediaEntity mediaEntity) {
        if (mediaEntity != null && ((mediaEntity instanceof Song) || (mediaEntity instanceof MusicVideo) || (mediaEntity instanceof Movie) || (mediaEntity instanceof TvEpisode))) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            int actionButtonState = libraryAttributes != null ? libraryAttributes.getActionButtonState() : 0;
            mediaEntity.getTitle();
            mediaEntity.getId();
            mediaEntity.getPersistentId();
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            if (jLongValue > 0) {
                e.a aVar = e.f76164b;
                if (!aVar.a().b(String.valueOf(jLongValue))) {
                    e eVarA = aVar.a();
                    String id2 = String.valueOf(jLongValue);
                    l.g(id2, "id");
                    p398t8.d dVar = eVarA.f76166a.get(id2);
                    if (dVar == null || dVar != p398t8.d.REQUEST_RECEIVED) {
                        e eVarA2 = aVar.a();
                        String id3 = String.valueOf(jLongValue);
                        l.g(id3, "id");
                        p398t8.d dVar2 = eVarA2.f76166a.get(id3);
                        if (dVar2 != null && dVar2 == p398t8.d.START) {
                            return 9;
                        }
                    } else if (m()) {
                        return 9;
                    }
                } else if (m()) {
                    return 9;
                }
                return 8;
            }
            if (!mediaEntity.isAvailable()) {
                return 10;
            }
            if (actionButtonState == 2 || actionButtonState == 4 || actionButtonState == 8) {
                return actionButtonState;
            }
            if (libraryAttributes != null && libraryAttributes.getIsDownloaded()) {
                return 3;
            }
        }
        return 0;
    }

    public static boolean j(MediaEntity entity, int i10) {
        l.g(entity, "entity");
        LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes == null) {
            return false;
        }
        int libraryItemCount = albumLibraryAttributes.getLibraryItemCount();
        int downloadedItemCount = albumLibraryAttributes.getDownloadedItemCount();
        int availableItemCount = albumLibraryAttributes.getAvailableItemCount();
        if (i10 == 1) {
            if (libraryItemCount <= 0 || downloadedItemCount <= 0 || availableItemCount <= 0) {
                return false;
            }
            if (libraryItemCount > downloadedItemCount && availableItemCount > downloadedItemCount) {
                return false;
            }
        } else if (downloadedItemCount <= 0 || availableItemCount <= 0 || availableItemCount > downloadedItemCount) {
            return false;
        }
        return true;
    }

    public static final boolean k() {
        d.d().getClass();
        if (d.g()) {
            return true;
        }
        f43025a.getClass();
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.a.a()) && J.d();
    }

    public static final boolean l() {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        return (dVar == null || (downloadService = dVar.f43022f.get()) == null || downloadService.f43008c.f3269b.b() <= 0) ? false : true;
    }

    public static final boolean m() {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        return (dVar == null || (downloadService = dVar.f43022f.get()) == null || !downloadService.f43008c.f3279y.get()) ? false : true;
    }

    public static final boolean n(BaseContentItem contentItem) {
        DownloadService downloadService;
        DownloadService.d dVar = f43027c;
        if (dVar == null || (downloadService = dVar.f43022f.get()) == null) {
            return false;
        }
        E8.e eVar = downloadService.f43008c;
        eVar.getClass();
        l.g(contentItem, "contentItem");
        return eVar.f3273f.c(contentItem) == A.DOWNLOADING;
    }

    public static boolean o(Playlist playlist) {
        LibraryAttributes libraryAttributes;
        return (playlist == null || (libraryAttributes = playlist.getLibraryAttributes()) == null || !libraryAttributes.getIsDownloaded()) ? false : true;
    }

    public static final void p() {
        DownloadService.d dVar = f43027c;
        if (dVar == null) {
            return;
        }
        DownloadService downloadService = dVar.f43022f.get();
        if (downloadService != null) {
            downloadService.f43008c.h();
        }
        J.f60481a.getClass();
        J.g().h(J.f60488h, Boolean.TRUE);
    }

    public static final void q(p398t8.c listener) {
        l.g(listener, "listener");
        synchronized (f43034j) {
            try {
                DownloadService.d dVar = f43027c;
                if (dVar != null) {
                    listener.toString();
                    dVar.d(listener);
                } else {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f43030f;
                    concurrentLinkedQueue.size();
                    if (f43032h) {
                        concurrentLinkedQueue.add(listener);
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void r() {
        DownloadService.d dVar = f43027c;
        if (dVar == null) {
            return;
        }
        DownloadService downloadService = dVar.f43022f.get();
        if (downloadService != null) {
            downloadService.f43008c.g(false);
        }
        J.f60481a.getClass();
        J.g().h(J.f60488h, Boolean.FALSE);
    }

    public static final void s() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        synchronized (f43034j) {
            if (f43032h) {
                return;
            }
            if (f43027c != null) {
                return;
            }
            f43032h = true;
            Unit unit = Unit.f62964a;
            Intent intent = new Intent(contextA, (Class<?>) DownloadService.class);
            try {
                contextA.startForegroundService(intent);
                ServiceConnectionC0514a serviceConnectionC0514a = f43031g;
                if (serviceConnectionC0514a != null) {
                    contextA.bindService(intent, serviceConnectionC0514a, 16);
                }
            } catch (Exception unused) {
                synchronized (f43034j) {
                    f43032h = false;
                    Unit unit2 = Unit.f62964a;
                }
            }
        }
    }

    public static final void t() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        ServiceConnectionC0514a serviceConnectionC0514a = f43031g;
        if (serviceConnectionC0514a == null) {
            return;
        }
        try {
            try {
                contextA.unbindService(serviceConnectionC0514a);
                p144gc.e eVar = d.d().f58710a;
                if (eVar != null) {
                    try {
                        if (eVar.f58719a) {
                            contextA.getApplicationContext().unregisterReceiver(eVar);
                            eVar.f58719a = false;
                        }
                    } catch (Exception unused) {
                    }
                }
                synchronized (f43034j) {
                    f43027c = null;
                    f43032h = false;
                    Unit unit = Unit.f62964a;
                }
            } catch (IllegalArgumentException unused2) {
                synchronized (f43034j) {
                    f43027c = null;
                    f43032h = false;
                    Unit unit2 = Unit.f62964a;
                }
            }
        } catch (Throwable th2) {
            synchronized (f43034j) {
                f43027c = null;
                f43032h = false;
                Unit unit3 = Unit.f62964a;
                throw th2;
            }
        }
    }

    public static final void u(p398t8.c cVar) {
        DownloadService downloadService;
        if (cVar != null) {
            DownloadService.d dVar = f43027c;
            if (dVar != null && (downloadService = dVar.f43022f.get()) != null) {
                p379s8.g gVar = downloadService.f43006a;
                if (gVar.f75480h.containsKey(cVar)) {
                    ((Ah.b) gVar.f75480h.remove(cVar)).dispose();
                }
            }
            f43030f.remove(cVar);
        }
    }
}
