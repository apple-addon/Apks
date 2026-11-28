package p446w0;

import I.C1269v0;
import I.E;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.r;
import p466x0.InterfaceC6738i;
import p466x0.V;

/* JADX INFO: renamed from: w0.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SheetState$animateTo$2", f = "SheetDefaults.kt", l = {BR.isPlaylist}, m = "invokeSuspend")
public final class C6454m4 extends i implements r<InterfaceC6738i, V<EnumC6468o4>, EnumC6468o4, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC6738i f79402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ V f79403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ EnumC6468o4 f79404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f79405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f79406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ E<Float> f79407g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6454m4(C6461n4 c6461n4, float f10, E<Float> e10, Continuation<? super C6454m4> continuation) {
        super(4, continuation);
        this.f79405e = c6461n4;
        this.f79406f = f10;
        this.f79407g = e10;
    }

    @Override // p308oi.r
    public final Object invoke(InterfaceC6738i interfaceC6738i, V<EnumC6468o4> v9, EnumC6468o4 enumC6468o4, Continuation<? super Unit> continuation) {
        C6454m4 c6454m4 = new C6454m4(this.f79405e, this.f79406f, this.f79407g, continuation);
        c6454m4.f79402b = interfaceC6738i;
        c6454m4.f79403c = v9;
        c6454m4.f79404d = enumC6468o4;
        return c6454m4.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f79401a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            final InterfaceC6738i interfaceC6738i = this.f79402b;
            float fC = this.f79403c.c(this.f79404d);
            if (!Float.isNaN(fC)) {
                final C c10 = new C();
                C6461n4 c6461n4 = this.f79405e;
                float fA = Float.isNaN(c6461n4.f79432d.f82718j.a()) ? 0.0f : c6461n4.f79432d.f82718j.a();
                c10.f62966a = fA;
                p pVar = new p() { // from class: w0.l4
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        interfaceC6738i.a(fFloatValue, ((Float) obj3).floatValue());
                        c10.f62966a = fFloatValue;
                        return Unit.f62964a;
                    }
                };
                this.f79402b = null;
                this.f79403c = null;
                this.f79401a = 1;
                if (C1269v0.a(fA, fC, this.f79406f, this.f79407g, pVar, this) == aVar) {
                    return aVar;
                }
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
