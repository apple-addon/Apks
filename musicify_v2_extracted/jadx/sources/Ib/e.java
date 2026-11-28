package Ib;

import Nj.G;
import com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.radio.RadioStreamPeekRequestKt$peekRadioStream$2", f = "RadioStreamPeekRequest.kt", l = {43}, m = "invokeSuspend")
public final class e extends i implements p<G, Continuation<? super StreamPeekResult>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StreamPeekResult.Companion f7583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, int i10, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f7585c = str;
        this.f7586d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f7585c, this.f7586d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super StreamPeekResult> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        StreamPeekResult.Companion companion;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7584b;
        if (i10 == 0) {
            r.b(obj);
            StreamPeekResult.Companion companion2 = StreamPeekResult.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f(this.f7585c);
            aVar2.e(Request.Method.GET);
            aVar2.f76190b = false;
            aVar2.f76191c = false;
            aVar2.f76192d = false;
            Request.Builder builder = aVar2.f76198j;
            builder.includeDefaultCookies(false);
            builder.streamMode();
            builder.setReadTimeout(5000);
            p400tb.b bVarA = aVar2.a();
            this.f7583a = companion2;
            this.f7584b = 1;
            Object objA = p400tb.c.a(bVarA, this);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f7583a;
            r.b(obj);
        }
        StreamPeekResult streamPeekResult = companion.toStreamPeekResult((f) obj, this.f7586d);
        streamPeekResult.getBody().getClass();
        streamPeekResult.getContentType();
        return streamPeekResult;
    }
}
