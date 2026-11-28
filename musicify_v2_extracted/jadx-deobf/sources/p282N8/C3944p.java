package p282N8;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p270Mh.C3747a;
import p292Nj.InterfaceC4052G;
import p455Vh.C7220a;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: N8.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.figarometrics.MetricsRxBridge$executeMetricsPost$1$1", m24904f = "MetricsRxBridge.kt", m24905l = {52}, m24906m = "invokeSuspend")
public final class C3944p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13476b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f13477c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f13478d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ HashSet f13479e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3747a.a f13480f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3944p(String str, String str2, boolean z10, HashSet hashSet, C3747a.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f13476b = str;
        this.f13477c = str2;
        this.f13478d = z10;
        this.f13479e = hashSet;
        this.f13480f = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3944p(this.f13476b, this.f13477c, this.f13478d, this.f13479e, this.f13480f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3944p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        HashSet hashSet = this.f13479e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13475a;
        C3747a.a aVar = this.f13480f;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC23310c.a aVar2 = new AbstractC23310c.a();
                aVar2.m29623f(this.f13476b);
                aVar2.m29622e(Request.Method.POST);
                byte[] bytes = this.f13477c.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar2.m29619b(bytes);
                aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                if (this.f13478d) {
                    aVar2.f77943j.includeDefaultCookies(false);
                }
                if (!hashSet.isEmpty()) {
                    aVar2.f77942i = hashSet;
                }
                C23309b c23309bM29618a = aVar2.m29618a();
                this.f13475a = 1;
                obj = AbstractC23310c.m29616a(c23309bM29618a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C23313f c23313f = (C23313f) obj;
            if (!aVar.mo318e()) {
                aVar.m5758a(c23313f.f77956b);
            }
        } catch (Exception e10) {
            if (!aVar.mo318e() && !aVar.m5760c(e10)) {
                C7220a.m9702a(e10);
            }
        }
        return Unit.f64582a;
    }
}
