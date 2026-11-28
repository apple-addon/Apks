package p807p0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p089E1.InterfaceC0942B;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", m24904f = "TextFieldSelectionManager.kt", m24905l = {567}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21351o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21358s f69327b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f69328c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f69329d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25664W f69330e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C21353p0 f69331f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC0942B f69332g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21351o0(InterfaceC21358s interfaceC21358s, String str, long j10, C25664W c25664w, C21353p0 c21353p0, InterfaceC0942B interfaceC0942B, Continuation<? super C21351o0> continuation) {
        super(2, continuation);
        this.f69327b = interfaceC21358s;
        this.f69328c = str;
        this.f69329d = j10;
        this.f69330e = c25664w;
        this.f69331f = c21353p0;
        this.f69332g = interfaceC0942B;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21351o0(this.f69327b, this.f69328c, this.f69329d, this.f69330e, this.f69331f, this.f69332g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21351o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69326a;
        String str = this.f69328c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f69326a = 1;
            obj = this.f69327b.mo28131b(str, this.f69329d, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C25664W c25664w = (C25664W) obj;
        if (c25664w == null) {
            return Unit.f64582a;
        }
        long j10 = c25664w.f88247a;
        InterfaceC0942B interfaceC0942B = this.f69332g;
        long jM6260d = C4130u0.m6260d(interfaceC0942B.mo1644a((int) (j10 >> 32)), interfaceC0942B.mo1644a((int) (j10 & 4294967295L)));
        if (!C25664W.m31986b(jM6260d, this.f69330e)) {
            C21353p0 c21353p0 = this.f69331f;
            if (C19981l.m26521c(c21353p0.m28121n().f3074a.f88265b, str) && interfaceC0942B == c21353p0.f69340b) {
                c21353p0.f69341c.invoke(C21353p0.m28111e(c21353p0.m28121n().f3074a, jM6260d));
                c21353p0.f69362x = new C25664W(jM6260d);
            }
        }
        return Unit.f64582a;
    }
}
