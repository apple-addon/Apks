package Pj;

import Nj.InterfaceC1705j;
import Uj.y;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m<Object> f15523a = new m<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15524b = Bh.b.i(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15525c = Bh.b.i(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f15526d = new y("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f15527e = new y("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f15528f = new y("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f15529g = new y("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f15530h = new y("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f15531i = new y("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f15532j = new y("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y f15533k = new y("INTERRUPTED_RCV");
    public static final y l = new y("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final y f15534m = new y("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f15535n = new y("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final y f15536o = new y("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final y f15537p = new y("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f15538q = new y("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final y f15539r = new y("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y f15540s = new y("NO_CLOSE_CAUSE");

    public static final <T> boolean a(InterfaceC1705j<? super T> interfaceC1705j, T t9, p308oi.q<? super Throwable, ? super T, ? super p108ei.e, Unit> qVar) {
        y yVarF = interfaceC1705j.f(t9, qVar);
        if (yVarF == null) {
            return false;
        }
        interfaceC1705j.N(yVarF);
        return true;
    }
}
