package Sb;

import V0.C2541g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.SharedArtworkKt$rememberSharedArtwork$1$1", f = "SharedArtwork.kt", l = {111}, m = "invokeSuspend")
public final class U2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f19848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f19850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f19851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f19854h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<R2> f19855j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(Context context, String str, float f10, String str2, String str3, int i10, int i11, InterfaceC7000t0<R2> interfaceC7000t0, Continuation<? super U2> continuation) {
        super(2, continuation);
        this.f19848b = context;
        this.f19849c = str;
        this.f19850d = f10;
        this.f19851e = str2;
        this.f19852f = str3;
        this.f19853g = i10;
        this.f19854h = i11;
        this.f19855j = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new U2(this.f19848b, this.f19849c, this.f19850d, this.f19851e, this.f19852f, this.f19853g, this.f19854h, this.f19855j, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((U2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        R2 bVar;
        Drawable drawable;
        Bitmap bitmapB;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f19847a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            i6.g.a aVarB = F0.b(this.f19848b, this.f19849c, this.f19850d, this.f19851e, this.f19852f, null);
            aVarB.e(this.f19853g, this.f19854h);
            p178i6.g gVarA = aVarB.a();
            X5.g gVarA2 = com.apple.android.music.common.coil.f.a();
            this.f19847a = 1;
            obj = gVarA2.b(gVarA, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        C2541g c2541g = null;
        p178i6.o oVar = obj instanceof p178i6.o ? (p178i6.o) obj : null;
        if (oVar != null && (drawable = oVar.f59657a) != null && (bitmapB = p292o2.b.b(drawable, 0, 0, 7)) != null) {
            c2541g = new C2541g(bitmapB);
        }
        if (oVar == null || c2541g == null) {
            bVar = R2.c.f19747a;
        } else {
            bVar = new R2.b(c2541g, oVar.f59659c == Z5.f.MEMORY_CACHE);
        }
        this.f19855j.setValue(bVar);
        return Unit.f62964a;
    }
}
