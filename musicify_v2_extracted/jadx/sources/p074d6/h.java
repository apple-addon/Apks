package p074d6;

import Nj.G;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p178i6.g;
import p178i6.k;
import p238l6.c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", l = {BR.isPointerOnTop}, m = "invokeSuspend")
public final class h extends i implements p<G, Continuation<? super a.C0659a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f56640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f56641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f56645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f56646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a.C0659a f56647h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f56648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List<c> f56649k;
    public final /* synthetic */ X5.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ g f56650x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(a aVar, a.C0659a c0659a, k kVar, List<? extends c> list, X5.c cVar, g gVar, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f56646g = aVar;
        this.f56647h = c0659a;
        this.f56648j = kVar;
        this.f56649k = list;
        this.l = cVar;
        this.f56650x = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.f56646g, this.f56647h, this.f56648j, this.f56649k, this.l, this.f56650x, continuation);
        hVar.f56645f = obj;
        return hVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super a.C0659a> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00e1 -> B:26:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p074d6.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
