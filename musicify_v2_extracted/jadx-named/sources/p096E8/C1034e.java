package p096E8;

import android.database.Cursor;
import android.os.SystemClock;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.exoplayer2.C16311C;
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
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p020Ak.C0201s;
import p046C2.C0477c;
import p052C8.C0566a;
import p052C8.C0568c;
import p052C8.C0569d;
import p052C8.C0571f;
import p052C8.C0572g;
import p052C8.C0573h;
import p083Dh.InterfaceC0869a;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p117F8.C1345b;
import p117F8.C1346c;
import p117F8.EnumC1351h;
import p129G.C1477b;
import p138G8.C1581b;
import p138G8.C1603x;
import p138G8.C1604y;
import p138G8.C1605z;
import p138G8.EnumC1579A;
import p159H8.C1909b;
import p167Hh.C1973f;
import p167Hh.C1976i;
import p188Ih.C2407e;
import p270Mh.C3747a;
import p270Mh.C3750d;
import p270Mh.C3756j;
import p301O7.C4403d;
import p301O7.C4406g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p753lh.C20394f;
import p870s8.C23119a;
import p870s8.C23125g;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p895u8.C23432c;
import p913v8.C23713b;
import p922w2.C24287b;
import p928w8.C24391c;
import p928w8.C24395g;
import p928w8.C24396h;
import p992z8.C25755a;
import p992z8.C25758d;

/* JADX INFO: renamed from: E8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1034e implements InterfaceC25925k<C4403d> {

    /* JADX INFO: renamed from: H */
    public InterfaceC0136b f3270H;

    /* JADX INFO: renamed from: L */
    public int f3271L;

    /* JADX INFO: renamed from: M */
    public C1976i f3272M;

    /* JADX INFO: renamed from: a */
    public final DownloadService f3273a;

    /* JADX INFO: renamed from: b */
    public final C23125g f3274b;

    /* JADX INFO: renamed from: c */
    public final C1345b f3275c;

    /* JADX INFO: renamed from: d */
    public final C23119a f3276d;

    /* JADX INFO: renamed from: e */
    public final C23432c f3277e;

    /* JADX INFO: renamed from: f */
    public final C1603x f3278f;

    /* JADX INFO: renamed from: g */
    public final C23713b f3279g;

    /* JADX INFO: renamed from: h */
    public final C4507d f3280h;

    /* JADX INFO: renamed from: j */
    public final C4507d f3281j;

    /* JADX INFO: renamed from: k */
    public final C7846b<C24391c> f3282k;

    /* JADX INFO: renamed from: l */
    public final C7846b f3283l;

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f3284x;

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f3285y;

    /* JADX INFO: renamed from: E8.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3286a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f3287b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f3288c;

        static {
            int[] iArr = new int[C0573h.a.values().length];
            try {
                iArr[C0573h.a.ON_QUEUE_RESTORED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C0573h.a.ON_ITEM_ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C0573h.a.ON_ITEMS_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C0573h.a.ON_QUEUE_CONSUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C0573h.a.ON_QUEUE_CHANGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C0573h.a.ON_ITEM_REMOVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C0573h.a.ON_QUEUE_CLEARED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C0573h.a.ON_COLLECTION_DOWNLOADING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C0573h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C0573h.a.ON_COLLECTION_DOWNLOADED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C0573h.a.ON_START_SANITIZER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C0573h.a.ON_ITEM_PAUSED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C0573h.a.ON_DOWNLOAD_AUDIO_ANALYSIS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[C0573h.a.ON_DOWNLOAD_LYRICS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[C0573h.a.NONE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f3286a = iArr;
            int[] iArr2 = new int[C0568c.a.values().length];
            try {
                iArr2[C0568c.a.DOWNLOAD_PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[C0568c.a.DOWNLOADING_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[C0568c.a.DOWNLOAD_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[C0568c.a.DOWNLOAD_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[C0568c.a.DOWNLOAD_CANCELED.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[C0568c.a.DOWNLOADS_CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[C0568c.a.ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[C0568c.a.DOWNLOADS_RESTARTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[C0568c.a.DOWNLOADS_STOPPED.ordinal()] = 9;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[C0568c.a.DOWNLOAD_PAUSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused25) {
            }
            f3287b = iArr2;
            int[] iArr3 = new int[EnumC1351h.values().length];
            try {
                iArr3[EnumC1351h.STORE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[EnumC1351h.RETRY_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[EnumC1351h.CANCEL_BATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[EnumC1351h.NETWORK_CONSTRAINT_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[EnumC1351h.IGNORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused31) {
            }
            f3288c = iArr3;
        }
    }

    public C1034e(DownloadService downloadService, C23125g c23125g, C1581b c1581b, C13012j c13012j, C1345b c1345b, C23119a errorHandler, C23432c c23432c) {
        C19981l.m26525g(errorHandler, "errorHandler");
        this.f3273a = downloadService;
        this.f3274b = c23125g;
        this.f3275c = c1345b;
        this.f3276d = errorHandler;
        this.f3277e = c23432c;
        C1603x c1603x = new C1603x(downloadService, (String) c1581b.f5124a);
        this.f3278f = c1603x;
        C23713b c23713b = new C23713b();
        this.f3279g = c23713b;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(5);
        C4518o c4518o = C7482a.f25397a;
        this.f3280h = new C4507d(executorServiceNewFixedThreadPool);
        C4507d c4507d = new C4507d(Executors.newSingleThreadExecutor());
        this.f3281j = c4507d;
        C7846b<C24391c> c7846b = new C7846b<>();
        this.f3282k = c7846b;
        this.f3283l = new C7846b();
        this.f3284x = new LinkedHashMap();
        this.f3285y = new AtomicBoolean(false);
        c1603x.f5166a.m32278i(c4507d).m32279j(new C1032c(this), new C20394f(this));
        c23713b.f79334e.m32278i(c4507d).m32279j(new C1033d(this), new C0201s(this));
        c7846b.m32278i(c23713b.f79335f).mo32274d(c23713b);
        c1603x.f5169d = errorHandler;
        c23713b.f79338j = errorHandler;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b disposable) {
        C19981l.m26525g(disposable, "disposable");
        this.f3270H = disposable;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        InterfaceC0136b interfaceC0136b = this.f3270H;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        this.f3270H = null;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(C4403d c4403d) {
        C4403d event = c4403d;
        C19981l.m26525g(event, "event");
        int i10 = event.f14972a;
        if (i10 != 2) {
            if (i10 != 4) {
                return;
            }
            InterfaceC0136b interfaceC0136b = this.f3270H;
            if (interfaceC0136b != null) {
                interfaceC0136b.dispose();
            }
            this.f3270H = null;
            return;
        }
        if (event.f14973b > 0) {
            C4406g.m6733c().m6734d(event.f14974c);
            return;
        }
        InterfaceC0136b interfaceC0136b2 = this.f3270H;
        if (interfaceC0136b2 != null) {
            interfaceC0136b2.dispose();
        }
        this.f3270H = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m1745d() {
        C1909b c1909bM2533g;
        final C1909b c1909b;
        this.f3279g.f79337h.get();
        this.f3279g.m30068f();
        this.f3284x.size();
        while (!this.f3279g.f79337h.get() && this.f3279g.m30068f() < 5 && this.f3284x.size() < 5) {
            C1603x c1603x = this.f3278f;
            synchronized (c1603x) {
                try {
                    Cursor cursor = c1603x.f5168c;
                    if (cursor != null) {
                        cursor.getPosition();
                    }
                    Cursor cursor2 = c1603x.f5168c;
                    if (cursor2 != null) {
                        cursor2.getCount();
                    }
                    Cursor cursor3 = c1603x.f5168c;
                    if (cursor3 == null || cursor3.moveToNext()) {
                        c1909bM2533g = C1477b.m2533g(c1603x.f5168c);
                        Unit unit = Unit.f64582a;
                    } else {
                        c1909bM2533g = null;
                    }
                    c1909b = c1909bM2533g;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (c1909b != null) {
                c1909b.getAssetUrl();
            }
            Objects.toString(c1909b);
            if (c1909b == null) {
                return;
            }
            if (c1909b.f6240j == EnumC1579A.PAUSED.m2674a()) {
                return;
            }
            if (!this.f3284x.containsKey(Long.valueOf(c1909b.f6232a)) && !this.f3279g.m30070h(c1909b)) {
                C23125g c23125g = this.f3274b;
                C23301b c23301b = new C23301b(c1909b);
                C0569d c0569d = c23125g.f77204a;
                c0569d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (c0569d) {
                    try {
                        C0569d.b bVar = c0569d.f1922a.get(c23301b);
                        if (bVar != null) {
                            bVar.f1931g = jElapsedRealtime;
                        } else if (c0569d.f1924c != C16311C.TIME_UNSET) {
                            C0569d.b bVar2 = new C0569d.b();
                            c0569d.f1922a.put(c23301b, bVar2);
                            long j10 = c0569d.f1924c;
                            bVar2.f1929e = j10;
                            bVar2.f1930f = j10;
                            bVar2.f1925a = C0569d.c.USER_INITIATED;
                            bVar2.f1931g = jElapsedRealtime;
                        }
                        Unit unit2 = Unit.f64582a;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                this.f3279g.m30068f();
                C1345b c1345b = this.f3275c;
                DownloadService downloadService = this.f3273a;
                C23119a errorHandler = this.f3276d;
                C23432c c23432c = this.f3277e;
                C19981l.m26525g(errorHandler, "errorHandler");
                C1973f c1973fM32295j = new C3750d(AbstractC25927m.m32288m(AbstractC25927m.m32287g(c1909b), new C3747a(new C1346c(c1345b, downloadService, c1909b, errorHandler, c23432c)), new C0477c(errorHandler, 1)).m32296l(this.f3280h).m32294i(this.f3281j), new InterfaceC0869a() { // from class: E8.b
                    @Override // p083Dh.InterfaceC0869a
                    public final void run() {
                        long j11 = c1909b.f6232a;
                    }
                }).m32295j(new C1036g(this), new C1037h(this, c1909b));
                long j11 = c1909b.f6232a;
                synchronized (this) {
                    this.f3284x.put(Long.valueOf(j11), c1973fM32295j);
                }
                this.f3284x.size();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1746e() {
        synchronized (this.f3284x) {
            try {
                this.f3284x.size();
                for (Map.Entry entry : this.f3284x.entrySet()) {
                    Objects.toString(entry.getKey());
                    ((InterfaceC0136b) entry.getValue()).dispose();
                }
                this.f3284x.clear();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1747f(C0568c c0568c) {
        long j10;
        String id2;
        String id3;
        EnumC23303d enumC23303d;
        HashMap map;
        String id4;
        String id5;
        String id6;
        Objects.toString(c0568c.f1920a);
        C1030a c1030a = new C1030a(this, 0);
        int i10 = a.f3287b[c0568c.f1920a.ordinal()];
        AtomicBoolean atomicBoolean = this.f3285y;
        C1603x c1603x = this.f3278f;
        String str = "";
        C23125g c23125g = this.f3274b;
        C1909b c1909b = c0568c.f1921b;
        switch (i10) {
            case 1:
                C0571f c0571f = (C0571f) c0568c;
                C1909b c1909b2 = c0571f.f1921b;
                j10 = c1909b2 != null ? c1909b2.f6232a : 0L;
                if (c1909b2 != null && (id2 = c1909b2.getId()) != null) {
                    str = id2;
                }
                c0571f.f1937c.size();
                c1603x.m2686i(c0568c);
                C23301b c23301b = new C23301b(str, j10);
                if (!c23125g.f77206c.f7774b.mo318e()) {
                    c23125g.f77206c.mo3796c(new C24287b(c23301b, EnumC23303d.REQUEST_RECEIVED));
                    C0569d c0569d = c23125g.f77204a;
                    c0569d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    synchronized (c0569d) {
                        try {
                            C0571f c0571f2 = (C0571f) c0568c;
                            if (!c0571f2.f1937c.isEmpty()) {
                                Object obj = c0571f2.f1937c.get(0);
                                C25758d c25758d = obj instanceof C25758d ? (C25758d) obj : null;
                                C25755a c25755a = c25758d != null ? c25758d.f89213y : null;
                                C19981l.m26522d(c25755a);
                                C0569d.b bVar = c0569d.f1922a.get(c23301b);
                                if (bVar != null) {
                                    bVar.f1932h = jElapsedRealtime;
                                }
                                if (bVar != null) {
                                    bVar.f1927c = c25755a.f89199h;
                                }
                                if (bVar != null) {
                                    bVar.f1928d = c25755a.f89202k;
                                }
                                C1909b c1909b3 = c0568c.f1921b;
                                Integer numValueOf = c1909b3 != null ? Integer.valueOf(c1909b3.getPlaybackEndpointType()) : null;
                                if (numValueOf != null && numValueOf.intValue() == 1) {
                                    if (bVar != null) {
                                        bVar.f1926b = C0569d.a.PURCHASED;
                                    }
                                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                                    if (bVar != null) {
                                        bVar.f1926b = C0569d.a.UPLOADED;
                                    }
                                } else if (numValueOf != null && numValueOf.intValue() == 3 && bVar != null) {
                                    bVar.f1926b = C0569d.a.CATALOG;
                                }
                            }
                            Unit unit = Unit.f64582a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                c1030a.invoke(c0568c);
                return;
            case 2:
                j10 = c1909b != null ? c1909b.f6232a : 0L;
                if (c1909b != null && (id3 = c1909b.getId()) != null) {
                    str = id3;
                }
                c1603x.m2686i(c0568c);
                C23301b c23301b2 = new C23301b(str, j10);
                if (!c23125g.f77206c.f7774b.mo318e()) {
                    if (c23125g.f77214k == EnumC23303d.SERVICE_CONNECTED) {
                        c23125g.f77214k = EnumC23303d.SERVICE_DOWNLOADING;
                        c23125g.f77206c.mo3796c(new C24287b(null, EnumC23303d.SERVICE_DOWNLOAD_START));
                    }
                    c23125g.m29417f(c23301b2, EnumC23303d.START);
                    c23125g.f77204a.m1119a(c23301b2);
                }
                c1030a.invoke(c0568c);
                return;
            case 3:
                C0572g c0572g = (C0572g) c0568c;
                C1909b c1909b4 = c0572g.f1921b;
                j10 = c1909b4 != null ? c1909b4.f6232a : 0L;
                c1603x.m2686i(c0568c);
                String strValueOf = String.valueOf(j10);
                float f10 = (float) c0572g.f1940e;
                if (strValueOf != null) {
                    c23125g.f77213j.put(strValueOf, Float.valueOf(f10));
                }
                c1030a.invoke(c0568c);
                return;
            case 4:
                j10 = c1909b != null ? c1909b.f6232a : 0L;
                if (c1909b != null && (id4 = c1909b.getId()) != null) {
                    str = id4;
                }
                C0566a c0566a = c0568c instanceof C0566a ? (C0566a) c0568c : null;
                Objects.toString(c0566a != null ? c0566a.f1919c : null);
                c1603x.m2686i(c0568c);
                C23301b c23301b3 = new C23301b(str, j10);
                if (!c23125g.f77206c.f7774b.mo318e()) {
                    c23125g.m29417f(c23301b3, EnumC23303d.COMPLETE);
                    synchronized (c23125g) {
                        c23125g.f77216m--;
                        C2407e.b bVar2 = c23125g.f77206c;
                        enumC23303d = EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE;
                        bVar2.mo3796c(new C24287b(null, enumC23303d));
                        break;
                    }
                    c23125g.f77206c.mo3796c(new C24287b(null, enumC23303d));
                    c23125g.f77213j.remove(c23301b3.getId());
                    C0569d c0569d2 = c23125g.f77204a;
                    c0569d2.getClass();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    synchronized (c0569d2) {
                        C0569d.b bVar3 = c0569d2.f1922a.get(c23301b3);
                        if (bVar3 != null) {
                            bVar3.f1934j = jElapsedRealtime2;
                        }
                        Unit unit2 = Unit.f64582a;
                    }
                    C2407e.b bVar4 = c23125g.f77208e;
                    C0569d c0569d3 = c23125g.f77204a;
                    c0569d3.getClass();
                    synchronized (c0569d3) {
                        try {
                            map = new HashMap();
                            C0569d.b bVar5 = c0569d3.f1922a.get(c23301b3);
                            if (bVar5 != null) {
                                c0569d3.f1922a.remove(c23301b3);
                                try {
                                    C0569d.m1118c(bVar5, map);
                                    C0569d.m1117b(bVar5, map);
                                    String str2 = bVar5.f1928d;
                                    if (str2 != null) {
                                        map.put("asset-quality", str2);
                                    }
                                    long j11 = bVar5.f1927c;
                                    if (j11 != -1) {
                                        map.put("asset-size", Long.valueOf(j11));
                                    }
                                    long j12 = bVar5.f1929e;
                                    if (j12 != C16311C.TIME_UNSET) {
                                        map.put("enqueue-ms", Long.valueOf(bVar5.f1930f - j12));
                                        map.put("prepare-started-ms", Long.valueOf(bVar5.f1931g - bVar5.f1929e));
                                        map.put("prepare-completed-ms", Long.valueOf(bVar5.f1932h - bVar5.f1929e));
                                        map.put("download-started-ms", Long.valueOf(bVar5.f1933i - bVar5.f1929e));
                                        map.put("download-complete-ms", Long.valueOf(bVar5.f1934j - bVar5.f1929e));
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
                    bVar4.mo3796c(new C24287b(c23301b3, map));
                }
                c1030a.invoke(c0568c);
                m1745d();
                return;
            case 5:
                j10 = c1909b != null ? c1909b.f6232a : 0L;
                if (c1909b != null && (id5 = c1909b.getId()) != null) {
                    str = id5;
                }
                c23125g.m29414c(new C23301b(str, j10));
                c1030a.invoke(c0568c);
                return;
            case 6:
                c1030a.invoke(c0568c);
                return;
            case 7:
                c1030a.invoke(c0568c);
                c1603x.m2686i(c0568c);
                return;
            case 8:
                j10 = c1909b != null ? c1909b.f6232a : 0L;
                if (c1909b != null && (id6 = c1909b.getId()) != null) {
                    str = id6;
                }
                c1030a.invoke(c0568c);
                c23125g.f77204a.m1119a(new C23301b(str, j10));
                atomicBoolean.set(false);
                return;
            case 9:
                c1030a.invoke(c0568c);
                atomicBoolean.set(true);
                if (c23125g.f77206c.f7774b.mo318e()) {
                    return;
                }
                c23125g.f77206c.mo3796c(new C24287b(null, EnumC23303d.SERVICE_PAUSED));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1748g(final boolean z10) {
        AtomicBoolean atomicBoolean = this.f3285y;
        Objects.toString(atomicBoolean);
        if (atomicBoolean.get()) {
            this.f3282k.mo1744c(new C24395g(C24391c.a.START));
        }
        final C1603x c1603x = this.f3278f;
        ArrayList<BaseContentItem> arrayListM2683b = c1603x.m2683b();
        C23125g c23125g = this.f3274b;
        if (!c23125g.f77206c.f7774b.mo318e()) {
            for (BaseContentItem baseContentItem : arrayListM2683b) {
                c23125g.m29417f(new C23301b(baseContentItem.getId(), baseContentItem.getPersistentId()), EnumC23303d.IDLE);
            }
        }
        C0569d c0569d = c23125g.f77204a;
        c0569d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c0569d) {
            c0569d.f1924c = jElapsedRealtime;
            Unit unit = Unit.f64582a;
        }
        c1603x.getClass();
        C3756j c3756j = new C3756j(new Callable() { // from class: G8.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1603x c1603x2 = c1603x;
                if (c1603x2.getWritableDatabase().isOpen()) {
                    EnumC1579A enumC1579A = z10 ? EnumC1579A.PAUSED : EnumC1579A.IDLE;
                    c1603x2.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + enumC1579A.m2674a());
                    c1603x2.f5168c = null;
                    c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                    Cursor cursor = c1603x2.f5168c;
                    if (cursor != null) {
                        cursor.getCount();
                    }
                    Cursor cursorRawQuery = c1603x2.getReadableDatabase() != null ? c1603x2.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                    ArrayList arrayList = new ArrayList();
                    if (cursorRawQuery != null) {
                        while (cursorRawQuery.moveToNext()) {
                            C1909b c1909bM2533g = C1477b.m2533g(cursorRawQuery);
                            C19981l.m26522d(c1909bM2533g);
                            arrayList.add(c1909bM2533g);
                        }
                    }
                    arrayList.size();
                    c1603x2.f5166a.mo1744c(new C0573h(C0573h.a.ON_QUEUE_RESTORED, arrayList, arrayList.size(), null, 8));
                }
                return Unit.f64582a;
            }
        });
        ExecutorService executorService = c1603x.f5167b;
        C4518o c4518o = C7482a.f25397a;
        c3756j.m32296l(new C4507d(executorService)).m32295j(C1604y.f5181a, C1605z.f5182a);
        atomicBoolean.set(z10);
    }

    /* JADX INFO: renamed from: h */
    public final void m1749h() {
        if (this.f3285y.get()) {
            return;
        }
        this.f3282k.mo1744c(new C24396h(C24391c.a.STOP));
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        InterfaceC0136b interfaceC0136b = this.f3270H;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        this.f3270H = null;
    }
}
