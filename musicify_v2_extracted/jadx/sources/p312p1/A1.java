package p312p1;

import Pj.c;
import Pj.j;
import Qj.InterfaceC1833h;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", l = {115, 122}, m = "invokeSuspend", v = 1)
public final class A1 extends i implements p<InterfaceC1833h<? super Float>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f67767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f67768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f67770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f67771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B1 f67772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f67773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f67774h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(ContentResolver contentResolver, Uri uri, B1 b10, c cVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f67770d = contentResolver;
        this.f67771e = uri;
        this.f67772f = b10;
        this.f67773g = cVar;
        this.f67774h = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c cVar = this.f67773g;
        A1 a10 = new A1(this.f67770d, this.f67771e, this.f67772f, cVar, this.f67774h, continuation);
        a10.f67769c = obj;
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super Float> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((A1) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.emit(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f67768b
            p1.B1 r2 = r10.f67772f
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.f67770d
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            Pj.j r1 = r10.f67767a
            java.lang.Object r6 = r10.f67769c
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r10 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            Pj.j r1 = r10.f67767a
            java.lang.Object r6 = r10.f67769c
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f67769c
            Qj.h r11 = (Qj.InterfaceC1833h) r11
            android.net.Uri r1 = r10.f67771e
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            Pj.c r1 = r10.f67773g     // Catch: java.lang.Throwable -> L1c
            Pj.c$a r6 = new Pj.c$a     // Catch: java.lang.Throwable -> L1c
            r6.<init>()     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f67769c = r11     // Catch: java.lang.Throwable -> L1c
            r10.f67767a = r6     // Catch: java.lang.Throwable -> L1c
            r10.f67768b = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.a(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            goto L7f
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.next()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f67774h     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f67769c = r6     // Catch: java.lang.Throwable -> L1c
            r10.f67767a = r1     // Catch: java.lang.Throwable -> L1c
            r10.f67768b = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
        L7f:
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L86:
            r5.unregisterContentObserver(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p312p1.A1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
