package p597d6;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p483X5.C7675n;
import p483X5.InterfaceC7664c;
import p523Z5.EnumC8219f;
import p654g6.C18677c;
import p654g6.InterfaceC18676b;
import p688i6.C19102g;
import p688i6.C19106k;
import p688i6.C19110o;
import p775n6.C20758g;
import p775n6.ComponentCallbacks2C20763l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: d6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor$intercept$2", m24904f = "EngineInterceptor.kt", m24905l = {77}, m24906m = "invokeSuspend")
public final class C18058g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C19110o>, Object> {

    /* JADX INFO: renamed from: a */
    public int f58135a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18052a f58136b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19102g f58137c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f58138d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19106k f58139e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC7664c f58140f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC18676b.a f58141g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C18062k f58142h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18058g(C18052a c18052a, C19102g c19102g, Object obj, C19106k c19106k, InterfaceC7664c interfaceC7664c, InterfaceC18676b.a aVar, C18062k c18062k, Continuation continuation) {
        super(2, continuation);
        this.f58136b = c18052a;
        this.f58137c = c19102g;
        this.f58138d = obj;
        this.f58139e = c19106k;
        this.f58140f = interfaceC7664c;
        this.f58141g = aVar;
        this.f58142h = c18062k;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18058g(this.f58136b, this.f58137c, this.f58138d, this.f58139e, this.f58140f, this.f58141g, this.f58142h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C19110o> continuation) {
        return ((C18058g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C18058g c18058g;
        Unit unit;
        InterfaceC18676b interfaceC18676bM10209d;
        Bitmap bitmap;
        boolean z10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f58135a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C18052a c18052a = this.f58136b;
            C19102g c19102g = this.f58137c;
            Object obj2 = this.f58138d;
            C19106k c19106k = this.f58139e;
            InterfaceC7664c interfaceC7664c = this.f58140f;
            this.f58135a = 1;
            c18058g = this;
            obj = C18052a.m24067c(c18052a, c19102g, obj2, c19106k, interfaceC7664c, c18058g);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c18058g = this;
        }
        C18052a.a aVar = (C18052a.a) obj;
        ComponentCallbacks2C20763l componentCallbacks2C20763l = c18058g.f58136b.f58080b;
        synchronized (componentCallbacks2C20763l) {
            try {
                C7675n c7675n = componentCallbacks2C20763l.f67412a.get();
                if (c7675n != null) {
                    if (componentCallbacks2C20763l.f67413b == null) {
                        Context context = c7675n.f26183a;
                        componentCallbacks2C20763l.f67413b = context;
                        context.registerComponentCallbacks(componentCallbacks2C20763l);
                    }
                    unit = Unit.f64582a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    componentCallbacks2C20763l.m27356b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C18677c c18677c = c18058g.f58136b.f58083e;
        InterfaceC18676b.a aVar2 = c18058g.f58141g;
        if (!c18058g.f58137c.f61167o.m25306e() || (interfaceC18676bM10209d = c18677c.f60190a.m10209d()) == null || aVar2 == null) {
            z10 = false;
        } else {
            Drawable drawable = aVar.f58084a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                z10 = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aVar.f58085b));
                String str = aVar.f58087d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                interfaceC18676bM10209d.mo24805c(aVar2, new InterfaceC18676b.b(bitmap, linkedHashMap));
                z10 = true;
            }
        }
        Drawable drawable2 = aVar.f58084a;
        C19102g c19102g2 = c18058g.f58137c;
        C18058g c18058g2 = c18058g;
        EnumC8219f enumC8219f = aVar.f58086c;
        InterfaceC18676b.a aVar3 = z10 ? c18058g2.f58141g : null;
        String str2 = aVar.f58087d;
        boolean z11 = aVar.f58085b;
        C18062k c18062k = c18058g2.f58142h;
        Bitmap.Config[] configArr = C20758g.f67397a;
        return new C19110o(drawable2, c19102g2, enumC8219f, aVar3, str2, z11, c18062k != null && c18062k.f58166g);
    }
}
