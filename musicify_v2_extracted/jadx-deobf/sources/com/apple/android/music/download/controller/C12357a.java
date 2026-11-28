package com.apple.android.music.download.controller;

import ai.C8541r;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.p585v3.artwork.ArtworkRepairWorker;
import com.apple.android.music.download.p585v3.lyrics.OfflineLyricsBackFillWorker;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15585s;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p030B8.C0265a;
import p030B8.InterfaceC0266b;
import p074D8.C0821f;
import p096E8.C1034e;
import p138G8.EnumC1579A;
import p149Gj.C1725p;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.EnumC3630i;
import p258M5.EnumC3640s;
import p262M9.C3671p;
import p279N5.C3870Z;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p347Qb.C4777a;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p658gc.C18716e;
import p712ja.C19383J;
import p712ja.C19465u0;
import p753lh.C20390b;
import p792o7.ViewOnClickListenerC21105l;
import p792o7.ViewOnClickListenerC21107m;
import p803oi.InterfaceC21237p;
import p870s8.C23121c;
import p870s8.C23125g;
import p881t8.C23304e;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: com.apple.android.music.download.controller.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12357a {

    /* JADX INFO: renamed from: c */
    public static volatile DownloadService.BinderC12354d f44238c;

    /* JADX INFO: renamed from: d */
    public static final ConcurrentLinkedQueue f44239d;

    /* JADX INFO: renamed from: e */
    public static final ConcurrentLinkedQueue f44240e;

    /* JADX INFO: renamed from: f */
    public static final ConcurrentLinkedQueue f44241f;

    /* JADX INFO: renamed from: g */
    public static final a f44242g;

    /* JADX INFO: renamed from: h */
    public static boolean f44243h;

    /* JADX INFO: renamed from: i */
    public static boolean f44244i;

    /* JADX INFO: renamed from: k */
    public static final C6877d f44246k;

    /* JADX INFO: renamed from: a */
    public static final C12357a f44236a = new C12357a();

    /* JADX INFO: renamed from: b */
    public static final String f44237b = C12357a.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    public static final Object f44245j = new Object();

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName name, IBinder service) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(service, "service");
            DownloadService.BinderC12354d binderC12354d = service instanceof DownloadService.BinderC12354d ? (DownloadService.BinderC12354d) service : null;
            if (binderC12354d == null) {
                synchronized (C12357a.f44245j) {
                    C12357a.f44243h = false;
                    Unit unit = Unit.f64582a;
                }
                return;
            }
            synchronized (C12357a.f44245j) {
                try {
                    C12357a.f44238c = binderC12354d;
                    binderC12354d.m16304e();
                    C12357a.f44243h = false;
                    Iterator it = C12357a.f44241f.iterator();
                    C19981l.m26524f(it, "iterator(...)");
                    while (it.hasNext()) {
                        binderC12354d.m16303d((InterfaceC23302c) it.next());
                    }
                    C12357a.f44241f.clear();
                    binderC12354d.m16303d(C23304e.f77909b.m29612a());
                    ConcurrentLinkedQueue concurrentLinkedQueue = C12357a.f44239d;
                    boolean zIsEmpty = concurrentLinkedQueue.isEmpty();
                    Iterator it2 = concurrentLinkedQueue.iterator();
                    while (it2.hasNext()) {
                        binderC12354d.m16300a((BaseContentItem) it2.next(), C12357a.f44244i);
                    }
                    C12357a.f44239d.clear();
                    Iterator it3 = C12357a.f44240e.iterator();
                    while (it3.hasNext()) {
                        binderC12354d.m16302c((InterfaceC0266b) it3.next());
                    }
                    C12357a.f44240e.clear();
                    C19383J.f62054a.getClass();
                    C19383J.m25691g().m25683h(C19383J.f62063j, Boolean.TRUE);
                    if (zIsEmpty) {
                        binderC12354d.m16301b(C12357a.m16315k());
                    }
                    Unit unit2 = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C15585s.b bVar = C15585s.f52788c;
            Objects.toString(bVar.m19476a().f52793b);
            if (bVar.m19476a().f52793b == C15585s.c.WAITING_TO_DOWNLOAD) {
                binderC12354d.m16303d(bVar.m19476a());
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            C19981l.m26525g(name, "name");
            synchronized (C12357a.f44245j) {
                C12357a.f44238c = null;
                C12357a.f44243h = false;
                Unit unit = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44247a;

        static {
            int[] iArr = new int[C0265a.a.values().length];
            try {
                iArr[C0265a.a.ERROR_LOW_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C0265a.a.SERVER_SLOT_UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C0265a.a.SERVER_ERROR_ITEMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C0265a.a.SERVER_CONSTRAINT_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C0265a.a.ERROR_EXPLICIT_ITEM_DETECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f44247a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.download.controller.DownloadHelper$download$4", m24904f = "DownloadHelper.kt", m24905l = {C13449BR.offline}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44248a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseContentItem f44249b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f44250c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C23121c f44251d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseContentItem baseContentItem, Context context, C23121c c23121c, Continuation continuation) {
            super(2, continuation);
            this.f44249b = baseContentItem;
            this.f44250c = context;
            this.f44251d = c23121c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f44249b, this.f44250c, this.f44251d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44248a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f44248a = 1;
                obj = C15564i.m19420b(this.f44249b, this.f44250c, true, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.f44251d.invoke();
            } else {
                C4060K.m6151c(Log.d(C12357a.f44237b, "Not allowed, content ratings"));
            }
            return Unit.f64582a;
        }
    }

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        f44246k = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC3640s networkType = EnumC3640s.UNMETERED;
        C19981l.m26525g(networkType, "networkType");
        C3626e c3626e = new C3626e(new C9564h(null), networkType, false, true, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
        C3614B.a aVar = new C3614B.a(ArtworkRepairWorker.class, 24L, TimeUnit.HOURS);
        aVar.f12396b.f22461j = c3626e;
        aVar.f12397c.add("ArtworkRepairWorker");
        C3614B c3614bM5630a = aVar.m5630a();
        C3870Z c3870zM5949f = C3870Z.m5949f(contextM15193a);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5952d("ArtworkRepairWorker", EnumC3630i.KEEP, c3614bM5630a);
        C19981l.m26524f(C3870Z.m5949f(AppleMusicApplication.C10541a.m15193a()), "getInstance(...)");
        new C3626e(new C9564h(null), networkType, false, false, false, false, -1L, -1L, C10083v.m14433R0(new LinkedHashSet()));
        int i10 = OfflineLyricsBackFillWorker.f44270a;
        f44239d = new ConcurrentLinkedQueue();
        f44240e = new ConcurrentLinkedQueue();
        f44241f = new ConcurrentLinkedQueue();
        f44242g = new a();
    }

    /* JADX INFO: renamed from: a */
    public static final void m16305a() {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null) {
            return;
        }
        int i10 = DownloadService.f44213M;
        downloadService.m16294b();
    }

    /* JADX INFO: renamed from: b */
    public static final void m16306b(BaseContentItem item) {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null) {
            return;
        }
        C1034e c1034e = downloadService.f44218c;
        c1034e.getClass();
        C19981l.m26525g(item, "item");
        c1034e.f3278f.m2697w(item);
        C0821f c0821f = C0821f.f2777a;
        String id2 = item.getId();
        C19981l.m26524f(id2, "getId(...)");
        c0821f.getClass();
        ConcurrentHashMap<String, InterfaceC4124r0> concurrentHashMap = C0821f.f2780d;
        InterfaceC4124r0 interfaceC4124r0 = concurrentHashMap.get(id2);
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        concurrentHashMap.remove(id2);
        C0821f.f2779c.remove(id2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m16307c(final Context context, BaseContentItem downloadItem, boolean z10, boolean z11, boolean z12) {
        boolean zBooleanValue;
        BaseActivity baseActivity;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(downloadItem, "downloadItem");
        downloadItem.getId();
        downloadItem.getTitle();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return;
        }
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            C20390b.m26863b().m26867f(new UpsellEvent(downloadItem));
            return;
        }
        if (MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
            if (context instanceof Activity) {
                baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                if (baseActivity != null) {
                    C11378b.c cVar = new C11378b.c();
                    BaseActivity baseActivity2 = (BaseActivity) context;
                    cVar.f41406a = baseActivity2.getResources().getString(R.string.move_offline_assets_while_downloading_alert_title);
                    cVar.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? baseActivity2.getResources().getString(R.string.move_offline_assets_to_sdcard_while_downloading_alert_message) : baseActivity2.getResources().getString(R.string.move_offline_assets_to_device_while_downloading_alert_message);
                    baseActivity.mo15647l0(cVar);
                    return;
                }
                return;
            }
            return;
        }
        f44236a.getClass();
        C18715d.m24829d().getClass();
        boolean z13 = false;
        if (C18715d.m24832g()) {
            zBooleanValue = false;
        } else {
            C19465u0.f62547a.getClass();
            zBooleanValue = ((Boolean) C19465u0.m25828j().m25679d(C19465u0.f62561o, Boolean.FALSE)).booleanValue();
        }
        if (zBooleanValue && !z10) {
            ArrayList arrayList = new ArrayList();
            Resources resources = context.getResources();
            int i10 = 1;
            arrayList.add(new C11378b.d(resources.getString(R.string.disable_data_saver_download_dialog_positive), new ViewOnClickListenerC21105l(context, i10, downloadItem)));
            arrayList.add(new C11378b.d(resources.getString(R.string.disable_data_saver_download_dialog_negative), new ViewOnClickListenerC21107m(context, i10, downloadItem)));
            baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
            if (baseActivity != null) {
                baseActivity.m15648n0(resources.getString(R.string.disable_data_saver_download_dialog_title), arrayList, resources.getString(R.string.disable_data_saver_download_dialog_message));
                return;
            }
            return;
        }
        if (z11 && z12) {
            z13 = true;
        }
        C18715d.m24829d().getClass();
        if (!C18715d.m24831f(context)) {
            if (z13) {
                m16309e(downloadItem, true);
                return;
            } else {
                C18715d.m24829d().getClass();
                C18715d.m24834i(context);
                return;
            }
        }
        if (!C19383J.m25688d()) {
            C18715d.m24829d().getClass();
            if (C18715d.m24830e(context)) {
                if (context instanceof BaseActivity) {
                    ArrayList arrayList2 = new ArrayList();
                    BaseActivity baseActivity3 = (BaseActivity) context;
                    arrayList2.add(new C11378b.d(baseActivity3.getResources().getString(R.string.ok), null));
                    arrayList2.add(new C11378b.d(baseActivity3.getResources().getString(R.string.connect_to_wifi_btn_title), new View.OnClickListener() { // from class: s8.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C3671p.m5687d(context, R.id.action_settings, null, 6);
                        }
                    }));
                    baseActivity3.m15648n0(baseActivity3.getResources().getString(R.string.connect_to_wifi_to_download_title), arrayList2, baseActivity3.getResources().getString(R.string.connect_to_wifi_to_download_description));
                    return;
                }
                return;
            }
        }
        C23121c c23121c = new C23121c(downloadItem, context, z11, z12);
        if (downloadItem.getContentType() == 30 || downloadItem.getContentType() == 27) {
            C4101g.m6221c(f44246k, null, null, new c(downloadItem, context, c23121c, null), 3);
        } else {
            c23121c.invoke();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m16308d(Context context, BaseContentItem baseContentItem, boolean z10, int i10) {
        boolean z11 = (i10 & 4) == 0;
        boolean z12 = (i10 & 8) == 0;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        m16307c(context, baseContentItem, z11, z12, z10);
    }

    /* JADX INFO: renamed from: e */
    public static void m16309e(BaseContentItem baseContentItem, boolean z10) {
        baseContentItem.getId();
        baseContentItem.getTitle();
        synchronized (f44245j) {
            try {
                DownloadService.BinderC12354d binderC12354d = f44238c;
                if (binderC12354d == null) {
                    f44244i = z10;
                    f44239d.add(baseContentItem);
                    m16323s();
                } else {
                    binderC12354d.m16300a(baseContentItem, z10);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final EnumC23303d m16310f() {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null) {
            return null;
        }
        return downloadService.f44216a.f77214k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final float m16311g(String str) {
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null) {
            return -1.0f;
        }
        DownloadService downloadService = binderC12354d.f44233f.get();
        if (downloadService == null) {
            return 0.0f;
        }
        C23125g c23125g = downloadService.f44216a;
        if (c23125g.f77213j.containsKey(str)) {
            return ((Float) c23125g.f77213j.get(str)).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    public static int m16312h(int i10) {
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

    /* JADX INFO: renamed from: i */
    public static int m16313i(MediaEntity mediaEntity) {
        if (mediaEntity != null && ((mediaEntity instanceof Song) || (mediaEntity instanceof MusicVideo) || (mediaEntity instanceof Movie) || (mediaEntity instanceof TvEpisode))) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            int actionButtonState = libraryAttributes != null ? libraryAttributes.getActionButtonState() : 0;
            mediaEntity.getTitle();
            mediaEntity.getId();
            mediaEntity.getPersistentId();
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            if (jLongValue > 0) {
                C23304e.a aVar = C23304e.f77909b;
                if (!aVar.m29612a().m29608b(String.valueOf(jLongValue))) {
                    C23304e c23304eM29612a = aVar.m29612a();
                    String id2 = String.valueOf(jLongValue);
                    C19981l.m26525g(id2, "id");
                    EnumC23303d enumC23303d = c23304eM29612a.f77911a.get(id2);
                    if (enumC23303d == null || enumC23303d != EnumC23303d.REQUEST_RECEIVED) {
                        C23304e c23304eM29612a2 = aVar.m29612a();
                        String id3 = String.valueOf(jLongValue);
                        C19981l.m26525g(id3, "id");
                        EnumC23303d enumC23303d2 = c23304eM29612a2.f77911a.get(id3);
                        if (enumC23303d2 != null && enumC23303d2 == EnumC23303d.START) {
                            return 9;
                        }
                    } else if (m16317m()) {
                        return 9;
                    }
                } else if (m16317m()) {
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

    /* JADX INFO: renamed from: j */
    public static boolean m16314j(MediaEntity entity, int i10) {
        C19981l.m26525g(entity, "entity");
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

    /* JADX INFO: renamed from: k */
    public static final boolean m16315k() {
        C18715d.m24829d().getClass();
        if (C18715d.m24832g()) {
            return true;
        }
        f44236a.getClass();
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.C10541a.m15193a()) && C19383J.m25688d();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m16316l() {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        return (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null || downloadService.f44218c.f3274b.m29413b() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m16317m() {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        return (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null || !downloadService.f44218c.f3285y.get()) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m16318n(BaseContentItem contentItem) {
        DownloadService downloadService;
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null || (downloadService = binderC12354d.f44233f.get()) == null) {
            return false;
        }
        C1034e c1034e = downloadService.f44218c;
        c1034e.getClass();
        C19981l.m26525g(contentItem, "contentItem");
        return c1034e.f3278f.m2684c(contentItem) == EnumC1579A.DOWNLOADING;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m16319o(Playlist playlist) {
        LibraryAttributes libraryAttributes;
        return (playlist == null || (libraryAttributes = playlist.getLibraryAttributes()) == null || !libraryAttributes.getIsDownloaded()) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public static final void m16320p() {
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null) {
            return;
        }
        DownloadService downloadService = binderC12354d.f44233f.get();
        if (downloadService != null) {
            downloadService.f44218c.m1749h();
        }
        C19383J.f62054a.getClass();
        C19383J.m25691g().m25683h(C19383J.f62061h, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: q */
    public static final void m16321q(InterfaceC23302c listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (f44245j) {
            try {
                DownloadService.BinderC12354d binderC12354d = f44238c;
                if (binderC12354d != null) {
                    listener.toString();
                    binderC12354d.m16303d(listener);
                } else {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f44241f;
                    concurrentLinkedQueue.size();
                    if (f44243h) {
                        concurrentLinkedQueue.add(listener);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m16322r() {
        DownloadService.BinderC12354d binderC12354d = f44238c;
        if (binderC12354d == null) {
            return;
        }
        DownloadService downloadService = binderC12354d.f44233f.get();
        if (downloadService != null) {
            downloadService.f44218c.m1748g(false);
        }
        C19383J.f62054a.getClass();
        C19383J.m25691g().m25683h(C19383J.f62061h, Boolean.FALSE);
    }

    /* JADX INFO: renamed from: s */
    public static final void m16323s() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        synchronized (f44245j) {
            if (f44243h) {
                return;
            }
            if (f44238c != null) {
                return;
            }
            f44243h = true;
            Unit unit = Unit.f64582a;
            Intent intent = new Intent(contextM15193a, (Class<?>) DownloadService.class);
            try {
                contextM15193a.startForegroundService(intent);
                a aVar = f44242g;
                if (aVar != null) {
                    contextM15193a.bindService(intent, aVar, 16);
                }
            } catch (Exception unused) {
                synchronized (f44245j) {
                    f44243h = false;
                    Unit unit2 = Unit.f64582a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m16324t() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        a aVar = f44242g;
        if (aVar == null) {
            return;
        }
        try {
            try {
                contextM15193a.unbindService(aVar);
                C18716e c18716e = C18715d.m24829d().f60267a;
                if (c18716e != null) {
                    try {
                        if (c18716e.f60276a) {
                            contextM15193a.getApplicationContext().unregisterReceiver(c18716e);
                            c18716e.f60276a = false;
                        }
                    } catch (Exception unused) {
                    }
                }
                synchronized (f44245j) {
                    f44238c = null;
                    f44243h = false;
                    Unit unit = Unit.f64582a;
                }
            } catch (IllegalArgumentException unused2) {
                synchronized (f44245j) {
                    f44238c = null;
                    f44243h = false;
                    Unit unit2 = Unit.f64582a;
                }
            }
        } catch (Throwable th2) {
            synchronized (f44245j) {
                f44238c = null;
                f44243h = false;
                Unit unit3 = Unit.f64582a;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m16325u(InterfaceC23302c interfaceC23302c) {
        DownloadService downloadService;
        if (interfaceC23302c != null) {
            DownloadService.BinderC12354d binderC12354d = f44238c;
            if (binderC12354d != null && (downloadService = binderC12354d.f44233f.get()) != null) {
                C23125g c23125g = downloadService.f44216a;
                if (c23125g.f77211h.containsKey(interfaceC23302c)) {
                    ((InterfaceC0136b) c23125g.f77211h.remove(interfaceC23302c)).dispose();
                }
            }
            f44241f.remove(interfaceC23302c);
        }
    }
}
