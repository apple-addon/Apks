package p920w0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p170I.InterfaceC2049E;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p941x0.InterfaceC24794V;
import p941x0.InterfaceC24815i;

/* JADX INFO: renamed from: w0.m4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SheetState$animateTo$2", m24904f = "SheetDefaults.kt", m24905l = {C13449BR.isPlaylist}, m24906m = "invokeSuspend")
public final class C24146m4 extends AbstractC18781i implements InterfaceC21239r<InterfaceC24815i, InterfaceC24794V<EnumC24162o4>, EnumC24162o4, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f81205a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC24815i f81206b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ InterfaceC24794V f81207c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ EnumC24162o4 f81208d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24154n4 f81209e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f81210f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC2049E<Float> f81211g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24146m4(C24154n4 c24154n4, float f10, InterfaceC2049E<Float> interfaceC2049E, Continuation<? super C24146m4> continuation) {
        super(4, continuation);
        this.f81209e = c24154n4;
        this.f81210f = f10;
        this.f81211g = interfaceC2049E;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC24815i interfaceC24815i, InterfaceC24794V<EnumC24162o4> interfaceC24794V, EnumC24162o4 enumC24162o4, Continuation<? super Unit> continuation) {
        C24146m4 c24146m4 = new C24146m4(this.f81209e, this.f81210f, this.f81211g, continuation);
        c24146m4.f81206b = interfaceC24815i;
        c24146m4.f81207c = interfaceC24794V;
        c24146m4.f81208d = enumC24162o4;
        return c24146m4.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f81205a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC24815i interfaceC24815i = this.f81206b;
            float fMo30878c = this.f81207c.mo30878c(this.f81208d);
            if (!Float.isNaN(fMo30878c)) {
                final C19961C c19961c = new C19961C();
                C24154n4 c24154n4 = this.f81209e;
                float fMo31756a = Float.isNaN(c24154n4.f81236d.f84565j.mo31756a()) ? 0.0f : c24154n4.f81236d.f84565j.mo31756a();
                c19961c.f64584a = fMo31756a;
                InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: w0.l4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        interfaceC24815i.mo30884a(fFloatValue, ((Float) obj3).floatValue());
                        c19961c.f64584a = fFloatValue;
                        return Unit.f64582a;
                    }
                };
                this.f81206b = null;
                this.f81207c = null;
                this.f81205a = 1;
                if (C2156v0.m3531a(fMo31756a, fMo30878c, this.f81210f, this.f81211g, interfaceC21237p, this) == enumC18475a) {
                    return enumC18475a;
                }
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
