package mc;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.utils.C15557f1;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p442V4.C7042b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: mc.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper$refreshPlaybackInfo$1", m24904f = "WidgetHelper.kt", m24905l = {566}, m24906m = "invokeSuspend")
public final class C20621S extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66982a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20618O.d f66983b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f66984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20621S(C20618O.d dVar, Context context, Continuation<? super C20621S> continuation) {
        super(2, continuation);
        this.f66983b = dVar;
        this.f66984c = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20621S(this.f66983b, this.f66984c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20621S) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Handler handler;
        Bitmap bitmapCreateScaledBitmap;
        int pixel;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66982a;
        C20618O.d dVar = this.f66983b;
        Context context = this.f66984c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            String str = dVar.f66941e;
            if (str != null && !C1708A.m2860Q(str)) {
                C20618O c20618o = C20618O.f66915a;
                float f10 = C20618O.f66919e;
                String str2 = dVar.f66941e;
                this.f66982a = 1;
                obj = C20618O.m27184n(c20618o, context, f10, str2, 0.0f, this, 24);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            }
            C4901y0 c4901y0 = C20618O.f66924j;
            c4901y0.getClass();
            c4901y0.m7131j(null, dVar);
            C20618O c20618o2 = C20618O.f66915a;
            z10 = dVar.f66945i;
            c20618o2.getClass();
            handler = C20618O.f66930p;
            if (z10) {
                C4901y0 c4901y1 = C20618O.f66926l;
                Boolean bool = Boolean.TRUE;
                c4901y1.getClass();
                c4901y1.m7131j(null, bool);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } else if (handler != null) {
                handler.postDelayed(new RunnableC20617N(), 480000L);
            }
            C20618O.m27183l();
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        Bitmap bitmap = (Bitmap) obj;
        dVar.f66943g = bitmap;
        if (bitmap != null) {
            int iM19398b = (int) C15557f1.m19398b(650.0f, context);
            Bitmap bitmapM17253b = LyricsBackgroundLayerView.m17253b(bitmap, iM19398b, iM19398b, 0L, context);
            int iM19398b2 = (int) C15557f1.m19398b(90.0f, context);
            C19981l.m26522d(bitmapM17253b);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM17253b, iM19398b2, iM19398b2, true);
            bitmapM17253b.recycle();
        } else {
            bitmapCreateScaledBitmap = null;
        }
        if (bitmapCreateScaledBitmap != null) {
            C7042b.d dVar2 = new C7042b.b(bitmapCreateScaledBitmap).m9549a().f23778d;
            pixel = dVar2 != null ? dVar2.f23788d : -1;
            if (pixel == -1) {
                int height = bitmapCreateScaledBitmap.getHeight() / 2;
                pixel = bitmapCreateScaledBitmap.getPixel(height, height);
            }
        } else {
            pixel = -12303292;
        }
        dVar.f66942f = pixel;
        dVar.f66944h = bitmapCreateScaledBitmap;
        C4901y0 c4901y2 = C20618O.f66924j;
        c4901y2.getClass();
        c4901y2.m7131j(null, dVar);
        C20618O c20618o3 = C20618O.f66915a;
        z10 = dVar.f66945i;
        c20618o3.getClass();
        handler = C20618O.f66930p;
        if (z10) {
            C4901y0 c4901y3 = C20618O.f66926l;
            Boolean bool2 = Boolean.TRUE;
            c4901y3.getClass();
            c4901y3.m7131j(null, bool2);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } else if (handler != null) {
            handler.postDelayed(new RunnableC20617N(), 480000L);
        }
        C20618O.m27183l();
        return Unit.f64582a;
    }
}
