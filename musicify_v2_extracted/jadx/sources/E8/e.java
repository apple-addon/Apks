package E8;

import Ak.s;
import G8.A;
import G8.x;
import G8.y;
import G8.z;
import Oh.o;
import android.database.Cursor;
import android.os.SystemClock;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library3.librarypin.j;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p522zh.k;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements k<O7.d> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Ah.b f3265H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f3266L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Hh.i f3267M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DownloadService f3268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p379s8.g f3269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F8.b f3270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p379s8.a f3271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p418u8.c f3272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f3273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p436v8.b f3274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Oh.d f3275h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Oh.d f3276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.b<p454w8.c> f3277k;
    public final Xh.b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinkedHashMap f3278x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AtomicBoolean f3279y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f3282c;

        static {
            int[] iArr = new int[C8.h.a.values().length];
            try {
                iArr[C8.h.a.ON_QUEUE_RESTORED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8.h.a.ON_ITEM_ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8.h.a.ON_ITEMS_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8.h.a.ON_QUEUE_CONSUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C8.h.a.ON_QUEUE_CHANGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C8.h.a.ON_ITEM_REMOVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C8.h.a.ON_QUEUE_CLEARED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C8.h.a.ON_COLLECTION_DOWNLOADING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C8.h.a.ON_COLLECTION_DOWNLOADED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C8.h.a.ON_START_SANITIZER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C8.h.a.ON_ITEM_PAUSED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C8.h.a.ON_DOWNLOAD_AUDIO_ANALYSIS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[C8.h.a.ON_DOWNLOAD_LYRICS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[C8.h.a.NONE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f3280a = iArr;
            int[] iArr2 = new int[C8.c.a.values().length];
            try {
                iArr2[C8.c.a.DOWNLOAD_PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[C8.c.a.DOWNLOADING_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[C8.c.a.DOWNLOAD_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[C8.c.a.DOWNLOAD_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[C8.c.a.DOWNLOAD_CANCELED.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[C8.c.a.DOWNLOADS_CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[C8.c.a.ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[C8.c.a.DOWNLOADS_RESTARTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[C8.c.a.DOWNLOADS_STOPPED.ordinal()] = 9;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[C8.c.a.DOWNLOAD_PAUSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused25) {
            }
            f3281b = iArr2;
            int[] iArr3 = new int[F8.h.values().length];
            try {
                iArr3[F8.h.STORE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[F8.h.RETRY_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[F8.h.CANCEL_BATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[F8.h.NETWORK_CONSTRAINT_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[F8.h.FREE_SPACE_CONSTRAINT_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[F8.h.IGNORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused31) {
            }
            f3282c = iArr3;
        }
    }

    public e(DownloadService downloadService, p379s8.g gVar, G8.b bVar, j jVar, F8.b bVar2, p379s8.a errorHandler, p418u8.c cVar) {
        l.g(errorHandler, "errorHandler");
        this.f3268a = downloadService;
        this.f3269b = gVar;
        this.f3270c = bVar2;
        this.f3271d = errorHandler;
        this.f3272e = cVar;
        x xVar = new x(downloadService, (String) bVar.f5086a);
        this.f3273f = xVar;
        p436v8.b bVar3 = new p436v8.b();
        this.f3274g = bVar3;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(5);
        o oVar = Wh.a.f25060a;
        this.f3275h = new Oh.d(executorServiceNewFixedThreadPool);
        Oh.d dVar = new Oh.d(Executors.newSingleThreadExecutor());
        this.f3276j = dVar;
        Xh.b<p454w8.c> bVar4 = new Xh.b<>();
        this.f3277k = bVar4;
        this.l = new Xh.b();
        this.f3278x = new LinkedHashMap();
        this.f3279y = new AtomicBoolean(false);
        xVar.f5128a.i(dVar).j(new c(this), new p248lh.f(this));
        bVar3.f77575e.i(dVar).j(new d(this), new s(this));
        bVar4.i(bVar3.f77576f).d(bVar3);
        xVar.f5131d = errorHandler;
        bVar3.f77579j = errorHandler;
    }

    @Override // p522zh.k
    public final void a(Ah.b disposable) {
        l.g(disposable, "disposable");
        this.f3265H = disposable;
    }

    @Override // p522zh.k
    public final void b() {
        Ah.b bVar = this.f3265H;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f3265H = null;
    }

    @Override // p522zh.k
    public final void c(O7.d dVar) {
        O7.d event = dVar;
        l.g(event, "event");
        int i10 = event.f14783a;
        if (i10 != 2) {
            if (i10 != 4) {
                return;
            }
            Ah.b bVar = this.f3265H;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f3265H = null;
            return;
        }
        if (event.f14784b > 0) {
            O7.g.c().d(event.f14785c);
            return;
        }
        Ah.b bVar2 = this.f3265H;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        this.f3265H = null;
    }

    public final void d() {
        H8.b bVarG;
        final H8.b bVar;
        this.f3274g.f77578h.get();
        this.f3274g.f();
        this.f3278x.size();
        while (!this.f3274g.f77578h.get() && this.f3274g.f() < 5 && this.f3278x.size() < 5) {
            x xVar = this.f3273f;
            synchronized (xVar) {
                try {
                    Cursor cursor = xVar.f5130c;
                    if (cursor != null) {
                        cursor.getPosition();
                    }
                    Cursor cursor2 = xVar.f5130c;
                    if (cursor2 != null) {
                        cursor2.getCount();
                    }
                    Cursor cursor3 = xVar.f5130c;
                    if (cursor3 == null || cursor3.moveToNext()) {
                        bVarG = G.b.g(xVar.f5130c);
                        Unit unit = Unit.f62964a;
                    } else {
                        bVarG = null;
                    }
                    bVar = bVarG;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (bVar != null) {
                bVar.getAssetUrl();
            }
            Objects.toString(bVar);
            if (bVar == null) {
                return;
            }
            if (bVar.f6187j == A.PAUSED.a()) {
                return;
            }
            if (!this.f3278x.containsKey(Long.valueOf(bVar.f6179a)) && !this.f3274g.h(bVar)) {
                p379s8.g gVar = this.f3269b;
                p398t8.b bVar2 = new p398t8.b(bVar);
                C8.d dVar = gVar.f75473a;
                dVar.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (dVar) {
                    try {
                        C8.d.b bVar3 = dVar.f1926a.get(bVar2);
                        if (bVar3 != null) {
                            bVar3.f1935g = jElapsedRealtime;
                        } else if (dVar.f1928c != C.TIME_UNSET) {
                            C8.d.b bVar4 = new C8.d.b();
                            dVar.f1926a.put(bVar2, bVar4);
                            long j10 = dVar.f1928c;
                            bVar4.f1933e = j10;
                            bVar4.f1934f = j10;
                            bVar4.f1929a = C8.d.c.USER_INITIATED;
                            bVar4.f1935g = jElapsedRealtime;
                        }
                        Unit unit2 = Unit.f62964a;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                this.f3274g.f();
                F8.b bVar5 = this.f3270c;
                DownloadService downloadService = this.f3268a;
                p379s8.a errorHandler = this.f3271d;
                p418u8.c cVar = this.f3272e;
                l.g(errorHandler, "errorHandler");
                Hh.f fVarJ = new Mh.d(m.m(m.g(bVar), new Mh.a(new F8.c(bVar5, downloadService, bVar, errorHandler, cVar)), new C2.c(errorHandler, 1)).l(this.f3275h).i(this.f3276j), new Dh.a() { // from class: E8.b
                    @Override // Dh.a
                    public final void run() {
                        long j11 = bVar.f6179a;
                    }
                }).j(new g(this), new h(this, bVar));
                long j11 = bVar.f6179a;
                synchronized (this) {
                    this.f3278x.put(Long.valueOf(j11), fVarJ);
                }
                this.f3278x.size();
            }
        }
    }

    public final void e() {
        synchronized (this.f3278x) {
            try {
                this.f3278x.size();
                for (Map.Entry entry : this.f3278x.entrySet()) {
                    Objects.toString(entry.getKey());
                    ((Ah.b) entry.getValue()).dispose();
                }
                this.f3278x.clear();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(C8.c cVar) {
        long j10;
        String id2;
        String id3;
        p398t8.d dVar;
        HashMap map;
        String id4;
        String id5;
        String id6;
        Objects.toString(cVar.f1924a);
        E8.a aVar = new E8.a(this, 0);
        int i10 = a.f3281b[cVar.f1924a.ordinal()];
        AtomicBoolean atomicBoolean = this.f3279y;
        x xVar = this.f3273f;
        String str = "";
        p379s8.g gVar = this.f3269b;
        H8.b bVar = cVar.f1925b;
        switch (i10) {
            case 1:
                C8.f fVar = (C8.f) cVar;
                H8.b bVar2 = fVar.f1925b;
                j10 = bVar2 != null ? bVar2.f6179a : 0L;
                if (bVar2 != null && (id2 = bVar2.getId()) != null) {
                    str = id2;
                }
                fVar.f1941c.size();
                xVar.i(cVar);
                p398t8.b bVar3 = new p398t8.b(str, j10);
                if (!gVar.f75475c.f7689b.e()) {
                    gVar.f75475c.c(new p448w2.b(bVar3, p398t8.d.REQUEST_RECEIVED));
                    C8.d dVar2 = gVar.f75473a;
                    dVar2.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    synchronized (dVar2) {
                        try {
                            C8.f fVar2 = (C8.f) cVar;
                            if (!fVar2.f1941c.isEmpty()) {
                                Object obj = fVar2.f1941c.get(0);
                                p514z8.d dVar3 = obj instanceof p514z8.d ? (p514z8.d) obj : null;
                                p514z8.a aVar2 = dVar3 != null ? dVar3.f87267y : null;
                                l.d(aVar2);
                                C8.d.b bVar4 = dVar2.f1926a.get(bVar3);
                                if (bVar4 != null) {
                                    bVar4.f1936h = jElapsedRealtime;
                                }
                                if (bVar4 != null) {
                                    bVar4.f1931c = aVar2.f87254h;
                                }
                                if (bVar4 != null) {
                                    bVar4.f1932d = aVar2.f87257k;
                                }
                                H8.b bVar5 = cVar.f1925b;
                                Integer numValueOf = bVar5 != null ? Integer.valueOf(bVar5.getPlaybackEndpointType()) : null;
                                if (numValueOf != null && numValueOf.intValue() == 1) {
                                    if (bVar4 != null) {
                                        bVar4.f1930b = C8.d.a.PURCHASED;
                                    }
                                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                                    if (bVar4 != null) {
                                        bVar4.f1930b = C8.d.a.UPLOADED;
                                    }
                                } else if (numValueOf != null && numValueOf.intValue() == 3 && bVar4 != null) {
                                    bVar4.f1930b = C8.d.a.CATALOG;
                                }
                            }
                            Unit unit = Unit.f62964a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                aVar.invoke(cVar);
                return;
            case 2:
                j10 = bVar != null ? bVar.f6179a : 0L;
                if (bVar != null && (id3 = bVar.getId()) != null) {
                    str = id3;
                }
                xVar.i(cVar);
                p398t8.b bVar6 = new p398t8.b(str, j10);
                if (!gVar.f75475c.f7689b.e()) {
                    if (gVar.f75483k == p398t8.d.SERVICE_CONNECTED) {
                        gVar.f75483k = p398t8.d.SERVICE_DOWNLOADING;
                        gVar.f75475c.c(new p448w2.b(null, p398t8.d.SERVICE_DOWNLOAD_START));
                    }
                    gVar.f(bVar6, p398t8.d.START);
                    gVar.f75473a.a(bVar6);
                }
                aVar.invoke(cVar);
                return;
            case 3:
                C8.g gVar2 = (C8.g) cVar;
                H8.b bVar7 = gVar2.f1925b;
                j10 = bVar7 != null ? bVar7.f6179a : 0L;
                xVar.i(cVar);
                String strValueOf = String.valueOf(j10);
                float f10 = (float) gVar2.f1944e;
                if (strValueOf != null) {
                    gVar.f75482j.put(strValueOf, Float.valueOf(f10));
                }
                aVar.invoke(cVar);
                return;
            case 4:
                j10 = bVar != null ? bVar.f6179a : 0L;
                if (bVar != null && (id4 = bVar.getId()) != null) {
                    str = id4;
                }
                C8.a aVar3 = cVar instanceof C8.a ? (C8.a) cVar : null;
                Objects.toString(aVar3 != null ? aVar3.f1923c : null);
                xVar.i(cVar);
                p398t8.b bVar8 = new p398t8.b(str, j10);
                if (!gVar.f75475c.f7689b.e()) {
                    gVar.f(bVar8, p398t8.d.COMPLETE);
                    synchronized (gVar) {
                        gVar.f75484m--;
                        Ih.e.b bVar9 = gVar.f75475c;
                        dVar = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE;
                        bVar9.c(new p448w2.b(null, dVar));
                        break;
                    }
                    gVar.f75475c.c(new p448w2.b(null, dVar));
                    gVar.f75482j.remove(bVar8.getId());
                    C8.d dVar4 = gVar.f75473a;
                    dVar4.getClass();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    synchronized (dVar4) {
                        C8.d.b bVar10 = dVar4.f1926a.get(bVar8);
                        if (bVar10 != null) {
                            bVar10.f1938j = jElapsedRealtime2;
                        }
                        Unit unit2 = Unit.f62964a;
                    }
                    Ih.e.b bVar11 = gVar.f75477e;
                    C8.d dVar5 = gVar.f75473a;
                    dVar5.getClass();
                    synchronized (dVar5) {
                        try {
                            map = new HashMap();
                            C8.d.b bVar12 = dVar5.f1926a.get(bVar8);
                            if (bVar12 != null) {
                                dVar5.f1926a.remove(bVar8);
                                try {
                                    C8.d.c(bVar12, map);
                                    C8.d.b(bVar12, map);
                                    String str2 = bVar12.f1932d;
                                    if (str2 != null) {
                                        map.put("asset-quality", str2);
                                    }
                                    long j11 = bVar12.f1931c;
                                    if (j11 != -1) {
                                        map.put("asset-size", Long.valueOf(j11));
                                    }
                                    long j12 = bVar12.f1933e;
                                    if (j12 != C.TIME_UNSET) {
                                        map.put("enqueue-ms", Long.valueOf(bVar12.f1934f - j12));
                                        map.put("prepare-started-ms", Long.valueOf(bVar12.f1935g - bVar12.f1933e));
                                        map.put("prepare-completed-ms", Long.valueOf(bVar12.f1936h - bVar12.f1933e));
                                        map.put("download-started-ms", Long.valueOf(bVar12.f1937i - bVar12.f1933e));
                                        map.put("download-complete-ms", Long.valueOf(bVar12.f1938j - bVar12.f1933e));
                                    }
                                    map.toString();
                                } catch (Exception e10) {
                                    e10.toString();
                                }
                                map.toString();
                                break;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    bVar11.c(new p448w2.b(bVar8, map));
                }
                aVar.invoke(cVar);
                d();
                return;
            case 5:
                j10 = bVar != null ? bVar.f6179a : 0L;
                if (bVar != null && (id5 = bVar.getId()) != null) {
                    str = id5;
                }
                gVar.c(new p398t8.b(str, j10));
                aVar.invoke(cVar);
                return;
            case 6:
                aVar.invoke(cVar);
                return;
            case 7:
                aVar.invoke(cVar);
                xVar.i(cVar);
                return;
            case 8:
                j10 = bVar != null ? bVar.f6179a : 0L;
                if (bVar != null && (id6 = bVar.getId()) != null) {
                    str = id6;
                }
                aVar.invoke(cVar);
                gVar.f75473a.a(new p398t8.b(str, j10));
                atomicBoolean.set(false);
                return;
            case 9:
                aVar.invoke(cVar);
                atomicBoolean.set(true);
                if (gVar.f75475c.f7689b.e()) {
                    return;
                }
                gVar.f75475c.c(new p448w2.b(null, p398t8.d.SERVICE_PAUSED));
                return;
            default:
                return;
        }
    }

    public final void g(final boolean z10) {
        AtomicBoolean atomicBoolean = this.f3279y;
        Objects.toString(atomicBoolean);
        if (atomicBoolean.get()) {
            this.f3277k.c(new p454w8.g(w8.c.a.START));
        }
        final x xVar = this.f3273f;
        ArrayList<BaseContentItem> arrayListB = xVar.b();
        p379s8.g gVar = this.f3269b;
        if (!gVar.f75475c.f7689b.e()) {
            for (BaseContentItem baseContentItem : arrayListB) {
                gVar.f(new p398t8.b(baseContentItem.getId(), baseContentItem.getPersistentId()), p398t8.d.IDLE);
            }
        }
        C8.d dVar = gVar.f75473a;
        dVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (dVar) {
            dVar.f1928c = jElapsedRealtime;
            Unit unit = Unit.f62964a;
        }
        xVar.getClass();
        Mh.j jVar = new Mh.j(new Callable() { // from class: G8.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                x xVar2 = xVar;
                if (xVar2.getWritableDatabase().isOpen()) {
                    A a10 = z10 ? A.PAUSED : A.IDLE;
                    xVar2.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + a10.a());
                    xVar2.f5130c = null;
                    xVar2.v(xVar2.getReadableDatabase(), false);
                    Cursor cursor = xVar2.f5130c;
                    if (cursor != null) {
                        cursor.getCount();
                    }
                    Cursor cursorRawQuery = xVar2.getReadableDatabase() != null ? xVar2.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                    ArrayList arrayList = new ArrayList();
                    if (cursorRawQuery != null) {
                        while (cursorRawQuery.moveToNext()) {
                            H8.b bVarG = G.b.g(cursorRawQuery);
                            kotlin.jvm.internal.l.d(bVarG);
                            arrayList.add(bVarG);
                        }
                    }
                    arrayList.size();
                    xVar2.f5128a.c(new C8.h(C8.h.a.ON_QUEUE_RESTORED, arrayList, arrayList.size(), null, 8));
                }
                return Unit.f62964a;
            }
        });
        ExecutorService executorService = xVar.f5129b;
        o oVar = Wh.a.f25060a;
        jVar.l(new Oh.d(executorService)).j(y.f5143a, z.f5144a);
        atomicBoolean.set(z10);
    }

    public final void h() {
        if (this.f3279y.get()) {
            return;
        }
        this.f3277k.c(new p454w8.h(w8.c.a.STOP));
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        l.g(e10, "e");
        Ah.b bVar = this.f3265H;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f3265H = null;
    }
}
