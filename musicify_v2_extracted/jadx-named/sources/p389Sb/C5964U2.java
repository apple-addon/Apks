package p389Sb;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.apple.android.music.common.coil.C11828f;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p438V0.C6992g;
import p483X5.InterfaceC7668g;
import p523Z5.EnumC8219f;
import p688i6.C19102g;
import p688i6.C19110o;
import p787o2.C21041b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.U2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.SharedArtworkKt$rememberSharedArtwork$1$1", m24904f = "SharedArtwork.kt", m24905l = {111}, m24906m = "invokeSuspend")
public final class C5964U2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f20102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f20103b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f20104c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f20105d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f20106e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f20107f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f20108g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f20109h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25623t0<InterfaceC5943R2> f20110j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5964U2(Context context, String str, float f10, String str2, String str3, int i10, int i11, InterfaceC25623t0<InterfaceC5943R2> interfaceC25623t0, Continuation<? super C5964U2> continuation) {
        super(2, continuation);
        this.f20103b = context;
        this.f20104c = str;
        this.f20105d = f10;
        this.f20106e = str2;
        this.f20107f = str3;
        this.f20108g = i10;
        this.f20109h = i11;
        this.f20110j = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5964U2(this.f20103b, this.f20104c, this.f20105d, this.f20106e, this.f20107f, this.f20108g, this.f20109h, this.f20110j, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5964U2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC5943R2 bVar;
        Drawable drawable;
        Bitmap bitmapM27806b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f20102a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19102g.a aVarM8329b = C5858F0.m8329b(this.f20103b, this.f20104c, this.f20105d, this.f20106e, this.f20107f, null);
            aVarM8329b.m25314e(this.f20108g, this.f20109h);
            C19102g c19102gM25311a = aVarM8329b.m25311a();
            InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
            this.f20102a = 1;
            obj = interfaceC7668gM16014a.mo10205b(c19102gM25311a, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C6992g c6992g = null;
        C19110o c19110o = obj instanceof C19110o ? (C19110o) obj : null;
        if (c19110o != null && (drawable = c19110o.f61225a) != null && (bitmapM27806b = C21041b.m27806b(drawable, 0, 0, 7)) != null) {
            c6992g = new C6992g(bitmapM27806b);
        }
        if (c19110o == null || c6992g == null) {
            bVar = InterfaceC5943R2.c.f20001a;
        } else {
            bVar = new InterfaceC5943R2.b(c6992g, c19110o.f61227c == EnumC8219f.MEMORY_CACHE);
        }
        this.f20110j.setValue(bVar);
        return Unit.f64582a;
    }
}
