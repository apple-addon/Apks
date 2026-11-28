package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getUnsubscribedUpsellMarketingItems$apiCall$1", f = "MediaApiImpl.kt", l = {1315, 1328, 1326, 1336, 1333}, m = "invokeSuspend")
public final class C6662y1 extends i implements l<Continuation<? super MediaApiEngagementResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f81826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P0 f81827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f81828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81832g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6662y1(Q q2, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f81831f = q2;
        this.f81832g = linkedHashMap;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6662y1(this.f81831f, this.f81832g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiEngagementResponse> continuation) {
        return ((C6662y1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
    
        if (r15 == r0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0167, code lost:
    
        if (r15 == r0) goto L65;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6662y1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
