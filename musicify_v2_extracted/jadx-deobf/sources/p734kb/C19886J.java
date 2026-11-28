package p734kb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.Request;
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
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: kb.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeWebViewRequest$1$job$1", m24904f = "StoreApiRxBridge.kt", m24905l = {121}, m24906m = "invokeSuspend")
public final class C19886J extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f64305b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ HashMap f64306c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3747a.a f64307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19886J(String str, HashMap map, C3747a.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f64305b = str;
        this.f64306c = map;
        this.f64307d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3747a.a aVar = this.f64307d;
        return new C19886J(this.f64305b, this.f64306c, aVar, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19886J) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Request.Method method;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64304a;
        C3747a.a aVar = this.f64307d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String upperCase = "HEAD".toUpperCase(Locale.ROOT);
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
                AbstractC23310c.a aVar2 = new AbstractC23310c.a();
                aVar2.m29622e(method);
                aVar2.m29623f(this.f64305b);
                aVar2.f77943j.followRedirects(false);
                aVar2.m29621d(this.f64306c);
                C23309b c23309bM29618a = aVar2.m29618a();
                this.f64304a = 1;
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
            aVar.m5758a((C23313f) obj);
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            aVar.m5760c(e10);
        }
        return Unit.f64582a;
    }
}
