package p224kb;

import Mh.a;
import Nj.G;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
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
import p382sb.c;
import p382sb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeRawRequest$1$job$1", f = "StoreApiRxBridge.kt", l = {66}, m = "invokeSuspend")
public final class I extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f62687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a.C0120a f62688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(String str, String str2, HashMap map, a.C0120a c0120a, Continuation continuation) {
        super(2, continuation);
        this.f62685b = str;
        this.f62686c = str2;
        this.f62687d = map;
        this.f62688e = c0120a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new I(this.f62685b, this.f62686c, this.f62687d, this.f62688e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((I) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Request.Method method;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f62684a;
        a.C0120a c0120a = this.f62688e;
        try {
            if (i10 == 0) {
                r.b(obj);
                String upperCase = this.f62685b.toUpperCase(Locale.ROOT);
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
                Request.Builder builder = new Request.Builder();
                Uri uri = Uri.parse(this.f62686c);
                l.f(uri, "parse(...)");
                Request.Builder method2 = builder.setUri(uri).setMethod(method);
                HashMap map = this.f62687d;
                if (map != null) {
                    method2.addHeaders(map);
                }
                d.b bVar = d.f75574a;
                c cVarA = d.a.a();
                Request requestBuild = method2.build();
                this.f62684a = 1;
                obj = cVarA.a(requestBuild, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            c0120a.a((Response) obj);
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            c0120a.c(e10);
        }
        return Unit.f62964a;
    }
}
