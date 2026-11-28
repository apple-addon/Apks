package p263mc;

import Gj.A;
import Nj.G;
import Qj.y0;
import V4.b;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.utils.f1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.WidgetHelper$refreshPlaybackInfo$1", f = "WidgetHelper.kt", l = {566}, m = "invokeSuspend")
public final class S extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.d f65329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f65330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(O.d dVar, Context context, Continuation<? super S> continuation) {
        super(2, continuation);
        this.f65329b = dVar;
        this.f65330c = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S(this.f65329b, this.f65330c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((S) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Handler handler;
        Bitmap bitmapCreateScaledBitmap;
        int pixel;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f65328a;
        O.d dVar = this.f65329b;
        Context context = this.f65330c;
        if (i10 == 0) {
            r.b(obj);
            String str = dVar.f65288e;
            if (str != null && !A.Q(str)) {
                O o10 = O.f65263a;
                float f10 = O.f65267e;
                String str2 = dVar.f65288e;
                this.f65328a = 1;
                obj = O.n(o10, context, f10, str2, 0.0f, this, 24);
                if (obj == aVar) {
                    return aVar;
                }
            }
            y0 y0Var = O.f65272j;
            y0Var.getClass();
            y0Var.j(null, dVar);
            O o11 = O.f65263a;
            z10 = dVar.f65292i;
            o11.getClass();
            handler = O.f65277p;
            if (z10) {
                y0 y0Var2 = O.l;
                Boolean bool = Boolean.TRUE;
                y0Var2.getClass();
                y0Var2.j(null, bool);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } else if (handler != null) {
                handler.postDelayed(new N(), 480000L);
            }
            O.l();
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        Bitmap bitmap = (Bitmap) obj;
        dVar.f65290g = bitmap;
        if (bitmap != null) {
            int iB = (int) f1.b(650.0f, context);
            Bitmap bitmapB = LyricsBackgroundLayerView.b(bitmap, iB, iB, 0L, context);
            int iB2 = (int) f1.b(90.0f, context);
            l.d(bitmapB);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapB, iB2, iB2, true);
            bitmapB.recycle();
        } else {
            bitmapCreateScaledBitmap = null;
        }
        if (bitmapCreateScaledBitmap != null) {
            b.d dVar2 = new b.C0244b(bitmapCreateScaledBitmap).a().f23474d;
            pixel = dVar2 != null ? dVar2.f23484d : -1;
            if (pixel == -1) {
                int height = bitmapCreateScaledBitmap.getHeight() / 2;
                pixel = bitmapCreateScaledBitmap.getPixel(height, height);
            }
        } else {
            pixel = -12303292;
        }
        dVar.f65289f = pixel;
        dVar.f65291h = bitmapCreateScaledBitmap;
        y0 y0Var3 = O.f65272j;
        y0Var3.getClass();
        y0Var3.j(null, dVar);
        O o12 = O.f65263a;
        z10 = dVar.f65292i;
        o12.getClass();
        handler = O.f65277p;
        if (z10) {
            y0 y0Var4 = O.l;
            Boolean bool2 = Boolean.TRUE;
            y0Var4.getClass();
            y0Var4.j(null, bool2);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } else if (handler != null) {
            handler.postDelayed(new N(), 480000L);
        }
        O.l();
        return Unit.f62964a;
    }
}
