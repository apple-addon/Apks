package K;

import Ck.C1019d;
import android.view.Surface;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", f = "AndroidExternalSurface.android.kt", l = {130, BR.explanation}, m = "invokeSuspend", v = 1)
public final class C1571z extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC1546m f9849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f9850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9852f;

    /* JADX INFO: renamed from: K.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements v1, w1, Nj.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC1546m f9853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f9854b;

        public a(TextureViewSurfaceTextureListenerC1546m textureViewSurfaceTextureListenerC1546m, Nj.G g10) {
            this.f9853a = textureViewSurfaceTextureListenerC1546m;
            this.f9854b = g10;
        }

        @Override // K.w1
        public final void b(C1019d c1019d) {
            this.f9853a.f9424c = c1019d;
        }

        @Override // Nj.G
        public final p108ei.e getCoroutineContext() {
            return this.f9854b.getCoroutineContext();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1571z(TextureViewSurfaceTextureListenerC1546m textureViewSurfaceTextureListenerC1546m, Surface surface, int i10, int i11, Continuation continuation) {
        super(2, continuation);
        this.f9849c = textureViewSurfaceTextureListenerC1546m;
        this.f9850d = surface;
        this.f9851e = i10;
        this.f9852f = i11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1571z c1571z = new C1571z(this.f9849c, this.f9850d, this.f9851e, this.f9852f, continuation);
        c1571z.f9848b = obj;
        return c1571z;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1571z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (r4.k(r5, r10.f9850d, r7, r8, r10) == r0) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f9847a
            K.m r2 = r10.f9849c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r11)
            goto L5f
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            java.lang.Object r1 = r10.f9848b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r11)
            goto L39
        L22:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f9848b
            r1 = r11
            Nj.G r1 = (Nj.G) r1
            Nj.J0 r11 = r2.f9425d
            if (r11 == 0) goto L39
            r10.f9848b = r1
            r10.f9847a = r4
            java.lang.Object r11 = Nj.C1727u0.g(r11, r10)
            if (r11 != r0) goto L39
            goto L5e
        L39:
            K.z$a r5 = new K.z$a
            r5.<init>(r2, r1)
            Sb.V1$b r4 = r2.f9423b
            if (r4 == 0) goto L5f
            java.lang.Integer r7 = new java.lang.Integer
            int r11 = r10.f9851e
            r7.<init>(r11)
            java.lang.Integer r8 = new java.lang.Integer
            int r11 = r10.f9852f
            r8.<init>(r11)
            r11 = 0
            r10.f9848b = r11
            r10.f9847a = r3
            android.view.Surface r6 = r10.f9850d
            r9 = r10
            java.lang.Object r10 = r4.k(r5, r6, r7, r8, r9)
            if (r10 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: K.C1571z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
