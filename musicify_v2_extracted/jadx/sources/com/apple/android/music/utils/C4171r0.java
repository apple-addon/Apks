package com.apple.android.music.utils;

import Nj.C1699g;
import Uj.C2505d;
import android.os.Debug;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;

/* JADX INFO: renamed from: com.apple.android.music.utils.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4171r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4171r0 f51399a = new C4171r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f51400b = C4171r0.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2505d f51401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f51402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile long f51403e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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
    @p150gi.e(c = "com.apple.android.music.utils.MemoryLogger$logNow$1", f = "MemoryLogger.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f51404a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f51404a = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f51404a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Map<String, String> memoryStats;
            Debug.MemoryInfo memoryInfo;
            Integer numQ;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            C4171r0 c4171r0 = C4171r0.f51399a;
            String str = this.f51404a;
            c4171r0.getClass();
            Debug.MemoryInfo memoryInfo2 = null;
            try {
                Runtime runtime = Runtime.getRuntime();
                long j10 = 1048576;
                long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / j10;
                C4171r0.f51403e = jFreeMemory;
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
                            Gj.v.q(str2);
                        } catch (Exception unused) {
                            memoryInfo2 = memoryInfo3;
                            if (memoryInfo2 != null && (memoryStats = memoryInfo2.getMemoryStats()) != null) {
                            }
                            return Unit.f62964a;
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
                        Gj.v.q(str3);
                    }
                    String str4 = memoryStats2.get("summary.stack");
                    if (str4 != null) {
                        Gj.v.q(str4);
                    }
                    String str5 = memoryStats2.get("summary.private-other");
                    if (str5 != null) {
                        Gj.v.q(str5);
                    }
                    String str6 = memoryStats2.get("summary.system");
                    if (str6 != null) {
                        Gj.v.q(str6);
                    }
                    String str7 = memoryStats2.get("summary.total-swap");
                    if (str7 != null) {
                        Gj.v.q(str7);
                    }
                    String str8 = memoryStats2.get("summary.total-pss");
                    int iIntValue = ((str8 == null || (numQ = Gj.v.q(str8)) == null) ? 0 : numQ.intValue()) / 1024;
                    String str9 = C4171r0.f51400b;
                    long j11 = C4171r0.f51402d;
                    if (C5107c.g()) {
                        memoryInfo = memoryInfo3;
                        try {
                            R6.b.f(str9, "DEBUGHEAP_" + str + ": javaUsed=" + jFreeMemory + "MB, javaMax=" + j11 + "MB, nativeSize=" + nativeHeapSize + "MB, nativeAllocated=" + nativeHeapAllocatedSize + "MB, nativeFree=" + nativeHeapFreeSize + "MB, totalPSS=" + iIntValue + "MB (native=" + i10 + "MB, dalvik=" + i11 + "MB, other=" + i12 + "MB)", false);
                        } catch (Exception unused2) {
                            memoryInfo2 = memoryInfo;
                            if (memoryInfo2 != null) {
                            }
                            return Unit.f62964a;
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
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            C4171r0 c4171r0 = C4171r0.f51399a;
        }
    }

    static {
        a aVar = a.Stopped;
        c cVar = new c(Nj.D.a.f13561a);
        Xj.c cVar2 = Nj.Y.f13596a;
        f51401c = Nj.H.a(Xj.b.f26480b.plus(Gj.p.c()).plus(cVar));
        f51402d = Runtime.getRuntime().maxMemory() / ((long) 1048576);
    }

    public static final Pair<Long, Long> a(String str) {
        C1699g.c(f51401c, null, null, new b(str, null), 3);
        return new Pair<>(Long.valueOf(f51403e), Long.valueOf(f51402d));
    }
}
