package p212K;

import ai.C8541r;
import android.view.Surface;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0684d;
import p292Nj.C4059J0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p389Sb.C5970V1;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", m24904f = "AndroidExternalSurface.android.kt", m24905l = {130, C13449BR.explanation}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3066z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f9959a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9960b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3028m f9961c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Surface f9962d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f9963e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f9964f;

    /* JADX INFO: renamed from: K.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3057v1, InterfaceC3060w1, InterfaceC4052G {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC3028m f9965a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f9966b;

        public a(TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m, InterfaceC4052G interfaceC4052G) {
            this.f9965a = textureViewSurfaceTextureListenerC3028m;
            this.f9966b = interfaceC4052G;
        }

        @Override // p212K.InterfaceC3060w1
        /* JADX INFO: renamed from: b */
        public final void mo4887b(C0684d c0684d) {
            this.f9965a.f9536c = c0684d;
        }

        @Override // p292Nj.InterfaceC4052G
        public final InterfaceC18310e getCoroutineContext() {
            return this.f9966b.getCoroutineContext();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3066z(TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m, Surface surface, int i10, int i11, Continuation continuation) {
        super(2, continuation);
        this.f9961c = textureViewSurfaceTextureListenerC3028m;
        this.f9962d = surface;
        this.f9963e = i10;
        this.f9964f = i11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3066z c3066z = new C3066z(this.f9961c, this.f9962d, this.f9963e, this.f9964f, continuation);
        c3066z.f9960b = obj;
        return c3066z;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3066z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (r4.mo3070k(r5, r10.f9962d, r7, r8, r10) == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9959a;
        TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m = this.f9961c;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f9960b;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4052G = (InterfaceC4052G) this.f9960b;
        C4059J0 c4059j0 = textureViewSurfaceTextureListenerC3028m.f9537d;
        if (c4059j0 != null) {
            this.f9960b = interfaceC4052G;
            this.f9959a = 1;
            if (C4130u0.m6263g(c4059j0, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        a aVar = new a(textureViewSurfaceTextureListenerC3028m, interfaceC4052G);
        C5970V1.b bVar = textureViewSurfaceTextureListenerC3028m.f9535b;
        if (bVar != null) {
            Integer num = new Integer(this.f9963e);
            Integer num2 = new Integer(this.f9964f);
            this.f9960b = null;
            this.f9959a = 2;
        }
        return Unit.f64582a;
    }
}
