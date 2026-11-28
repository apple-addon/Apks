package p897uc;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mc.C20618O;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetLayoutKt$loadHeaderArtwork$1$1", m24904f = "RecentlyPlayedWidgetLayout.kt", m24905l = {C13449BR.displayTextTitle, 127}, m24906m = "invokeSuspend")
public final class C23449F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25623t0 f78312a;

    /* JADX INFO: renamed from: b */
    public int f78313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78314c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f78315d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f78316e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f78317f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f78318g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0<Bitmap> f78319h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23449F(String str, Context context, float f10, float f11, int i10, InterfaceC25623t0<Bitmap> interfaceC25623t0, Continuation<? super C23449F> continuation) {
        super(2, continuation);
        this.f78314c = str;
        this.f78315d = context;
        this.f78316e = f10;
        this.f78317f = f11;
        this.f78318g = i10;
        this.f78319h = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23449F(this.f78314c, this.f78315d, this.f78316e, this.f78317f, this.f78318g, this.f78319h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23449F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r12 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r12 == r0) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C23449F c23449f;
        Bitmap bitmap;
        InterfaceC25623t0<Bitmap> interfaceC25623t0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f78313b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
                c23449f = this;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC25623t0 = this.f78312a;
                C8541r.m11034b(obj);
            }
            bitmap = (Bitmap) obj;
            interfaceC25623t0.setValue(bitmap);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        String str = this.f78314c;
        if (str == null || str.length() == 0) {
            c23449f = this;
            bitmap = null;
            interfaceC25623t0 = c23449f.f78319h;
            if (bitmap == null) {
                C20618O c20618o = C20618O.f66915a;
                c23449f.f78312a = interfaceC25623t0;
                c23449f.f78313b = 2;
                obj = c20618o.m27188o(c23449f.f78315d, c23449f.f78316e, c23449f.f78318g, c23449f.f78317f, true, c23449f);
            }
            interfaceC25623t0.setValue(bitmap);
            return Unit.f64582a;
        }
        C20618O c20618o2 = C20618O.f66915a;
        this.f78313b = 1;
        obj = c20618o2.m27187m(this.f78315d, this.f78316e, this.f78314c, this.f78317f, true, this);
        c23449f = this;
        return enumC18475a;
        bitmap = (Bitmap) obj;
        interfaceC25623t0 = c23449f.f78319h;
        if (bitmap == null) {
            C20618O c20618o3 = C20618O.f66915a;
            c23449f.f78312a = interfaceC25623t0;
            c23449f.f78313b = 2;
            obj = c20618o3.m27188o(c23449f.f78315d, c23449f.f78316e, c23449f.f78318g, c23449f.f78317f, true, c23449f);
        }
        interfaceC25623t0.setValue(bitmap);
        return Unit.f64582a;
    }
}
