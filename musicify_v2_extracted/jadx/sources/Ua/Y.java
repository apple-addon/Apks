package Ua;

import Nj.C1699g;
import V0.C2558y;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import com.google.android.renderscript.Toolkit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1", f = "PlaylistEditBackground.kt", l = {752}, m = "invokeSuspend")
public final class Y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f22398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<String> f22399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<C2558y> f22401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Bitmap> f22402f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1$1", f = "PlaylistEditBackground.kt", l = {754}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC7000t0 f22403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p178i6.g f22405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f22406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<C2558y> f22407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Bitmap> f22408f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p178i6.g gVar, int i10, p308oi.a<C2558y> aVar, InterfaceC7000t0<Bitmap> interfaceC7000t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22405c = gVar;
            this.f22406d = i10;
            this.f22407e = aVar;
            this.f22408f = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22405c, this.f22406d, this.f22407e, this.f22408f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            InterfaceC7000t0<Bitmap> interfaceC7000t0;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f22404b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                long j10 = this.f22407e.invoke().f23313a;
                InterfaceC7000t0<Bitmap> interfaceC7000t1 = this.f22408f;
                this.f22403a = interfaceC7000t1;
                this.f22404b = 1;
                p506z0.T t9 = X.f22387a;
                aVar = this;
                Object objD = X.d(this.f22405c, this.f22406d, Bitmap.Config.ARGB_8888, 24, j10, aVar);
                if (objD == aVar2) {
                    return aVar2;
                }
                interfaceC7000t0 = interfaceC7000t1;
                obj = objD;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7000t0 = this.f22403a;
                p020ai.r.b(obj);
                aVar = this;
            }
            Bitmap bitmap = (Bitmap) obj;
            p506z0.T t10 = X.f22387a;
            kotlin.jvm.internal.l.g(bitmap, "bitmap");
            Bitmap bitmapA = Toolkit.a(Toolkit.f55374a, bitmap, 25);
            int i11 = aVar.f22406d;
            interfaceC7000t0.setValue(Toolkit.b(bitmapA, i11, i11));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Context context, p308oi.a<String> aVar, int i10, p308oi.a<C2558y> aVar2, InterfaceC7000t0<Bitmap> interfaceC7000t0, Continuation<? super Y> continuation) {
        super(2, continuation);
        this.f22398b = context;
        this.f22399c = aVar;
        this.f22400d = i10;
        this.f22401e = aVar2;
        this.f22402f = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Y(this.f22398b, this.f22399c, this.f22400d, this.f22401e, this.f22402f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f22397a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            i6.g.a aVar2 = new i6.g.a(this.f22398b);
            p308oi.a<String> aVar3 = this.f22399c;
            if (p179i7.a.k(aVar3.invoke())) {
                String strInvoke = aVar3.invoke();
                int i11 = this.f22400d;
                objInvoke = p179i7.h.a(i11, i11, strInvoke);
            } else {
                objInvoke = aVar3.invoke();
            }
            aVar2.f59616c = objInvoke;
            aVar2.e(100, 100);
            aVar2.f59618e = aVar3.invoke();
            aVar2.b(true);
            aVar2.l = Boolean.FALSE;
            long j10 = this.f22401e.invoke().f23313a;
            p506z0.T t9 = X.f22387a;
            aVar2.f59630r = new ColorDrawable(F3.m.L(j10));
            aVar2.f59629q = 0;
            p178i6.g gVarA = aVar2.a();
            Xj.c cVar = Nj.Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            a aVar4 = new a(gVarA, this.f22400d, this.f22401e, this.f22402f, null);
            this.f22397a = 1;
            if (C1699g.f(bVar, aVar4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
