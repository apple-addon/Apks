package p808p1;

import ai.C8541r;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.C4677c;
import p334Pj.InterfaceC4684j;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", m24904f = "WindowRecomposer.android.kt", m24905l = {115, 122}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21376A1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Float>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4684j f69451a;

    /* JADX INFO: renamed from: b */
    public int f69452b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69453c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ContentResolver f69454d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Uri f69455e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C21379B1 f69456f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C4677c f69457g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Context f69458h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21376A1(ContentResolver contentResolver, Uri uri, C21379B1 c21379b1, C4677c c4677c, Context context, Continuation continuation) {
        super(2, continuation);
        this.f69454d = contentResolver;
        this.f69455e = uri;
        this.f69456f = c21379b1;
        this.f69457g = c4677c;
        this.f69458h = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4677c c4677c = this.f69457g;
        C21376A1 c21376a1 = new C21376A1(this.f69454d, this.f69455e, this.f69456f, c4677c, this.f69458h, continuation);
        c21376a1.f69453c = obj;
        return c21376a1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super Float> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C21376A1) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.emit(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        InterfaceC4684j aVar;
        InterfaceC4866h interfaceC4866h2;
        InterfaceC4684j interfaceC4684j;
        Object objMo6969a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69452b;
        C21379B1 c21379b1 = this.f69456f;
        ContentResolver contentResolver = this.f69454d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4866h = (InterfaceC4866h) this.f69453c;
                contentResolver.registerContentObserver(this.f69455e, false, c21379b1);
                aVar = new C4677c.a();
                this.f69453c = interfaceC4866h;
                this.f69451a = aVar;
                this.f69452b = 1;
                objMo6969a = aVar.mo6969a(this);
                if (objMo6969a == enumC18475a) {
                    InterfaceC4684j interfaceC4684j2 = aVar;
                    interfaceC4866h2 = interfaceC4866h;
                    obj = objMo6969a;
                    interfaceC4684j = interfaceC4684j2;
                    if (!((Boolean) obj).booleanValue()) {
                        contentResolver.unregisterContentObserver(c21379b1);
                        return Unit.f64582a;
                    }
                    interfaceC4684j.next();
                    Float f10 = new Float(Settings.Global.getFloat(this.f69458h.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f69453c = interfaceC4866h2;
                    this.f69451a = interfaceC4684j;
                    this.f69452b = 2;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4684j = this.f69451a;
                interfaceC4866h2 = (InterfaceC4866h) this.f69453c;
                C8541r.m11034b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c21379b1);
                    return Unit.f64582a;
                }
                interfaceC4684j.next();
                Float f11 = new Float(Settings.Global.getFloat(this.f69458h.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f69453c = interfaceC4866h2;
                this.f69451a = interfaceC4684j;
                this.f69452b = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4684j = this.f69451a;
                interfaceC4866h2 = (InterfaceC4866h) this.f69453c;
                C8541r.m11034b(obj);
            }
            interfaceC4866h = interfaceC4866h2;
            aVar = interfaceC4684j;
            this.f69453c = interfaceC4866h;
            this.f69451a = aVar;
            this.f69452b = 1;
            objMo6969a = aVar.mo6969a(this);
            if (objMo6969a == enumC18475a) {
                InterfaceC4684j interfaceC4684j3 = aVar;
                interfaceC4866h2 = interfaceC4866h;
                obj = objMo6969a;
                interfaceC4684j = interfaceC4684j3;
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c21379b1);
                    return Unit.f64582a;
                }
                interfaceC4684j.next();
                Float f12 = new Float(Settings.Global.getFloat(this.f69458h.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f69453c = interfaceC4866h2;
                this.f69451a = interfaceC4684j;
                this.f69452b = 2;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            contentResolver.unregisterContentObserver(c21379b1);
            throw th2;
        }
    }
}
