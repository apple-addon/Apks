package p117F8;

import ai.C8541r;
import com.apple.android.music.download.EnumC12368g;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p263Ma.C3677b;
import p292Nj.InterfaceC4052G;
import p712ja.C19383J;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$switchToInternalStorage$2", m24904f = "DownloadablesFactoryImpl.kt", m24905l = {548, 549}, m24906m = "invokeSuspend")
public final class C1350g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f4096a;

    public C1350g() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1350g(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1350g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (p712ja.C19383J.m25693i(r1, r4) == r0) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f4096a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C19383J c19383j = C19383J.f62054a;
        EnumC12368g enumC12368g = EnumC12368g.APPSPACE;
        this.f4096a = 1;
        c19383j.getClass();
        if (C19383J.m25694j(enumC12368g, this) != enumC18475a) {
        }
        return enumC18475a;
        C19383J c19383j2 = C19383J.f62054a;
        String string = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
        C19981l.m26524f(string, "toString(...)");
        this.f4096a = 2;
        c19383j2.getClass();
    }
}
