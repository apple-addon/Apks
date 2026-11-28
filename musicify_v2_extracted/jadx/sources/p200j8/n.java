package p200j8;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchArtistConcertRoom$1", f = "ConcertRemoteDataSource.kt", l = {83, 87, 87}, m = "invokeSuspend")
public final class n extends i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, String str2, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f60323c = str;
        this.f60324d = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(this.f60323c, this.f60324d, continuation);
        nVar.f60322b = obj;
        return nVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((n) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r2.emit(null, r18) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (r2.emit(r5, r18) == r1) goto L25;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p200j8.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
