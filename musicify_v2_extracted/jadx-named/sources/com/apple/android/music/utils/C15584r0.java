package com.apple.android.music.utils;

import ai.C8541r;
import android.os.Debug;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1725p;
import p149Gj.C1731v;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p363R6.C5033b;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15584r0 {

    /* JADX INFO: renamed from: a */
    public static final C15584r0 f52782a = new C15584r0();

    /* JADX INFO: renamed from: b */
    public static final String f52783b = C15584r0.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static final C6877d f52784c;

    /* JADX INFO: renamed from: d */
    public static final long f52785d;

    /* JADX INFO: renamed from: e */
    public static volatile long f52786e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Started;
        public static final a Stopped;

        static {
            a aVar = new a("Stopped", 0);
            Stopped = aVar;
            a aVar2 = new a("Started", 1);
            Started = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.MemoryLogger$logNow$1", m24904f = "MemoryLogger.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52787a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f52787a = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f52787a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Map<String, String> memoryStats;
            Debug.MemoryInfo memoryInfo;
            Integer numM2967q;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C15584r0 c15584r0 = C15584r0.f52782a;
            String str = this.f52787a;
            c15584r0.getClass();
            Debug.MemoryInfo memoryInfo2 = null;
            try {
                Runtime runtime = Runtime.getRuntime();
                long j10 = 1048576;
                long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / j10;
                C15584r0.f52786e = jFreeMemory;
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() / j10;
                long nativeHeapSize = Debug.getNativeHeapSize() / j10;
                long nativeHeapFreeSize = Debug.getNativeHeapFreeSize() / j10;
                Debug.MemoryInfo memoryInfo3 = new Debug.MemoryInfo();
                try {
                    Debug.getMemoryInfo(memoryInfo3);
                    int i10 = memoryInfo3.nativePss / 1024;
                    int i11 = memoryInfo3.dalvikPss / 1024;
                    int i12 = memoryInfo3.otherPss / 1024;
                    Map<String, String> memoryStats2 = memoryInfo3.getMemoryStats();
                    String str2 = memoryStats2.get("summary.graphics");
                    if (str2 != null) {
                        try {
                            C1731v.m2967q(str2);
                        } catch (Exception unused) {
                            memoryInfo2 = memoryInfo3;
                            if (memoryInfo2 != null && (memoryStats = memoryInfo2.getMemoryStats()) != null) {
                            }
                            return Unit.f64582a;
                        } catch (Throwable th2) {
                            th = th2;
                            memoryInfo2 = memoryInfo3;
                            if (memoryInfo2 != null && (memoryStats = memoryInfo2.getMemoryStats()) != null) {
                                memoryStats.clear();
                            }
                            throw th;
                        }
                    }
                    String str3 = memoryStats2.get("summary.code");
                    if (str3 != null) {
                        C1731v.m2967q(str3);
                    }
                    String str4 = memoryStats2.get("summary.stack");
                    if (str4 != null) {
                        C1731v.m2967q(str4);
                    }
                    String str5 = memoryStats2.get("summary.private-other");
                    if (str5 != null) {
                        C1731v.m2967q(str5);
                    }
                    String str6 = memoryStats2.get("summary.system");
                    if (str6 != null) {
                        C1731v.m2967q(str6);
                    }
                    String str7 = memoryStats2.get("summary.total-swap");
                    if (str7 != null) {
                        C1731v.m2967q(str7);
                    }
                    String str8 = memoryStats2.get("summary.total-pss");
                    int iIntValue = ((str8 == null || (numM2967q = C1731v.m2967q(str8)) == null) ? 0 : numM2967q.intValue()) / 1024;
                    String str9 = C15584r0.f52783b;
                    long j11 = C15584r0.f52785d;
                    if (C19422c.m25781g()) {
                        memoryInfo = memoryInfo3;
                        try {
                            C5033b.m7330f(str9, "DEBUGHEAP_" + str + ": javaUsed=" + jFreeMemory + "MB, javaMax=" + j11 + "MB, nativeSize=" + nativeHeapSize + "MB, nativeAllocated=" + nativeHeapAllocatedSize + "MB, nativeFree=" + nativeHeapFreeSize + "MB, totalPSS=" + iIntValue + "MB (native=" + i10 + "MB, dalvik=" + i11 + "MB, other=" + i12 + "MB)", false);
                        } catch (Exception unused2) {
                            memoryInfo2 = memoryInfo;
                            if (memoryInfo2 != null) {
                            }
                            return Unit.f64582a;
                        } catch (Throwable th3) {
                            th = th3;
                            memoryInfo2 = memoryInfo;
                            if (memoryInfo2 != null) {
                                memoryStats.clear();
                            }
                            throw th;
                        }
                    } else {
                        memoryInfo = memoryInfo3;
                    }
                    Map<String, String> memoryStats3 = memoryInfo.getMemoryStats();
                    if (memoryStats3 != null) {
                        memoryStats3.clear();
                    }
                } catch (Exception unused3) {
                    memoryInfo = memoryInfo3;
                } catch (Throwable th4) {
                    th = th4;
                    memoryInfo = memoryInfo3;
                }
            } catch (Exception unused4) {
            } catch (Throwable th5) {
                th = th5;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15584r0 c15584r0 = C15584r0.f52782a;
        }
    }

    static {
        a aVar = a.Stopped;
        c cVar = new c(InterfaceC4046D.a.f13735a);
        C7858c c7858c = C4087Y.f13770a;
        f52784c = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()).plus(cVar));
        f52785d = Runtime.getRuntime().maxMemory() / ((long) 1048576);
    }

    /* JADX INFO: renamed from: a */
    public static final Pair<Long, Long> m19469a(String str) {
        C4101g.m6221c(f52784c, null, null, new b(str, null), 3);
        return new Pair<>(Long.valueOf(f52786e), Long.valueOf(f52785d));
    }
}
