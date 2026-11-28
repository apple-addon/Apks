package p734kb;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p270Mh.C3747a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import sb.C23150d;
import sb.InterfaceC23149c;

/* JADX INFO: renamed from: kb.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeRawRequest$1$job$1", m24904f = "StoreApiRxBridge.kt", m24905l = {66}, m24906m = "invokeSuspend")
public final class C19885I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64299a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f64300b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f64301c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ HashMap f64302d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3747a.a f64303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19885I(String str, String str2, HashMap map, C3747a.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f64300b = str;
        this.f64301c = str2;
        this.f64302d = map;
        this.f64303e = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19885I(this.f64300b, this.f64301c, this.f64302d, this.f64303e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19885I) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Request.Method method;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64299a;
        C3747a.a aVar = this.f64303e;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String upperCase = this.f64300b.toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase, "toUpperCase(...)");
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
                Uri uri = Uri.parse(this.f64301c);
                C19981l.m26524f(uri, "parse(...)");
                Request.Builder method2 = builder.setUri(uri).setMethod(method);
                HashMap map = this.f64302d;
                if (map != null) {
                    method2.addHeaders(map);
                }
                C23150d.b bVar = C23150d.f77308a;
                InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
                Request requestBuild = method2.build();
                this.f64299a = 1;
                obj = interfaceC23149cM29470a.mo29469a(requestBuild, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            aVar.m5758a((Response) obj);
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            aVar.m5760c(e10);
        }
        return Unit.f64582a;
    }
}
