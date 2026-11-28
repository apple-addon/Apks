package p927w7;

import ai.C8541r;
import android.graphics.Bitmap;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p438V0.C6994h;
import p438V0.InterfaceC6969O;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p498Y0.C7880e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w7.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1", m24904f = "PlaylistGeneratedCoverArt.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24349b0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f82290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f82291b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7880e f82292c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f82293d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f82294e;

    /* JADX INFO: renamed from: w7.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1$1", m24904f = "PlaylistGeneratedCoverArt.kt", m24905l = {60}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f82295a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7880e f82296b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f82297c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21222a<Unit> f82298d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C7880e c7880e, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82296b = c7880e;
            this.f82297c = interfaceC21233l;
            this.f82298d = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82296b, this.f82297c, this.f82298d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f82295a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f82295a = 1;
                obj = this.f82296b.m10331l(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Bitmap bitmapM9432a = C6994h.m9432a((InterfaceC6969O) obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            String strM30548b = C24351c0.m30548b(bitmapM9432a, AppleMusicApplication.C10541a.m15193a(), null);
            int i11 = C24363i0.f82327a;
            this.f82297c.invoke(strM30548b);
            this.f82298d.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C24349b0(boolean z10, C7880e c7880e, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C24349b0> continuation) {
        super(2, continuation);
        this.f82291b = z10;
        this.f82292c = c7880e;
        this.f82293d = interfaceC21233l;
        this.f82294e = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C24349b0 c24349b0 = new C24349b0(this.f82291b, this.f82292c, this.f82293d, this.f82294e, continuation);
        c24349b0.f82290a = obj;
        return c24349b0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24349b0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f82290a;
        if (this.f82291b) {
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new a(this.f82292c, this.f82293d, this.f82294e, null), 2);
        }
        return Unit.f64582a;
    }
}
