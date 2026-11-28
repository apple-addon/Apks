package p952xb;

import ai.C8541r;
import com.apple.android.music.commerce.fragments.C11327J;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.engine.ProcessExternalResponseApiKt$processExternalResponse$1", m24904f = "ProcessExternalResponseApi.kt", m24905l = {50}, m24906m = "invokeSuspend")
public final class C25082b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public ArrayList f85588a;

    /* JADX INFO: renamed from: b */
    public int f85589b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f85590c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f85591d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11327J f85592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25082b(Map map, String str, C11327J c11327j, Continuation continuation) {
        super(2, continuation);
        this.f85590c = map;
        this.f85591d = str;
        this.f85592e = c11327j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25082b(this.f85590c, this.f85591d, this.f85592e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25082b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85589b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Response response = new Response();
            response.getHeaders().putAll((Map<String, ? extends Collection<? extends Object>>) this.f85590c);
            byte[] bytes = this.f85591d.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            response.setBody(bytes);
            C25081a c25081a = new C25081a(new Request.Builder().build(), new Response(), 0, null, this.f85592e);
            ArrayList arrayListM31182a = C25088h.m31182a(C25088h.f85603a, response);
            C25087g c25087g = new C25087g();
            this.f85588a = arrayListM31182a;
            this.f85589b = 1;
            Enum enumM31181a = c25087g.m31181a(arrayListM31182a, c25081a, this);
            if (enumM31181a == enumC18475a) {
                return enumC18475a;
            }
            obj = enumM31181a;
            arrayList = arrayListM31182a;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = this.f85588a;
            C8541r.m11034b(obj);
        }
        arrayList.size();
        Objects.toString((InterfaceC25084d.a) obj);
        return Unit.f64582a;
    }
}
