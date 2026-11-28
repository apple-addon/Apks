package p334Pj;

import kotlin.Unit;
import p039Bh.C0404b;
import p292Nj.InterfaceC4107j;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Pj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4681g {

    /* JADX INFO: renamed from: a */
    public static final C4687m<Object> f15715a = new C4687m<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f15716b = C0404b.m728i(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c */
    public static final int f15717c = C0404b.m728i(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d */
    public static final C6898y f15718d = new C6898y("BUFFERED");

    /* JADX INFO: renamed from: e */
    public static final C6898y f15719e = new C6898y("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    public static final C6898y f15720f = new C6898y("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    public static final C6898y f15721g = new C6898y("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    public static final C6898y f15722h = new C6898y("POISONED");

    /* JADX INFO: renamed from: i */
    public static final C6898y f15723i = new C6898y("DONE_RCV");

    /* JADX INFO: renamed from: j */
    public static final C6898y f15724j = new C6898y("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    public static final C6898y f15725k = new C6898y("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    public static final C6898y f15726l = new C6898y("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    public static final C6898y f15727m = new C6898y("SUSPEND");

    /* JADX INFO: renamed from: n */
    public static final C6898y f15728n = new C6898y("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    public static final C6898y f15729o = new C6898y("FAILED");

    /* JADX INFO: renamed from: p */
    public static final C6898y f15730p = new C6898y("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    public static final C6898y f15731q = new C6898y("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    public static final C6898y f15732r = new C6898y("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    public static final C6898y f15733s = new C6898y("NO_CLOSE_CAUSE");

    /* JADX INFO: renamed from: a */
    public static final <T> boolean m6970a(InterfaceC4107j<? super T> interfaceC4107j, T t9, InterfaceC21238q<? super Throwable, ? super T, ? super InterfaceC18310e, Unit> interfaceC21238q) {
        C6898y c6898yMo6229f = interfaceC4107j.mo6229f(t9, interfaceC21238q);
        if (c6898yMo6229f == null) {
            return false;
        }
        interfaceC4107j.mo6227N(c6898yMo6229f);
        return true;
    }
}
