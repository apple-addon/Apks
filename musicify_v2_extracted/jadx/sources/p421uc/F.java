package p421uc;

import Nj.G;
import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetLayoutKt$loadHeaderArtwork$1$1", f = "RecentlyPlayedWidgetLayout.kt", l = {BR.displayTextTitle, 127}, m = "invokeSuspend")
public final class F extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC7000t0 f76563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f76566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f76567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f76568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f76569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Bitmap> f76570h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(String str, Context context, float f10, float f11, int i10, InterfaceC7000t0<Bitmap> interfaceC7000t0, Continuation<? super F> continuation) {
        super(2, continuation);
        this.f76565c = str;
        this.f76566d = context;
        this.f76567e = f10;
        this.f76568f = f11;
        this.f76569g = i10;
        this.f76570h = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F(this.f76565c, this.f76566d, this.f76567e, this.f76568f, this.f76569g, this.f76570h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((F) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r12 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r12 == r0) goto L24;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f76564b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            z0.t0 r11 = r11.f76563a
            p020ai.r.b(r12)
            goto L62
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            p020ai.r.b(r12)
            r9 = r11
            goto L44
        L1f:
            p020ai.r.b(r12)
            java.lang.String r12 = r11.f76565c
            if (r12 == 0) goto L2c
            int r12 = r12.length()
            if (r12 != 0) goto L2e
        L2c:
            r9 = r11
            goto L47
        L2e:
            mc.O r4 = p263mc.O.f65263a
            r11.f76564b = r3
            float r8 = r11.f76568f
            r9 = 1
            android.content.Context r5 = r11.f76566d
            float r6 = r11.f76567e
            java.lang.String r7 = r11.f76565c
            r10 = r11
            java.lang.Object r12 = r4.m(r5, r6, r7, r8, r9, r10)
            r9 = r10
            if (r12 != r0) goto L44
            goto L61
        L44:
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            goto L48
        L47:
            r12 = 0
        L48:
            z0.t0<android.graphics.Bitmap> r11 = r9.f76570h
            if (r12 != 0) goto L64
            mc.O r3 = p263mc.O.f65263a
            r9.f76563a = r11
            r9.f76564b = r2
            float r7 = r9.f76568f
            r8 = 1
            android.content.Context r4 = r9.f76566d
            float r5 = r9.f76567e
            int r6 = r9.f76569g
            java.lang.Object r12 = r3.o(r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L62
        L61:
            return r0
        L62:
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
        L64:
            r11.setValue(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p421uc.F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
