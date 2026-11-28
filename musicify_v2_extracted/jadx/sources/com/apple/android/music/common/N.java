package com.apple.android.music.common;

import I3.C1299u;
import I3.C1300v;
import I3.C1301w;
import I6.C1323t;
import J3.C1352n;
import J3.C1362t;
import J3.C1364v;
import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum N {
    INSTANCE;

    private static final int MAX_ALLOWED_ML_REQUEST_AT_A_TIME = 200;
    private static final int MIN_BUFFER_TIMEOUT = 200;
    private final String TAG = N.class.getSimpleName();
    private final Set<Long> artistPidsWithoutArtwork = ConcurrentHashMap.newKeySet();
    private final Dh.g<Throwable, p522zh.c<K>> artworkErrorHandling;
    private Ch.a<K> artworkResultStream;
    private p522zh.d<b> bindStreamInput;
    private final Dh.g<List<O>, p522zh.c<O>> capNumberOfRequests;
    private final Dh.g<O, p522zh.c<O>> initMLArtworkRequest;
    private final Dh.h<List<K>> isArtworkNotEmpty;
    private final Dh.h<List<O>> isNotEmpty;
    private final Dh.h<O> networkCheck;
    private final Dh.g<O, p522zh.c<K>> processMLArtworkAndObserveResult;
    private final Dh.g<List<K>, p522zh.c<K>> queryAndSaveImageUrlsFromLibrary;
    private final Dh.g<List<K>, p522zh.c<K>> queryImageUrlsFromLibraryInternal;
    private p522zh.d<O> streamInput;
    private final Dh.h<O> unsatisfied4UpArtworkRequest;
    private final Dh.h<O> unsatisfiedArtworkRequest;
    private final Dh.g<O, O> usePlaceholderOnRequest;
    private final Dh.g<O, O> useValidCached4UpArtwork;
    private final Dh.g<O, O> useValidCachedArtwork;
    private final Dh.g<Throwable, p522zh.c<O>> wrapperErrorHandling;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        String getImageUrl(ArtworkVariantType artworkVariantType);

        void setImageUrl(String str, ArtworkVariantType artworkVariantType);

        void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O f40566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f40567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f40568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f40570e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f40571f;

        public b(O o10, String str) {
            this.f40566a = o10;
            this.f40567b = str;
        }

        @Override // com.apple.android.music.common.N.a
        public final String getImageUrl(ArtworkVariantType artworkVariantType) {
            return this.f40569d ? this.f40568c : this.f40567b;
        }

        @Override // com.apple.android.music.common.N.a
        public final void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
            this.f40568c = str;
            this.f40569d = true;
        }

        @Override // com.apple.android.music.common.N.a
        public final void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
            this.f40570e = str;
            this.f40571f = true;
        }
    }

    N() {
        int i10 = 2;
        G8.e eVar = new G8.e(this, i10);
        this.useValidCachedArtwork = eVar;
        G8.g gVar = new G8.g(this, 5);
        this.unsatisfiedArtworkRequest = gVar;
        int i11 = 6;
        J4.S s10 = new J4.S(this, i11);
        this.isNotEmpty = s10;
        int i12 = 3;
        G8.i iVar = new G8.i(this, i12);
        this.capNumberOfRequests = iVar;
        this.wrapperErrorHandling = new J4.U(this);
        G8.k kVar = new G8.k(this);
        this.initMLArtworkRequest = kVar;
        G8.l lVar = new G8.l(this, i12);
        this.useValidCached4UpArtwork = lVar;
        J4.N0 n10 = new J4.N0(this, i11);
        this.usePlaceholderOnRequest = n10;
        J4.Y y10 = new J4.Y(this, i11);
        this.unsatisfied4UpArtworkRequest = y10;
        C1362t c1362t = new C1362t();
        this.networkCheck = c1362t;
        G8.p pVar = new G8.p(this, i12);
        this.processMLArtworkAndObserveResult = pVar;
        B3.b bVar = new B3.b();
        this.isArtworkNotEmpty = bVar;
        this.queryImageUrlsFromLibraryInternal = new C1323t(this, i10);
        G8.v vVar = new G8.v(this);
        this.artworkErrorHandling = vVar;
        G8.w wVar = new G8.w(this, i12);
        this.queryAndSaveImageUrlsFromLibrary = wVar;
        Ih.i iVar2 = new Ih.i(new zk.a[]{new Ih.m(p522zh.c.c(new C1299u(this), p522zh.a.LATEST), eVar), new Ih.m(new Ih.m(p522zh.c.c(new C1300v(this, 5), p522zh.a.BUFFER).e(Wh.a.f25062c), new C1301w(this, 1)).e(p502yh.a.a()), new I.B0())});
        Fh.a.h hVar = Fh.a.f4428a;
        int i13 = p522zh.c.f87519a;
        p522zh.c cVarD = iVar2.d(hVar, 2, i13);
        cVarD.getClass();
        Ih.o oVar = new Ih.o(new Ih.p(new Ih.g(cVarD, gVar)), new C1352n(this, 5));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p522zh.c cVarD2 = new Ih.g(oVar.b(200L), s10).d(iVar, i13, i13).d(kVar, i13, i13);
        cVarD2.getClass();
        p522zh.c cVarD3 = new Ih.g(new Ih.g(new Ih.g(new Ih.m(new Ih.m(cVarD2, lVar), n10), y10), c1362t).d(pVar, i13, i13).b(100L), bVar).d(wVar, i13, i13);
        cVarD3.getClass();
        Ih.r rVarF = new Ih.q(cVarD3, vVar).e(p502yh.a.a()).f();
        this.artworkResultStream = rVarF;
        rVarF.i(new Rh.d());
    }

    public static void e(N n10, Ih.e.b bVar) {
        n10.getClass();
        n10.bindStreamInput = new Ih.e.i(bVar);
    }

    public static Ih.j g(N n10, O o10) {
        n10.getClass();
        o10.f40601e.size();
        n10.artworkResultStream.g(o10);
        ArrayList arrayList = o10.f40601e;
        Objects.requireNonNull(arrayList, "source is null");
        return new Ih.j(arrayList);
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
    public static void n(N n10, List list, boolean z10, ArrayList arrayList, CountDownLatch countDownLatch, Map map) {
        long j10;
        M6.d dVarH;
        Map map2;
        String strValueOf;
        ArtworkVariantType artworkVariantType;
        String strB;
        ArtworkVariantType artworkVariantType2;
        String str;
        boolean z11;
        n10.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            K k10 = (K) it.next();
            String strValueOf2 = String.valueOf(k10.f40487a);
            if (map.containsKey(strValueOf2)) {
                try {
                    for (p434v6.a.C0853a c0853a : (Vector) map.get(strValueOf2)) {
                        String str2 = c0853a.f77396b;
                        ArtworkVariantType artworkVariantType3 = c0853a.f77397c;
                        String strB2 = p179i7.e.b(str2, true);
                        String str3 = c0853a.f77395a;
                        ArtworkVariantType artworkVariantType4 = k10.f40494h;
                        Objects.toString(artworkVariantType3);
                        Objects.toString(artworkVariantType4);
                        String str4 = c0853a.f77396b;
                        if (str4 != null && URLUtil.isValidUrl(str4)) {
                            String strQ = q(k10.f40487a, str3, artworkVariantType3);
                            if (strQ != null) {
                                p179i7.j.INSTANCE.g(strQ, strB2);
                            }
                            if (k10.f40489c == 6 && artworkVariantType3 == ArtworkVariantType.DEFAULT) {
                                p179i7.j.INSTANCE.n(strValueOf2, strB2);
                            }
                            if (artworkVariantType3 == artworkVariantType4) {
                                k10.f40490d = strB2;
                            }
                        }
                    }
                } catch (IOException unused) {
                    if (k10.f40489c == 3) {
                        j10 = k10.f40488b;
                        if (j10 != 0) {
                            dVarH = F9.o.h(1, j10);
                            try {
                                map2 = (Map) z(Collections.singletonList(dVarH), false).d();
                                strValueOf = String.valueOf(k10.f40488b);
                                if (map2.containsKey(strValueOf)) {
                                    for (p434v6.a.C0853a c0853a2 : (Vector) map2.get(strValueOf)) {
                                        String str5 = c0853a2.f77396b;
                                        artworkVariantType = c0853a2.f77397c;
                                        strB = p179i7.e.b(str5, true);
                                        artworkVariantType2 = k10.f40494h;
                                        Objects.toString(artworkVariantType);
                                        str = c0853a2.f77396b;
                                        if (str == null) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            p179i7.j.INSTANCE.g(q(k10.f40488b, c0853a2.f77395a, artworkVariantType), strB);
                                            if (artworkVariantType == artworkVariantType2) {
                                                k10.f40490d = strB;
                                            }
                                        }
                                    }
                                    dVarH.d();
                                } else {
                                    dVarH.d();
                                }
                            } catch (Exception unused2) {
                            } catch (Throwable th2) {
                                dVarH.d();
                                throw th2;
                            }
                        }
                    }
                    if (z10) {
                        n10.artistPidsWithoutArtwork.add(Long.valueOf(k10.f40487a));
                    }
                    k10.f40492f = false;
                }
            }
            if (k10.f40489c == 3) {
                j10 = k10.f40488b;
                if (j10 != 0) {
                    dVarH = F9.o.h(1, j10);
                    map2 = (Map) z(Collections.singletonList(dVarH), false).d();
                    strValueOf = String.valueOf(k10.f40488b);
                    if (map2.containsKey(strValueOf)) {
                        while (r8.hasNext()) {
                            String str6 = c0853a2.f77396b;
                            artworkVariantType = c0853a2.f77397c;
                            strB = p179i7.e.b(str6, true);
                            artworkVariantType2 = k10.f40494h;
                            Objects.toString(artworkVariantType);
                            str = c0853a2.f77396b;
                            if (str == null && URLUtil.isValidUrl(str)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                p179i7.j.INSTANCE.g(q(k10.f40488b, c0853a2.f77395a, artworkVariantType), strB);
                                if (artworkVariantType == artworkVariantType2) {
                                    k10.f40490d = strB;
                                }
                            }
                        }
                        dVarH.d();
                    } else {
                        dVarH.d();
                    }
                }
            }
            if (z10 && !map.containsKey(strValueOf2) && k10.f40489c == 6 && k10.f40494h == ArtworkVariantType.DEFAULT) {
                n10.artistPidsWithoutArtwork.add(Long.valueOf(k10.f40487a));
            }
            k10.f40492f = false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((M6.d) it2.next()).d();
        }
        countDownLatch.countDown();
    }

    public static Ih.q o(N n10, O o10) {
        n10.getClass();
        o10.f40600d.getId();
        CollectionItemView collectionItemView = o10.f40600d;
        collectionItemView.getTitle();
        collectionItemView.getContentType();
        Ih.m mVar = new Ih.m(new Ih.l(o10).e(Wh.a.f25062c), new C1364v(3));
        Dh.g<Throwable, p522zh.c<O>> gVar = n10.wrapperErrorHandling;
        Objects.requireNonNull(gVar, "fallbackSupplier is null");
        return new Ih.q(mVar, gVar);
    }

    public static Ih.q p(N n10, List list) {
        n10.getClass();
        Objects.requireNonNull(list, "item is null");
        Ih.n nVarE = new Ih.l(list).e(Wh.a.f25062c);
        Dh.g<List<K>, p522zh.c<K>> gVar = n10.queryImageUrlsFromLibraryInternal;
        int i10 = p522zh.c.f87519a;
        p522zh.c cVarD = nVarE.d(gVar, i10, i10);
        Dh.g<Throwable, p522zh.c<K>> gVar2 = n10.artworkErrorHandling;
        cVarD.getClass();
        Objects.requireNonNull(gVar2, "fallbackSupplier is null");
        return new Ih.q(cVarD, gVar2);
    }

    public static String q(long j10, String str, ArtworkVariantType artworkVariantType) {
        return r((str == null || str.isEmpty()) ? false : true, j10, str, artworkVariantType);
    }

    public static String r(boolean z10, long j10, String str, ArtworkVariantType artworkVariantType) {
        if (!z10) {
            return null;
        }
        return j10 + "_" + str.hashCode() + "_" + artworkVariantType.getValue();
    }

    public static String s(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return null;
        }
        try {
            String strT = t(mediaEntity);
            if (strT != null) {
                return p179i7.j.INSTANCE.q(strT);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public static String t(MediaEntity mediaEntity) {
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
        return r((fetchableArtworkToken == null || fetchableArtworkToken.isEmpty()) ? false : true, jLongValue, fetchableArtworkToken, ArtworkVariantType.DEFAULT);
    }

    public static void u(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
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

    public static p522zh.m z(List list, boolean z10) {
        HashMap map = new HashMap();
        if (!F9.o.t() || list == null || list.isEmpty()) {
            return p522zh.m.g(map);
        }
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).w(list, z10 ? MediaLibrary.c.Screenshot : MediaLibrary.c.Unknown, true).h(new H6.b(list, 4, map));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    public final void v(O o10, a aVar) {
        boolean z10;
        Uri uri;
        boolean z11;
        CollectionItemView collectionItemView = o10.f40600d;
        ArtworkVariantType artworkVariantType = o10.f40599c;
        if (p338q8.G0.h(aVar.getImageUrl(artworkVariantType), collectionItemView)) {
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
            p144gc.d dVarD = p144gc.d.d();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            dVarD.getClass();
            if (p144gc.d.f(contextA)) {
                z10 = false;
            } else {
                try {
                    String str = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
                    String strR = r((str == null || str.isEmpty()) ? false : true, collectionPersistentId, str, artworkVariantType);
                    z11 = (strR == null || p179i7.j.INSTANCE.q(strR) == null) ? false : true;
                } catch (IOException unused) {
                    collectionItemView.getTitle();
                }
                z10 = !z11;
            }
        } else {
            z10 = false;
        }
        if ((collectionItemView.getContentType() != 4 || z10) && p179i7.a.i(collectionPersistentId)) {
            String strF = p179i7.a.f(collectionPersistentId);
            collectionItemView.getTitle();
            aVar.setImageUrl(strF, artworkVariantType);
            return;
        }
        try {
            String str2 = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
            boolean z13 = (str2 == null || str2.isEmpty()) ? false : true;
            String strR2 = r(z13, collectionPersistentId, str2, artworkVariantType);
            String strQ = strR2 != null ? p179i7.j.INSTANCE.q(strR2) : null;
            if (strQ == null || !URLUtil.isValidUrl(strQ)) {
                ArtworkVariantType artworkVariantType2 = ArtworkVariantType.DEFAULT;
                String strP = artworkVariantType == artworkVariantType2 ? p179i7.j.INSTANCE.p(collectionPersistentId) : null;
                if (!URLUtil.isValidUrl(strP) && strR2 != null) {
                    strP = p179i7.j.INSTANCE.q(strR2);
                }
                if (strP != null && URLUtil.isValidUrl(strP)) {
                    aVar.setImageUrl(strP, artworkVariantType);
                    aVar.setImageUrlCacheKey((strR2 == null && collectionItemView.getContentType() == 6) ? String.valueOf(collectionPersistentId) : strR2, artworkVariantType);
                    if (z13) {
                        p179i7.j jVar = p179i7.j.INSTANCE;
                        jVar.u(collectionPersistentId);
                        jVar.g(strR2, strP);
                    }
                } else if (z13 && (((uri = Uri.parse(str2)) != null && "file".equalsIgnoreCase(uri.getScheme())) || URLUtil.isValidUrl(str2))) {
                    aVar.setImageUrl(str2, artworkVariantType);
                } else if (collectionItemView.getContentType() == 6 && artworkVariantType == artworkVariantType2 && this.artistPidsWithoutArtwork.contains(Long.valueOf(collectionPersistentId))) {
                    aVar.setImageUrl("error url", artworkVariantType);
                }
            } else {
                aVar.setImageUrl(strQ, artworkVariantType);
                aVar.setImageUrlCacheKey(strR2, artworkVariantType);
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
                if (p179i7.a.i(persistentId)) {
                    String strF2 = p179i7.a.f(persistentId);
                    collectionItemView.getTitle();
                    aVar.setImageUrl(strF2, artworkVariantType);
                    return;
                }
                try {
                    String str3 = collectionItemView.getAllArtworkTokens().get(artworkVariantType);
                    if (str3 == null || str3.isEmpty()) {
                        z12 = false;
                    }
                    String strR3 = r(z12, persistentId, str3, artworkVariantType);
                    String strQ2 = strR3 != null ? p179i7.j.INSTANCE.q(strR3) : null;
                    if (strQ2 == null || !URLUtil.isValidUrl(strQ2)) {
                        return;
                    }
                    aVar.setImageUrl(strQ2, artworkVariantType);
                    aVar.setImageUrlCacheKey(strR3, artworkVariantType);
                } catch (IOException unused3) {
                }
            }
        }
    }

    public final void w(DelegatingCollectionItemView delegatingCollectionItemView) {
        x(delegatingCollectionItemView, ArtworkVariantType.DEFAULT);
    }

    public final void x(DelegatingCollectionItemView delegatingCollectionItemView, ArtworkVariantType artworkVariantType) {
        u(delegatingCollectionItemView, artworkVariantType);
        this.streamInput.c(new O(delegatingCollectionItemView, artworkVariantType));
    }

    public final void y(CollectionItemView collectionItemView, ArtworkVariantType artworkVariantType) {
        u(collectionItemView, artworkVariantType);
        this.bindStreamInput.c(new b(new O(collectionItemView, artworkVariantType), collectionItemView.getImageUrl(artworkVariantType)));
    }
}
