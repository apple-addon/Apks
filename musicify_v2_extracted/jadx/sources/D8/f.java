package D8;

import D1.v;
import Gj.A;
import Gj.C1149a;
import Gj.C1150b;
import Gj.w;
import H.C1151a;
import I6.C1314j;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.C1824b0;
import Uj.C2505d;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.storeapi.model.BagConfig;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2775a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f2776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap<String, D8.b> f2777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap<String, InterfaceC1721r0> f2778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MediaLibrary f2779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2780f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper$1", f = "OfflineLyricsDownloaderWrapper.kt", l = {81}, m = "invokeSuspend")
    public static final class a extends i implements p<c.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f2782b;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f2782b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(c.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2781a;
            if (i10 == 0) {
                r.b(obj);
                c.a aVar2 = (c.a) this.f2782b;
                f fVar = f.f2775a;
                String str = aVar2.f2759a;
                Objects.toString(aVar2.f2760b);
                f fVar2 = f.f2775a;
                this.f2781a = 1;
                if (f.a(fVar2, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            f fVar = f.f2775a;
        }
    }

    static {
        b bVar = new b(D.a.f13561a);
        Xj.c cVar = Y.f13596a;
        C2505d c2505dA = H.a(ei.e.a.C0675a.c(Gj.p.c(), Xj.b.f26480b.v0(5, null)).plus(bVar));
        c cVar2 = new c(c2505dA);
        f2776b = cVar2;
        f2777c = new ConcurrentHashMap<>();
        f2778d = new ConcurrentHashMap<>();
        f2779e = com.apple.android.medialibrary.library.a.d0();
        int i10 = Hj.a.f6551d;
        f2780f = Hj.a.n(C1149a.v(30L, Hj.c.DAYS));
        Q0.B(new C1824b0(Q0.e(cVar2.f2758b), new a(2, null)), c2505dA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(f fVar, c.a aVar, p150gi.c cVar) {
        g gVar;
        String str;
        String str2;
        fVar.getClass();
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f2786d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f2786d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(fVar, cVar);
            }
        } else {
            gVar = new g(fVar, cVar);
        }
        Object obj = gVar.f2784b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f2786d;
        ConcurrentHashMap<String, D8.b> concurrentHashMap = f2777c;
        if (i11 == 0) {
            r.b(obj);
            str = aVar.f2759a;
            D8.b bVar = concurrentHashMap.get(str);
            BaseContentItem baseContentItem = bVar != null ? bVar.f2754a : null;
            c.b bVar2 = c.b.FAILED;
            c.b bVar3 = aVar.f2760b;
            String str3 = aVar.f2761c;
            if (bVar3 == bVar2) {
                d(str3);
            } else {
                gVar.f2783a = str;
                gVar.f2786d = 1;
                if (fVar.e(baseContentItem, str3, gVar) == obj2) {
                    return obj2;
                }
                str2 = str;
            }
            concurrentHashMap.remove(str);
            f2778d.remove(str);
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = gVar.f2783a;
        r.b(obj);
        str = str2;
        concurrentHashMap.remove(str);
        f2778d.remove(str);
        return Unit.f62964a;
    }

    public static void b(D8.b bVar) {
        InterfaceC1721r0 interfaceC1721r0;
        BaseContentItem baseContentItem = bVar.f2754a;
        String id2 = baseContentItem.getId();
        baseContentItem.getTitle();
        ConcurrentHashMap<String, D8.b> concurrentHashMap = f2777c;
        boolean zContainsKey = concurrentHashMap.containsKey(id2);
        ConcurrentHashMap<String, InterfaceC1721r0> concurrentHashMap2 = f2778d;
        if (!zContainsKey || (concurrentHashMap2.containsKey(id2) && (interfaceC1721r0 = concurrentHashMap2.get(id2)) != null && interfaceC1721r0.e0())) {
            concurrentHashMap.put(id2, bVar);
            c cVar = f2776b;
            cVar.getClass();
            f2775a.getClass();
            String strC = c();
            Xj.c cVar2 = Y.f13596a;
            concurrentHashMap2.put(id2, C1699g.c(cVar.f2757a, Xj.b.f26480b, null, new d(bVar, cVar, strC, null), 2));
        }
    }

    public static String c() throws NoSuchAlgorithmException {
        String strValueOf = String.valueOf(v.e().a().dsid());
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strValueOf.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        l.f(bArrDigest, "digest(...)");
        String strD = "";
        for (byte b10 : bArrDigest) {
            strD = A.c.d(strD, String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
        }
        return strD;
    }

    public static void d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object e(BaseContentItem baseContentItem, String str, p150gi.c cVar) {
        h hVar;
        String str2;
        m mVarE;
        Object objB;
        long jB;
        f fVar = this;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f2791e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f2791e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(fVar, cVar);
            }
        } else {
            hVar = new h(fVar, cVar);
        }
        h hVar2 = hVar;
        Object obj = hVar2.f2789c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar2.f2791e;
        if (i11 == 0) {
            r.b(obj);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.isReady() && str != null && str.length() != 0) {
                    M6.d dVarA = M6.d.a(baseContentItem);
                    l.f(dVarA, "create(...)");
                    M6.b bVar = M6.b.LYRICS;
                    BagConfig bagConfigB = C1151a.b();
                    Long lValueOf = null;
                    String offlineLyricsTTL = bagConfigB != null ? bagConfigB.getOfflineLyricsTTL() : null;
                    long jLongValue = f2780f;
                    if (offlineLyricsTTL != null && offlineLyricsTTL.length() != 0) {
                        D8.a.f2753a.getClass();
                        if (w.E(offlineLyricsTTL, "PT", false)) {
                            lValueOf = D8.a.a(offlineLyricsTTL);
                        } else if (w.E(offlineLyricsTTL, "P", false)) {
                            int iN = A.N(offlineLyricsTTL, 'T', 0, 6);
                            if (iN != -1) {
                                String strSubstring = offlineLyricsTTL.substring(0, iN);
                                l.f(strSubstring, "substring(...)");
                                String strSubstring2 = offlineLyricsTTL.substring(iN, offlineLyricsTTL.length());
                                l.f(strSubstring2, "substring(...)");
                                String strConcat = "P".concat(strSubstring2);
                                long jB2 = D8.a.b(strSubstring);
                                Long lA = D8.a.a(strConcat);
                                jB = jB2 + (lA != null ? lA.longValue() : 0L);
                            } else {
                                jB = D8.a.b(offlineLyricsTTL);
                            }
                            lValueOf = Long.valueOf(jB);
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                        }
                    }
                    M6.a aVar3 = new M6.a(dVarA, str, 0L, 0L, null, bVar, System.currentTimeMillis() + jLongValue, 28);
                    str2 = str;
                    if (aVar2.isReady()) {
                        mVarE = C1314j.v(aVar2.f37778g, aVar3, MediaLibrary.d.SourceLibraryPage, aVar2, aVar2.f37775d, aVar2.f37776e);
                    } else {
                        mVarE = m.e(new A6.b("setItemLyricsDownloaded() error, state = " + aVar2.f37779h));
                    }
                    hVar2.f2787a = fVar;
                    hVar2.f2788b = str2;
                    hVar2.f2791e = 1;
                    objB = j.b(mVarE, hVar2);
                    if (objB == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            d(str);
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str3 = hVar2.f2788b;
        f fVar2 = hVar2.f2787a;
        r.b(obj);
        str2 = str3;
        fVar = fVar2;
        objB = obj;
        l.f(objB, "toSuspendable(...)");
        if (((SVMediaError) objB).code() != SVMediaError.a.NoError) {
            fVar.getClass();
            d(str2);
        }
        return Unit.f62964a;
    }
}
