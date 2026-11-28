package p929w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w9.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1592, 1593, 1609, 1618, 1644, 1652}, m24906m = "getArtistDefaultPlayableContent")
public final class C24415G extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f82547a;

    /* JADX INFO: renamed from: b */
    public ErrorResponseFactory f82548b;

    /* JADX INFO: renamed from: c */
    public C24477a2 f82549c;

    /* JADX INFO: renamed from: d */
    public Object f82550d;

    /* JADX INFO: renamed from: e */
    public Exception f82551e;

    /* JADX INFO: renamed from: f */
    public int f82552f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f82553g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24445Q f82554h;

    /* JADX INFO: renamed from: j */
    public int f82555j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24415G(C24445Q c24445q, Continuation<? super C24415G> continuation) {
        super(continuation);
        this.f82554h = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82553g = obj;
        this.f82555j |= Integer.MIN_VALUE;
        return this.f82554h.mo30610g(null, this);
    }
}
