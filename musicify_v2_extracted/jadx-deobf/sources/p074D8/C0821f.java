package p074D8;

import ai.C8541r;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.storeapi.model.BagConfig;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p006A6.C0076b;
import p067D1.C0767v;
import p1000zh.AbstractC25927m;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1711b;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p150H.C1787a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p177I6.C2297j;
import p259M6.C3648a;
import p259M6.C3651d;
import p259M6.EnumC3649b;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4855b0;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p993z9.C25772j;

/* JADX INFO: renamed from: D8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0821f {

    /* JADX INFO: renamed from: a */
    public static final C0821f f2777a = new C0821f();

    /* JADX INFO: renamed from: b */
    public static final C0818c f2778b;

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap<String, C0817b> f2779c;

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap<String, InterfaceC4124r0> f2780d;

    /* JADX INFO: renamed from: e */
    public static final MediaLibrary f2781e;

    /* JADX INFO: renamed from: f */
    public static final long f2782f;

    /* JADX INFO: renamed from: D8.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper$1", m24904f = "OfflineLyricsDownloaderWrapper.kt", m24905l = {81}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C0818c.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2783a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f2784b;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f2784b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C0818c.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2783a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0818c.a aVar = (C0818c.a) this.f2784b;
                C0821f c0821f = C0821f.f2777a;
                String str = aVar.f2761a;
                Objects.toString(aVar.f2762b);
                C0821f c0821f2 = C0821f.f2777a;
                this.f2783a = 1;
                if (C0821f.m1465a(c0821f2, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: D8.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C0821f c0821f = C0821f.f2777a;
        }
    }

    static {
        b bVar = new b(InterfaceC4046D.a.f13735a);
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), ExecutorC7857b.f26834b.mo6127v0(5, null)).plus(bVar));
        C0818c c0818c = new C0818c(c6877dM6142a);
        f2778b = c0818c;
        f2779c = new ConcurrentHashMap<>();
        f2780d = new ConcurrentHashMap<>();
        f2781e = C10503a.m15114d0();
        int i10 = C2035a.f6615d;
        f2782f = C2035a.m3373n(C1710a.m2908v(30L, EnumC2037c.DAYS));
        C12947Q0.m16664B(new C4855b0(C12947Q0.m16675e(c0818c.f2760b), new a(2, null)), c6877dM6142a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m1465a(C0821f c0821f, C0818c.a aVar, AbstractC18775c abstractC18775c) {
        C0822g c0822g;
        String str;
        String str2;
        c0821f.getClass();
        if (abstractC18775c instanceof C0822g) {
            c0822g = (C0822g) abstractC18775c;
            int i10 = c0822g.f2788d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0822g.f2788d = i10 - Integer.MIN_VALUE;
            } else {
                c0822g = new C0822g(c0821f, abstractC18775c);
            }
        } else {
            c0822g = new C0822g(c0821f, abstractC18775c);
        }
        Object obj = c0822g.f2786b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0822g.f2788d;
        ConcurrentHashMap<String, C0817b> concurrentHashMap = f2779c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            str = aVar.f2761a;
            C0817b c0817b = concurrentHashMap.get(str);
            BaseContentItem baseContentItem = c0817b != null ? c0817b.f2756a : null;
            C0818c.b bVar = C0818c.b.FAILED;
            C0818c.b bVar2 = aVar.f2762b;
            String str3 = aVar.f2763c;
            if (bVar2 == bVar) {
                m1468d(str3);
            } else {
                c0822g.f2785a = str;
                c0822g.f2788d = 1;
                if (c0821f.m1469e(baseContentItem, str3, c0822g) == obj2) {
                    return obj2;
                }
                str2 = str;
            }
            concurrentHashMap.remove(str);
            f2780d.remove(str);
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = c0822g.f2785a;
        C8541r.m11034b(obj);
        str = str2;
        concurrentHashMap.remove(str);
        f2780d.remove(str);
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public static void m1466b(C0817b c0817b) {
        InterfaceC4124r0 interfaceC4124r0;
        BaseContentItem baseContentItem = c0817b.f2756a;
        String id2 = baseContentItem.getId();
        baseContentItem.getTitle();
        ConcurrentHashMap<String, C0817b> concurrentHashMap = f2779c;
        boolean zContainsKey = concurrentHashMap.containsKey(id2);
        ConcurrentHashMap<String, InterfaceC4124r0> concurrentHashMap2 = f2780d;
        if (!zContainsKey || (concurrentHashMap2.containsKey(id2) && (interfaceC4124r0 = concurrentHashMap2.get(id2)) != null && interfaceC4124r0.mo6133e0())) {
            concurrentHashMap.put(id2, c0817b);
            C0818c c0818c = f2778b;
            c0818c.getClass();
            f2777a.getClass();
            String strM1467c = m1467c();
            C7858c c7858c = C4087Y.f13770a;
            concurrentHashMap2.put(id2, C4101g.m6221c(c0818c.f2759a, ExecutorC7857b.f26834b, null, new C0819d(c0817b, c0818c, strM1467c, null), 2));
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m1467c() throws NoSuchAlgorithmException {
        String strValueOf = String.valueOf(C0767v.m1394e().m26791a().dsid());
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strValueOf.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        C19981l.m26524f(bArrDigest, "digest(...)");
        String strM10d = "";
        for (byte b10 : bArrDigest) {
            strM10d = C0002c.m10d(strM10d, String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
        }
        return strM10d;
    }

    /* JADX INFO: renamed from: d */
    public static void m1468d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: e */
    public final Object m1469e(BaseContentItem baseContentItem, String str, AbstractC18775c abstractC18775c) {
        C0823h c0823h;
        String str2;
        AbstractC25927m abstractC25927mM32286e;
        Object objM32194b;
        long jM1463b;
        C0821f c0821f = this;
        if (abstractC18775c instanceof C0823h) {
            c0823h = (C0823h) abstractC18775c;
            int i10 = c0823h.f2793e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0823h.f2793e = i10 - Integer.MIN_VALUE;
            } else {
                c0823h = new C0823h(c0821f, abstractC18775c);
            }
        } else {
            c0823h = new C0823h(c0821f, abstractC18775c);
        }
        C0823h c0823h2 = c0823h;
        Object obj = c0823h2.f2791c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0823h2.f2793e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady() && str != null && str.length() != 0) {
                    C3651d c3651dM5646a = C3651d.m5646a(baseContentItem);
                    C19981l.m26524f(c3651dM5646a, "create(...)");
                    EnumC3649b enumC3649b = EnumC3649b.LYRICS;
                    BagConfig bagConfigM3016b = C1787a.m3016b();
                    Long lValueOf = null;
                    String offlineLyricsTTL = bagConfigM3016b != null ? bagConfigM3016b.getOfflineLyricsTTL() : null;
                    long jLongValue = f2782f;
                    if (offlineLyricsTTL != null && offlineLyricsTTL.length() != 0) {
                        C0816a.f2755a.getClass();
                        if (C1732w.m2973E(offlineLyricsTTL, "PT", false)) {
                            lValueOf = C0816a.m1462a(offlineLyricsTTL);
                        } else if (C1732w.m2973E(offlineLyricsTTL, "P", false)) {
                            int iM2857N = C1708A.m2857N(offlineLyricsTTL, 'T', 0, 6);
                            if (iM2857N != -1) {
                                String strSubstring = offlineLyricsTTL.substring(0, iM2857N);
                                C19981l.m26524f(strSubstring, "substring(...)");
                                String strSubstring2 = offlineLyricsTTL.substring(iM2857N, offlineLyricsTTL.length());
                                C19981l.m26524f(strSubstring2, "substring(...)");
                                String strConcat = "P".concat(strSubstring2);
                                long jM1463b2 = C0816a.m1463b(strSubstring);
                                Long lM1462a = C0816a.m1462a(strConcat);
                                jM1463b = jM1463b2 + (lM1462a != null ? lM1462a.longValue() : 0L);
                            } else {
                                jM1463b = C0816a.m1463b(offlineLyricsTTL);
                            }
                            lValueOf = Long.valueOf(jM1463b);
                        }
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                        }
                    }
                    C3648a c3648a = new C3648a(c3651dM5646a, str, 0L, 0L, null, enumC3649b, System.currentTimeMillis() + jLongValue, 28);
                    str2 = str;
                    if (c10503a.isReady()) {
                        abstractC25927mM32286e = C2297j.m3639v(c10503a.f38371g, c3648a, MediaLibrary.EnumC10499d.SourceLibraryPage, c10503a, c10503a.f38368d, c10503a.f38369e);
                    } else {
                        abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("setItemLyricsDownloaded() error, state = " + c10503a.f38372h));
                    }
                    c0823h2.f2789a = c0821f;
                    c0823h2.f2790b = str2;
                    c0823h2.f2793e = 1;
                    objM32194b = C25772j.m32194b(abstractC25927mM32286e, c0823h2);
                    if (objM32194b == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            m1468d(str);
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str3 = c0823h2.f2790b;
        C0821f c0821f2 = c0823h2.f2789a;
        C8541r.m11034b(obj);
        str2 = str3;
        c0821f = c0821f2;
        objM32194b = obj;
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        if (((SVMediaError) objM32194b).code() != SVMediaError.EnumC10513a.NoError) {
            c0821f.getClass();
            m1468d(str2);
        }
        return Unit.f64582a;
    }
}
