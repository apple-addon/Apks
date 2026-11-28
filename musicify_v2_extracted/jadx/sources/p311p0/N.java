package p311p0;

import O.S;
import Oc.c;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.E;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.e;
import p150gi.h;
import p173i1.InterfaceC5046c;
import p173i1.x;
import p233l0.W0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", l = {BR.inLibrary}, m = "invokeSuspend", v = 1)
public final class N extends h implements p<InterfaceC5046c, Continuation<? super EnumC5632o>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f67545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(long j10, E e10, Continuation<? super N> continuation) {
        super(2, continuation);
        this.f67544c = j10;
        this.f67545d = e10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        N n10 = new N(this.f67544c, this.f67545d, continuation);
        n10.f67543b = obj;
        return n10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super EnumC5632o> continuation) {
        return ((N) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.List] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC5046c interfaceC5046c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67542a;
        E e10 = this.f67545d;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC5046c interfaceC5046c2 = (InterfaceC5046c) this.f67543b;
            W0 w10 = new W0(e10, 1);
            this.f67543b = interfaceC5046c2;
            this.f67542a = 1;
            Object objD = S.d(interfaceC5046c2, this.f67544c, w10, this);
            if (objD == aVar) {
                return aVar;
            }
            obj = objD;
            interfaceC5046c = interfaceC5046c2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5046c = (InterfaceC5046c) this.f67543b;
            r.b(obj);
        }
        if (((x) obj) != null && (e10.f62968a & 9223372034707292159L) != 9205357640488583168L) {
            return EnumC5632o.Drag;
        }
        x xVar = (x) v.b0(interfaceC5046c.R0().f59518a);
        if (!c.g(xVar)) {
            return EnumC5632o.Cancel;
        }
        xVar.a();
        return EnumC5632o.Up;
    }
}
