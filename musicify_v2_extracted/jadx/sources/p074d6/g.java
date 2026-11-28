package p074d6;

import Nj.G;
import X5.c;
import X5.n;
import Z5.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p138g6.b;
import p150gi.e;
import p150gi.i;
import p178i6.k;
import p178i6.o;
import p276n6.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {77}, m = "invokeSuspend")
public final class g extends i implements p<G, Continuation<? super o>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f56633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f56634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f56635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f56636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f56637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b.a f56638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f56639h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, p178i6.g gVar, Object obj, k kVar, c cVar, b.a aVar2, k kVar2, Continuation continuation) {
        super(2, continuation);
        this.f56633b = aVar;
        this.f56634c = gVar;
        this.f56635d = obj;
        this.f56636e = kVar;
        this.f56637f = cVar;
        this.f56638g = aVar2;
        this.f56639h = kVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f56633b, this.f56634c, this.f56635d, this.f56636e, this.f56637f, this.f56638g, this.f56639h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super o> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        g gVar;
        Unit unit;
        b bVarD;
        Bitmap bitmap;
        boolean z10;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f56632a;
        if (i10 == 0) {
            r.b(obj);
            a aVar2 = this.f56633b;
            p178i6.g gVar2 = this.f56634c;
            Object obj2 = this.f56635d;
            k kVar = this.f56636e;
            c cVar = this.f56637f;
            this.f56632a = 1;
            gVar = this;
            obj = a.c(aVar2, gVar2, obj2, kVar, cVar, gVar);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            gVar = this;
        }
        a.C0659a c0659a = (a.C0659a) obj;
        l lVar = gVar.f56633b.f56580b;
        synchronized (lVar) {
            try {
                n nVar = lVar.f65756a.get();
                if (nVar != null) {
                    if (lVar.f65757b == null) {
                        Context context = nVar.f25834a;
                        lVar.f65757b = context;
                        context.registerComponentCallbacks(lVar);
                    }
                    unit = Unit.f62964a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    lVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p138g6.c cVar2 = gVar.f56633b.f56583e;
        b.a aVar3 = gVar.f56638g;
        if (!gVar.f56634c.f59603o.e() || (bVarD = cVar2.f58635a.d()) == null || aVar3 == null) {
            z10 = false;
        } else {
            Drawable drawable = c0659a.f56584a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                z10 = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(c0659a.f56585b));
                String str = c0659a.f56587d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                bVarD.c(aVar3, new b.C0694b(bitmap, linkedHashMap));
                z10 = true;
            }
        }
        Drawable drawable2 = c0659a.f56584a;
        p178i6.g gVar3 = gVar.f56634c;
        g gVar4 = gVar;
        f fVar = c0659a.f56586c;
        b.a aVar4 = z10 ? gVar4.f56638g : null;
        String str2 = c0659a.f56587d;
        boolean z11 = c0659a.f56585b;
        k kVar2 = gVar4.f56639h;
        Bitmap.Config[] configArr = p276n6.g.f65741a;
        return new o(drawable2, gVar3, fVar, aVar4, str2, z11, kVar2 != null && kVar2.f56662g);
    }
}
