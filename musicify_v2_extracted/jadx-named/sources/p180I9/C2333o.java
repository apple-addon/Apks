package p180I9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p190Ij.C2430b;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p334Pj.InterfaceC4684j;
import p334Pj.InterfaceC4696v;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthemChannel$1$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1745, C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
public final class C2333o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4696v f7581a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4684j f7582b;

    /* JADX INFO: renamed from: c */
    public int f7583c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4677c f7584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2333o(C4677c c4677c, Continuation continuation) {
        super(2, continuation);
        this.f7584d = c4677c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2333o(this.f7584d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2333o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:18:0x0031, B:22:0x0041, B:24:0x0049, B:27:0x005c, B:14:0x0023, B:17:0x002c), top: B:34:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:18:0x0031, B:22:0x0041, B:24:0x0049, B:27:0x005c, B:14:0x0023, B:17:0x002c), top: B:34:0x0006 }] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r7.mo6130L(r6) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0059 -> B:8:0x0013). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4684j aVar;
        InterfaceC4696v interfaceC4696v;
        InterfaceC4684j interfaceC4684j;
        InterfaceC4696v interfaceC4696v2;
        Object objMo6969a;
        InterfaceC4696v interfaceC4696v3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7583c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4677c c4677c = this.f7584d;
                aVar = new C4677c.a();
                interfaceC4696v2 = c4677c;
                this.f7581a = interfaceC4696v2;
                this.f7582b = aVar;
                this.f7583c = 1;
                objMo6969a = aVar.mo6969a(this);
                if (objMo6969a == enumC18475a) {
                    interfaceC4684j = aVar;
                    obj = objMo6969a;
                    interfaceC4696v = interfaceC4696v2;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f64582a;
                        interfaceC4696v.mo6949a(null);
                        return Unit.f64582a;
                    }
                    InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC4684j.next();
                    this.f7581a = interfaceC4696v;
                    this.f7582b = interfaceC4684j;
                    this.f7583c = 2;
                    interfaceC4696v3 = interfaceC4696v;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4684j = this.f7582b;
                InterfaceC4696v interfaceC4696v4 = this.f7581a;
                C8541r.m11034b(obj);
                interfaceC4696v = interfaceC4696v4;
                if (!((Boolean) obj).booleanValue()) {
                    Unit unit2 = Unit.f64582a;
                    interfaceC4696v.mo6949a(null);
                    return Unit.f64582a;
                }
                InterfaceC4124r0 interfaceC4124r1 = (InterfaceC4124r0) interfaceC4684j.next();
                this.f7581a = interfaceC4696v;
                this.f7582b = interfaceC4684j;
                this.f7583c = 2;
                interfaceC4696v3 = interfaceC4696v;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4684j = this.f7582b;
                InterfaceC4696v interfaceC4696v5 = this.f7581a;
                C8541r.m11034b(obj);
                interfaceC4696v3 = interfaceC4696v5;
            }
            aVar = interfaceC4684j;
            interfaceC4696v2 = interfaceC4696v3;
            this.f7581a = interfaceC4696v2;
            this.f7582b = aVar;
            this.f7583c = 1;
            objMo6969a = aVar.mo6969a(this);
            if (objMo6969a == enumC18475a) {
                interfaceC4684j = aVar;
                obj = objMo6969a;
                interfaceC4696v = interfaceC4696v2;
                if (!((Boolean) obj).booleanValue()) {
                    Unit unit3 = Unit.f64582a;
                    interfaceC4696v.mo6949a(null);
                    return Unit.f64582a;
                }
                InterfaceC4124r0 interfaceC4124r2 = (InterfaceC4124r0) interfaceC4684j.next();
                this.f7581a = interfaceC4696v;
                this.f7582b = interfaceC4684j;
                this.f7583c = 2;
                interfaceC4696v3 = interfaceC4696v;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C2430b.m3829c(interfaceC4696v, th2);
                throw th3;
            }
        }
    }
}
