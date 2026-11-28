package p042bi;

import Fj.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
public final class M extends h implements p<k<? super List<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f36227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f36228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f36231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f36232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Iterator<Object> f36234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(int i10, int i11, Iterator it, Continuation continuation) {
        super(2, continuation);
        this.f36232f = i10;
        this.f36233g = i11;
        this.f36234h = it;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M m10 = new M(this.f36232f, this.f36233g, this.f36234h, continuation);
        m10.f36231e = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(k<? super List<Object>> kVar, Continuation<? super Unit> continuation) {
        return ((M) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009d -> B:16:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ed -> B:57:0x0117). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x012b -> B:61:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0151 -> B:70:0x0154). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p042bi.M.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
