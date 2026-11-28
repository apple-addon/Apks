package p597d6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p483X5.InterfaceC7664c;
import p688i6.C19102g;
import p688i6.C19106k;
import p746l6.InterfaceC20130c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: d6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor$transform$3", m24904f = "EngineInterceptor.kt", m24905l = {C13449BR.isPointerOnTop}, m24906m = "invokeSuspend")
public final class C18059h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C18052a.a>, Object> {

    /* JADX INFO: renamed from: a */
    public List f58143a;

    /* JADX INFO: renamed from: b */
    public C19106k f58144b;

    /* JADX INFO: renamed from: c */
    public int f58145c;

    /* JADX INFO: renamed from: d */
    public int f58146d;

    /* JADX INFO: renamed from: e */
    public int f58147e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f58148f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C18052a f58149g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C18052a.a f58150h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C19106k f58151j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List<InterfaceC20130c> f58152k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC7664c f58153l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C19102g f58154x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C18059h(C18052a c18052a, C18052a.a aVar, C19106k c19106k, List<? extends InterfaceC20130c> list, InterfaceC7664c interfaceC7664c, C19102g c19102g, Continuation<? super C18059h> continuation) {
        super(2, continuation);
        this.f58149g = c18052a;
        this.f58150h = aVar;
        this.f58151j = c19106k;
        this.f58152k = list;
        this.f58153l = interfaceC7664c;
        this.f58154x = c19102g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C18059h c18059h = new C18059h(this.f58149g, this.f58150h, this.f58151j, this.f58152k, this.f58153l, this.f58154x, continuation);
        c18059h.f58148f = obj;
        return c18059h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C18052a.a> continuation) {
        return ((C18059h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p597d6.C18059h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
