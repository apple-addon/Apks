package T4;

import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", l = {BR.isInitialized, 98}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.q<InterfaceC1833h<? super C2374y>, Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1833h f20864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H f20866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f20867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Zj.c f20868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20869g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Continuation continuation, androidx.paging.H h3, D d10) {
        super(3, continuation);
        this.f20866d = h3;
        this.f20867e = d10;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super C2374y> interfaceC1833h, Integer num, Continuation<? super Unit> continuation) {
        L l = new L(continuation, this.f20866d, this.f20867e);
        l.f20864b = interfaceC1833h;
        l.f20865c = num;
        return l.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (com.apple.android.music.library3.Q0.q(r8, r2, r11) == r3) goto L36;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
