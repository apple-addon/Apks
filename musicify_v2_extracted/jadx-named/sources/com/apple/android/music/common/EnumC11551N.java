package com.apple.android.music.common;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.model.extensions.Delegator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p025B3.C0230b;
import p061Ch.AbstractC0643a;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25927m;
import p1000zh.EnumC25915a;
import p1000zh.InterfaceC25918d;
import p1003zk.InterfaceC25949a;
import p118F9.C1369o;
import p126Fh.C1434a;
import p138G8.C1584e;
import p138G8.C1586g;
import p138G8.C1588i;
import p138G8.C1590k;
import p138G8.C1591l;
import p138G8.C1595p;
import p138G8.C1601v;
import p138G8.C1602w;
import p157H6.C1901b;
import p170I.C2044B0;
import p174I3.C2246u;
import p174I3.C2248v;
import p174I3.C2250w;
import p177I6.C2307t;
import p188Ih.C2407e;
import p188Ih.C2409g;
import p188Ih.C2411i;
import p188Ih.C2412j;
import p188Ih.C2414l;
import p188Ih.C2415m;
import p188Ih.C2416n;
import p188Ih.C2417o;
import p188Ih.C2418p;
import p188Ih.C2419q;
import p188Ih.C2420r;
import p195J3.C2513n;
import p195J3.C2525t;
import p195J3.C2529v;
import p196J4.C2605N0;
import p196J4.C2628S;
import p196J4.C2638U;
import p196J4.C2658Y;
import p259M6.C3651d;
import p374Rh.C5432d;
import p475Wh.C7482a;
import p658gc.C18715d;
import p689i7.C19116a;
import p689i7.C19120e;
import p689i7.EnumC19125j;
import p829q8.C21972G0;
import p911v6.C23670a;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11551N {
    INSTANCE;

    private static final int MAX_ALLOWED_ML_REQUEST_AT_A_TIME = 200;
    private static final int MIN_BUFFER_TIMEOUT = 200;
    private final String TAG = EnumC11551N.class.getSimpleName();
    private final Set<Long> artistPidsWithoutArtwork = ConcurrentHashMap.newKeySet();
    private final InterfaceC0875g<Throwable, AbstractC25917c<C11510K>> artworkErrorHandling;
    private AbstractC0643a<C11510K> artworkResultStream;
    private InterfaceC25918d<b> bindStreamInput;
    private final InterfaceC0875g<List<C11557O>, AbstractC25917c<C11557O>> capNumberOfRequests;
    private final InterfaceC0875g<C11557O, AbstractC25917c<C11557O>> initMLArtworkRequest;
    private final InterfaceC0876h<List<C11510K>> isArtworkNotEmpty;
    private final InterfaceC0876h<List<C11557O>> isNotEmpty;
    private final InterfaceC0876h<C11557O> networkCheck;
    private final InterfaceC0875g<C11557O, AbstractC25917c<C11510K>> processMLArtworkAndObserveResult;
    private final InterfaceC0875g<List<C11510K>, AbstractC25917c<C11510K>> queryAndSaveImageUrlsFromLibrary;
    private final InterfaceC0875g<List<C11510K>, AbstractC25917c<C11510K>> queryImageUrlsFromLibraryInternal;
    private InterfaceC25918d<C11557O> streamInput;
    private final InterfaceC0876h<C11557O> unsatisfied4UpArtworkRequest;
    private final InterfaceC0876h<C11557O> unsatisfiedArtworkRequest;
    private final InterfaceC0875g<C11557O, C11557O> usePlaceholderOnRequest;
    private final InterfaceC0875g<C11557O, C11557O> useValidCached4UpArtwork;
    private final InterfaceC0875g<C11557O, C11557O> useValidCachedArtwork;
    private final InterfaceC0875g<Throwable, AbstractC25917c<C11557O>> wrapperErrorHandling;

    /* JADX INFO: renamed from: com.apple.android.music.common.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        String getImageUrl(ArtworkVariantType artworkVariantType);

        void setImageUrl(String str, ArtworkVariantType artworkVariantType);

        void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType);
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        public final C11557O f41752a;

        /* JADX INFO: renamed from: b */
        public final String f41753b;

        /* JADX INFO: renamed from: c */
        public String f41754c;

        /* JADX INFO: renamed from: d */
        public boolean f41755d;

        /* JADX INFO: renamed from: e */
        public String f41756e;

        /* JADX INFO: renamed from: f */
        public boolean f41757f;

        public b(C11557O c11557o, String str) {
            this.f41752a = c11557o;
            this.f41753b = str;
        }

        @Override // com.apple.android.music.common.EnumC11551N.a
        public final String getImageUrl(ArtworkVariantType artworkVariantType) {
            return this.f41755d ? this.f41754c : this.f41753b;
        }

        @Override // com.apple.android.music.common.EnumC11551N.a
        public final void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
            this.f41754c = str;
            this.f41755d = true;
        }

        @Override // com.apple.android.music.common.EnumC11551N.a
        public final void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
            this.f41756e = str;
            this.f41757f = true;
        }
    }

    EnumC11551N() {
        int i10 = 2;
        C1584e c1584e = new C1584e(this, i10);
        this.useValidCachedArtwork = c1584e;
        C1586g c1586g = new C1586g(this, 5);
        this.unsatisfiedArtworkRequest = c1586g;
        int i11 = 6;
        C2628S c2628s = new C2628S(this, i11);
        this.isNotEmpty = c2628s;
        int i12 = 3;
        C1588i c1588i = new C1588i(this, i12);
        this.capNumberOfRequests = c1588i;
        this.wrapperErrorHandling = new C2638U(this);
        C1590k c1590k = new C1590k(this);
        this.initMLArtworkRequest = c1590k;
        C1591l c1591l = new C1591l(this, i12);
        this.useValidCached4UpArtwork = c1591l;
        C2605N0 c2605n0 = new C2605N0(this, i11);
        this.usePlaceholderOnRequest = c2605n0;
        C2658Y c2658y = new C2658Y(this, i11);
        this.unsatisfied4UpArtworkRequest = c2658y;
        C2525t c2525t = new C2525t();
        this.networkCheck = c2525t;
        C1595p c1595p = new C1595p(this, i12);
        this.processMLArtworkAndObserveResult = c1595p;
        C0230b c0230b = new C0230b();
        this.isArtworkNotEmpty = c0230b;
        this.queryImageUrlsFromLibraryInternal = new C2307t(this, i10);
        C1601v c1601v = new C1601v(this);
        this.artworkErrorHandling = c1601v;
        C1602w c1602w = new C1602w(this, i12);
        this.queryAndSaveImageUrlsFromLibrary = c1602w;
        C2411i c2411i = new C2411i(new InterfaceC25949a[]{new C2415m(AbstractC25917c.m32264c(new C2246u(this), EnumC25915a.LATEST), c1584e), new C2415m(new C2415m(AbstractC25917c.m32264c(new C2248v(this, 5), EnumC25915a.BUFFER).m32268e(C7482a.f25399c), new C2250w(this, 1)).m32268e(C25431a.m31570a()), new C2044B0())});
        C1434a.h hVar = C1434a.f4448a;
        int i13 = AbstractC25917c.f89470a;
        AbstractC25917c abstractC25917cM32267d = c2411i.m32267d(hVar, 2, i13);
        abstractC25917cM32267d.getClass();
        C2417o c2417o = new C2417o(new C2418p(new C2409g(abstractC25917cM32267d, c1586g)), new C2513n(this, 5));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC25917c abstractC25917cM32267d2 = new C2409g(c2417o.m32266b(200L), c2628s).m32267d(c1588i, i13, i13).m32267d(c1590k, i13, i13);
        abstractC25917cM32267d2.getClass();
        AbstractC25917c abstractC25917cM32267d3 = new C2409g(new C2409g(new C2409g(new C2415m(new C2415m(abstractC25917cM32267d2, c1591l), c2605n0), c2658y), c2525t).m32267d(c1595p, i13, i13).m32266b(100L), c0230b).m32267d(c1602w, i13, i13);
        abstractC25917cM32267d3.getClass();
        C2420r c2420rM32269f = new C2419q(abstractC25917cM32267d3, c1601v).m32268e(C25431a.m31570a()).m32269f();
        this.artworkResultStream = c2420rM32269f;
        c2420rM32269f.m3817i(new C5432d());
    }

    /* JADX INFO: renamed from: e */
    public static void m15818e(EnumC11551N enumC11551N, C2407e.b bVar) {
        enumC11551N.getClass();
        enumC11551N.bindStreamInput = new C2407e.i(bVar);
    }

    /* JADX INFO: renamed from: g */
    public static C2412j m15819g(EnumC11551N enumC11551N, C11557O c11557o) {
        enumC11551N.getClass();
        c11557o.f41787e.size();
        enumC11551N.artworkResultStream.m32270g(c11557o);
        ArrayList arrayList = c11557o.f41787e;
        Objects.requireNonNull(arrayList, "source is null");
        return new C2412j(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5 A[Catch: all -> 0x00e9, Exception -> 0x00f1, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f1, all -> 0x00e9, blocks: (B:35:0x008b, B:37:0x00a5, B:38:0x00af, B:40:0x00b5, B:42:0x00bf, B:44:0x00cc, B:49:0x00d7, B:51:0x00e6), top: B:78:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00e6 A[SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public static void m15820n(EnumC11551N enumC11551N, List list, boolean z10, ArrayList arrayList, CountDownLatch countDownLatch, Map map) {
        long j10;
        C3651d c3651dM2311h;
        Map map2;
        String strValueOf;
        ArtworkVariantType artworkVariantType;
        String strM25341b;
        ArtworkVariantType artworkVariantType2;
        String str;
        boolean z11;
        enumC11551N.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C11510K c11510k = (C11510K) it.next();
            String strValueOf2 = String.valueOf(c11510k.f41673a);
            if (map.containsKey(strValueOf2)) {
                try {
                    for (C23670a.a aVar : (Vector) map.get(strValueOf2)) {
                        String str2 = aVar.f79153b;
                        ArtworkVariantType artworkVariantType3 = aVar.f79154c;
                        String strM25341b2 = C19120e.m25341b(str2, true);
                        String str3 = aVar.f79152a;
                        ArtworkVariantType artworkVariantType4 = c11510k.f41680h;
                        Objects.toString(artworkVariantType3);
                        Objects.toString(artworkVariantType4);
                        String str4 = aVar.f79153b;
                        if (str4 != null && URLUtil.isValidUrl(str4)) {
                            String strM15823q = m15823q(c11510k.f41673a, str3, artworkVariantType3);
                            if (strM15823q != null) {
                                EnumC19125j.INSTANCE.m25359g(strM15823q, strM25341b2);
                            }
                            if (c11510k.f41675c == 6 && artworkVariantType3 == ArtworkVariantType.DEFAULT) {
                                EnumC19125j.INSTANCE.m25360n(strValueOf2, strM25341b2);
                            }
                            if (artworkVariantType3 == artworkVariantType4) {
                                c11510k.f41676d = strM25341b2;
                            }
                        }
                    }
                } catch (IOException unused) {
                    if (c11510k.f41675c == 3) {
                        j10 = c11510k.f41674b;
                        if (j10 != 0) {
                            c3651dM2311h = C1369o.m2311h(1, j10);
                            try {
                                map2 = (Map) m15828z(Collections.singletonList(c3651dM2311h), false).m32291d();
                                strValueOf = String.valueOf(c11510k.f41674b);
                                if (map2.containsKey(strValueOf)) {
                                    for (C23670a.a aVar2 : (Vector) map2.get(strValueOf)) {
                                        String str5 = aVar2.f79153b;
                                        artworkVariantType = aVar2.f79154c;
                                        strM25341b = C19120e.m25341b(str5, true);
                                        artworkVariantType2 = c11510k.f41680h;
                                        Objects.toString(artworkVariantType);
                                        str = aVar2.f79153b;
                                        if (str == null) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            EnumC19125j.INSTANCE.m25359g(m15823q(c11510k.f41674b, aVar2.f79152a, artworkVariantType), strM25341b);
                                            if (artworkVariantType == artworkVariantType2) {
                                                c11510k.f41676d = strM25341b;
                                            }
                                        }
                                    }
                                    c3651dM2311h.m5649d();
                                } else {
                                    c3651dM2311h.m5649d();
                                }
                            } catch (Exception unused2) {
                            } catch (Throwable th2) {
                                c3651dM2311h.m5649d();
                                throw th2;
                            }
                        }
                    }
                    if (z10) {
                        enumC11551N.artistPidsWithoutArtwork.add(Long.valueOf(c11510k.f41673a));
                    }
                    c11510k.f41678f = false;
                }
            }
            if (c11510k.f41675c == 3) {
                j10 = c11510k.f41674b;
                if (j10 != 0) {
                    c3651dM2311h = C1369o.m2311h(1, j10);
                    map2 = (Map) m15828z(Collections.singletonList(c3651dM2311h), false).m32291d();
                    strValueOf = String.valueOf(c11510k.f41674b);
                    if (map2.containsKey(strValueOf)) {
                        while (r8.hasNext()) {
                            String str6 = aVar2.f79153b;
                            artworkVariantType = aVar2.f79154c;
                            strM25341b = C19120e.m25341b(str6, true);
                            artworkVariantType2 = c11510k.f41680h;
                            Objects.toString(artworkVariantType);
                            str = aVar2.f79153b;
                            if (str == null && URLUtil.isValidUrl(str)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                EnumC19125j.INSTANCE.m25359g(m15823q(c11510k.f41674b, aVar2.f79152a, artworkVariantType), strM25341b);
                                if (artworkVariantType == artworkVariantType2) {
                                    c11510k.f41676d = strM25341b;
                                }
                            }
                        }
                        c3651dM2311h.m5649d();
                    } else {
                        c3651dM2311h.m5649d();
                    }
                }
            }
            if (z10 && !map.containsKey(strValueOf2) && c11510k.f41675c == 6 && c11510k.f41680h == ArtworkVariantType.DEFAULT) {
                enumC11551N.artistPidsWithoutArtwork.add(Long.valueOf(c11510k.f41673a));
            }
            c11510k.f41678f = false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C3651d) it2.next()).m5649d();
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: renamed from: o */
    public static C2419q m15821o(EnumC11551N enumC11551N, C11557O c11557o) {
        enumC11551N.getClass();
        c11557o.f41786d.getId();
        CollectionItemView collectionItemView = c11557o.f41786d;
        collectionItemView.getTitle();
        collectionItemView.getContentType();
        C2415m c2415m = new C2415m(new C2414l(c11557o).m32268e(C7482a.f25399c), new C2529v(3));
        InterfaceC0875g<Throwable, AbstractC25917c<C11557O>> interfaceC0875g = enumC11551N.wrapperErrorHandling;
        Objects.requireNonNull(interfaceC0875g, "fallbackSupplier is null");
        return new C2419q(c2415m, interfaceC0875g);
    }

    /* JADX INFO: renamed from: p */
    public static C2419q m15822p(EnumC11551N enumC11551N, List list) {
        enumC11551N.getClass();
        Objects.requireNonNull(list, "item is null");
        C2416n c2416nM32268e = new C2414l(list).m32268e(C7482a.f25399c);
        InterfaceC0875g<List<C11510K>, AbstractC25917c<C11510K>> interfaceC0875g = enumC11551N.queryImageUrlsFromLibraryInternal;
        int i10 = AbstractC25917c.f89470a;
        AbstractC25917c abstractC25917cM32267d = c2416nM32268e.m32267d(interfaceC0875g, i10, i10);
        InterfaceC0875g<Throwable, AbstractC25917c<C11510K>> interfaceC0875g2 = enumC11551N.artworkErrorHandling;
        abstractC25917cM32267d.getClass();
        Objects.requireNonNull(interfaceC0875g2, "fallbackSupplier is null");
        return new C2419q(abstractC25917cM32267d, interfaceC0875g2);
    }

    /* JADX INFO: renamed from: q */
    public static String m15823q(long j10, String str, ArtworkVariantType artworkVariantType) {
        return m15824r((str == null || str.isEmpty()) ? false : true, j10, str, artworkVariantType);
    }

    /* JADX INFO: renamed from: r */
    public static String m15824r(boolean z10, long j10, String str, ArtworkVariantType artworkVariantType) {
        if (!z10) {
            return null;
        }
        return j10 + "_" + str.hashCode() + "_" + artworkVariantType.getValue();
    }

    /* JADX INFO: renamed from: s */
    public static String m15825s(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return null;
        }
        try {
            String strM15826t = m15826t(mediaEntity);
            if (strM15826t != null) {
                return EnumC19125j.INSTANCE.m25363q(strM15826t);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m15826t(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return null;
        }
        String fetchableArtworkToken = mediaEntity.getFetchableArtworkToken();
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        long jLongValue = 0;
        if (Album.isRepresentingMediaType(collectionItemView, 1) || Album.isRepresentingMediaType(collectionItemView, 4)) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes instanceof AlbumLibraryAttributes) {
                jLongValue = ((AlbumLibraryAttributes) libraryAttributes).getRepresentativeItemPersistentId();
            } else if (mediaEntity.getPersistentId() != null) {
                jLongValue = mediaEntity.getPersistentId().longValue();
            }
        } else if (mediaEntity.getPersistentId() != null) {
            jLongValue = mediaEntity.getPersistentId().longValue();
        }
        return m15824r((fetchableArtworkToken == null || fetchableArtworkToken.isEmpty()) ? false : true, jLongValue, fetchableArtworkToken, ArtworkVariantType.DEFAULT);
    }

    /* JADX INFO: renamed from: u */
    public static void m15827u(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
        collectionItemView.getId();
        Objects.toString(artworkVariantType);
        collectionItemView.getTitle();
        collectionItemView.getImageUrl();
        collectionItemView.getPersistentId();
        for (Map.Entry<ArtworkVariantType, String> entry : collectionItemView.getAllArtworkTokens().entrySet()) {
            Objects.toString(entry.getKey());
            entry.getValue().getClass();
            entry.getValue();
        }
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC25927m m15828z(List list, boolean z10) {
        HashMap map = new HashMap();
        if (!C1369o.m2323t() || list == null || list.isEmpty()) {
            return AbstractC25927m.m32287g(map);
        }
        return ((C10503a) C10503a.m15114d0()).mo15099w(list, z10 ? MediaLibrary.EnumC10498c.Screenshot : MediaLibrary.EnumC10498c.Unknown, true).m32293h(new C1901b(list, 4, map));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX INFO: renamed from: v */
    public final void m15829v(C11557O c11557o, a aVar) {
        boolean z10;
        Uri uri;
        boolean z11;
        CollectionItemView collectionItemView = c11557o.f41786d;
        ArtworkVariantType artworkVariantType = c11557o.f41785c;
        if (C21972G0.m28617h(aVar.getImageUrl(artworkVariantType), collectionItemView)) {
            collectionItemView.getId();
            collectionItemView.getTitle();
            return;
        }
        boolean z12 = true;
        long collectionPersistentId = (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 36) ? collectionItemView.getCollectionPersistentId() : collectionItemView.getPersistentId();
        collectionItemView.getTitle();
        collectionItemView.getContentType();
        if (Album.isRepresentingMediaType(collectionItemView, 1) || Album.isRepresentingMediaType(collectionItemView, 4)) {
            Object delegate = collectionItemView instanceof Delegator ? ((Delegator) collectionItemView).getItem() : collectionItemView;
            if (delegate instanceof AlbumCollectionItem) {
                collectionPersistentId = ((AlbumCollectionItem) delegate).getRepresentativeItemPersistentID();
            }
        }
        if (collectionItemView.getContentType() == 4) {
            C18715d c18715dM24829d = C18715d.m24829d();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            c18715dM24829d.getClass();
            if (C18715d.m24831f(contextM15193a)) {
                z10 = false;
            } else {
                try {
                    String str = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
                    String strM15824r = m15824r((str == null || str.isEmpty()) ? false : true, collectionPersistentId, str, artworkVariantType);
                    z11 = (strM15824r == null || EnumC19125j.INSTANCE.m25363q(strM15824r) == null) ? false : true;
                } catch (IOException unused) {
                    collectionItemView.getTitle();
                }
                z10 = !z11;
            }
        } else {
            z10 = false;
        }
        if ((collectionItemView.getContentType() != 4 || z10) && C19116a.m25331i(collectionPersistentId)) {
            String strM25328f = C19116a.m25328f(collectionPersistentId);
            collectionItemView.getTitle();
            aVar.setImageUrl(strM25328f, artworkVariantType);
            return;
        }
        try {
            String str2 = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
            boolean z13 = (str2 == null || str2.isEmpty()) ? false : true;
            String strM15824r2 = m15824r(z13, collectionPersistentId, str2, artworkVariantType);
            String strM25363q = strM15824r2 != null ? EnumC19125j.INSTANCE.m25363q(strM15824r2) : null;
            if (strM25363q == null || !URLUtil.isValidUrl(strM25363q)) {
                ArtworkVariantType artworkVariantType2 = ArtworkVariantType.DEFAULT;
                String strM25362p = artworkVariantType == artworkVariantType2 ? EnumC19125j.INSTANCE.m25362p(collectionPersistentId) : null;
                if (!URLUtil.isValidUrl(strM25362p) && strM15824r2 != null) {
                    strM25362p = EnumC19125j.INSTANCE.m25363q(strM15824r2);
                }
                if (strM25362p != null && URLUtil.isValidUrl(strM25362p)) {
                    aVar.setImageUrl(strM25362p, artworkVariantType);
                    aVar.setImageUrlCacheKey((strM15824r2 == null && collectionItemView.getContentType() == 6) ? String.valueOf(collectionPersistentId) : strM15824r2, artworkVariantType);
                    if (z13) {
                        EnumC19125j enumC19125j = EnumC19125j.INSTANCE;
                        enumC19125j.m25367u(collectionPersistentId);
                        enumC19125j.m25359g(strM15824r2, strM25362p);
                    }
                } else if (z13 && (((uri = Uri.parse(str2)) != null && "file".equalsIgnoreCase(uri.getScheme())) || URLUtil.isValidUrl(str2))) {
                    aVar.setImageUrl(str2, artworkVariantType);
                } else if (collectionItemView.getContentType() == 6 && artworkVariantType == artworkVariantType2 && this.artistPidsWithoutArtwork.contains(Long.valueOf(collectionPersistentId))) {
                    aVar.setImageUrl("error url", artworkVariantType);
                }
            } else {
                aVar.setImageUrl(strM25363q, artworkVariantType);
                aVar.setImageUrlCacheKey(strM15824r2, artworkVariantType);
            }
        } catch (IOException unused2) {
            aVar.setImageUrl("error url", artworkVariantType);
        }
        if (aVar.getImageUrl(artworkVariantType) == null) {
            if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 36) {
                long persistentId = collectionItemView.getPersistentId();
                if (persistentId == 0 || persistentId == collectionPersistentId) {
                    return;
                }
                if (C19116a.m25331i(persistentId)) {
                    String strM25328f2 = C19116a.m25328f(persistentId);
                    collectionItemView.getTitle();
                    aVar.setImageUrl(strM25328f2, artworkVariantType);
                    return;
                }
                try {
                    String str3 = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
                    if (str3 == null || str3.isEmpty()) {
                        z12 = false;
                    }
                    String strM15824r3 = m15824r(z12, persistentId, str3, artworkVariantType);
                    String strM25363q2 = strM15824r3 != null ? EnumC19125j.INSTANCE.m25363q(strM15824r3) : null;
                    if (strM25363q2 == null || !URLUtil.isValidUrl(strM25363q2)) {
                        return;
                    }
                    aVar.setImageUrl(strM25363q2, artworkVariantType);
                    aVar.setImageUrlCacheKey(strM15824r3, artworkVariantType);
                } catch (IOException unused3) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m15830w(DelegatingCollectionItemView delegatingCollectionItemView) {
        m15831x(delegatingCollectionItemView, ArtworkVariantType.DEFAULT);
    }

    /* JADX INFO: renamed from: x */
    public final void m15831x(DelegatingCollectionItemView delegatingCollectionItemView, ArtworkVariantType artworkVariantType) {
        m15827u(delegatingCollectionItemView, artworkVariantType);
        this.streamInput.mo3796c(new C11557O(delegatingCollectionItemView, artworkVariantType));
    }

    /* JADX INFO: renamed from: y */
    public final void m15832y(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
        m15827u(collectionItemView, artworkVariantType);
        this.bindStreamInput.mo3796c(new b(new C11557O(collectionItemView, artworkVariantType), collectionItemView.getImageUrl(artworkVariantType)));
    }
}
