package p224kb;

import Mh.a;
import Nj.G;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p400tb.b;
import p400tb.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeWebViewRequest$1$job$1", f = "StoreApiRxBridge.kt", l = {121}, m = "invokeSuspend")
public final class J extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f62691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0120a f62692d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(String str, HashMap map, a.C0120a c0120a, Continuation continuation) {
        super(2, continuation);
        this.f62690b = str;
        this.f62691c = map;
        this.f62692d = c0120a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a.C0120a c0120a = this.f62692d;
        return new J(this.f62690b, this.f62691c, c0120a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((J) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Request.Method method;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f62689a;
        a.C0120a c0120a = this.f62692d;
        try {
            if (i10 == 0) {
                r.b(obj);
                String upperCase = "HEAD".toUpperCase(Locale.ROOT);
                l.f(upperCase, "toUpperCase(...)");
                switch (upperCase.hashCode()) {
                    case -531492226:
                        method = !upperCase.equals("OPTIONS") ? Request.Method.GET : Request.Method.Options;
                        break;
                    case 79599:
                        if (upperCase.equals("PUT")) {
                            method = Request.Method.Put;
                        }
                        break;
                    case 2213344:
                        if (upperCase.equals("HEAD")) {
                            method = Request.Method.Head;
                        }
                        break;
                    case 2461856:
                        if (upperCase.equals("POST")) {
                            method = Request.Method.POST;
                        }
                        break;
                    case 75900968:
                        if (upperCase.equals("PATCH")) {
                            method = Request.Method.Patch;
                        }
                        break;
                    case 2012838315:
                        if (upperCase.equals("DELETE")) {
                            method = Request.Method.Delete;
                        }
                        break;
                    default:
                        break;
                }
                c.a aVar2 = new c.a();
                aVar2.e(method);
                aVar2.f(this.f62690b);
                aVar2.f76198j.followRedirects(false);
                aVar2.d(this.f62691c);
                b bVarA = aVar2.a();
                this.f62689a = 1;
                obj = c.a(bVarA, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            c0120a.a((f) obj);
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            c0120a.c(e10);
        }
        return Unit.f62964a;
    }
}
