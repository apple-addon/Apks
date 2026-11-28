package bi;

import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: bi.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m24904f = "SlidingWindow.kt", m24905l = {34, 40, 49, 55, 58}, m24906m = "invokeSuspend")
public final class C10061M extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super List<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f36788a;

    /* JADX INFO: renamed from: b */
    public Iterator f36789b;

    /* JADX INFO: renamed from: c */
    public int f36790c;

    /* JADX INFO: renamed from: d */
    public int f36791d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f36792e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f36793f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f36794g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Iterator<Object> f36795h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10061M(int i10, int i11, Iterator it, Continuation continuation) {
        super(2, continuation);
        this.f36793f = i10;
        this.f36794g = i11;
        this.f36795h = it;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C10061M c10061m = new C10061M(this.f36793f, this.f36794g, this.f36795h, continuation);
        c10061m.f36792e = obj;
        return c10061m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC1462k<? super List<Object>> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((C10061M) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bi.C10061M.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
