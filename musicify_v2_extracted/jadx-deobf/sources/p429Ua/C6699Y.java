package p429Ua;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import com.google.android.renderscript.Toolkit;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p438V0.C7017y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p688i6.C19102g;
import p689i7.C19116a;
import p689i7.C19123h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25551T;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1", m24904f = "PlaylistEditBackground.kt", m24905l = {752}, m24906m = "invokeSuspend")
public final class C6699Y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f22685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f22686b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<String> f22687c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f22688d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<C7017y> f22689e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<Bitmap> f22690f;

    /* JADX INFO: renamed from: Ua.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1$1", m24904f = "PlaylistEditBackground.kt", m24905l = {754}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC25623t0 f22691a;

        /* JADX INFO: renamed from: b */
        public int f22692b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19102g f22693c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f22694d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<C7017y> f22695e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0<Bitmap> f22696f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19102g c19102g, int i10, InterfaceC21222a<C7017y> interfaceC21222a, InterfaceC25623t0<Bitmap> interfaceC25623t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22693c = c19102g;
            this.f22694d = i10;
            this.f22695e = interfaceC21222a;
            this.f22696f = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22693c, this.f22694d, this.f22695e, this.f22696f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            InterfaceC25623t0<Bitmap> interfaceC25623t0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f22692b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                long j10 = this.f22695e.invoke().f23614a;
                InterfaceC25623t0<Bitmap> interfaceC25623t1 = this.f22696f;
                this.f22691a = interfaceC25623t1;
                this.f22692b = 1;
                C25551T c25551t = C6698X.f22675a;
                aVar = this;
                Object objM9049d = C6698X.m9049d(this.f22693c, this.f22694d, Bitmap.Config.ARGB_8888, 24, j10, aVar);
                if (objM9049d == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC25623t0 = interfaceC25623t1;
                obj = objM9049d;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC25623t0 = this.f22691a;
                C8541r.m11034b(obj);
                aVar = this;
            }
            Bitmap bitmap = (Bitmap) obj;
            C25551T c25551t2 = C6698X.f22675a;
            C19981l.m26525g(bitmap, "bitmap");
            Bitmap bitmapM22596a = Toolkit.m22596a(Toolkit.f56847a, bitmap, 25);
            int i11 = aVar.f22694d;
            interfaceC25623t0.setValue(Toolkit.m22597b(bitmapM22596a, i11, i11));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6699Y(Context context, InterfaceC21222a<String> interfaceC21222a, int i10, InterfaceC21222a<C7017y> interfaceC21222a2, InterfaceC25623t0<Bitmap> interfaceC25623t0, Continuation<? super C6699Y> continuation) {
        super(2, continuation);
        this.f22686b = context;
        this.f22687c = interfaceC21222a;
        this.f22688d = i10;
        this.f22689e = interfaceC21222a2;
        this.f22690f = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6699Y(this.f22686b, this.f22687c, this.f22688d, this.f22689e, this.f22690f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6699Y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f22685a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19102g.a aVar = new C19102g.a(this.f22686b);
            InterfaceC21222a<String> interfaceC21222a = this.f22687c;
            if (C19116a.m25333k(interfaceC21222a.invoke())) {
                String strInvoke = interfaceC21222a.invoke();
                int i11 = this.f22688d;
                objInvoke = C19123h.m25355a(i11, i11, strInvoke);
            } else {
                objInvoke = interfaceC21222a.invoke();
            }
            aVar.f61181c = objInvoke;
            aVar.m25314e(100, 100);
            aVar.f61183e = interfaceC21222a.invoke();
            aVar.m25312b(true);
            aVar.f61190l = Boolean.FALSE;
            long j10 = this.f22689e.invoke().f23614a;
            C25551T c25551t = C6698X.f22675a;
            aVar.f61196r = new ColorDrawable(C1255m.m2187L(j10));
            aVar.f61195q = 0;
            C19102g c19102gM25311a = aVar.m25311a();
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            a aVar2 = new a(c19102gM25311a, this.f22688d, this.f22689e, this.f22690f, null);
            this.f22685a = 1;
            if (C4101g.m6224f(executorC7857b, aVar2, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
