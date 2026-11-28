package p182Ib;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Ib.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.radio.RadioStreamPeekRequestKt$peekRadioStream$2", m24904f = "RadioStreamPeekRequest.kt", m24905l = {43}, m24906m = "invokeSuspend")
public final class C2355e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super StreamPeekResult>, Object> {

    /* JADX INFO: renamed from: a */
    public StreamPeekResult.Companion f7663a;

    /* JADX INFO: renamed from: b */
    public int f7664b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f7665c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f7666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2355e(String str, int i10, Continuation<? super C2355e> continuation) {
        super(2, continuation);
        this.f7665c = str;
        this.f7666d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2355e(this.f7665c, this.f7666d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super StreamPeekResult> continuation) {
        return ((C2355e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        StreamPeekResult.Companion companion;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7664b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            StreamPeekResult.Companion companion2 = StreamPeekResult.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(this.f7665c);
            aVar.m29622e(Request.Method.GET);
            aVar.f77935b = false;
            aVar.f77936c = false;
            aVar.f77937d = false;
            Request.Builder builder = aVar.f77943j;
            builder.includeDefaultCookies(false);
            builder.streamMode();
            builder.setReadTimeout(5000);
            C23309b c23309bM29618a = aVar.m29618a();
            this.f7663a = companion2;
            this.f7664b = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, this);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f7663a;
            C8541r.m11034b(obj);
        }
        StreamPeekResult streamPeekResult = companion.toStreamPeekResult((C23313f) obj, this.f7666d);
        streamPeekResult.getBody().getClass();
        streamPeekResult.getContentType();
        return streamPeekResult;
    }
}
