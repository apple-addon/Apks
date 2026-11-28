package p807p0;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import p293O.C4178S;
import p306Oc.C4446c;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p740l0.C20040W0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", m24904f = "SelectionGestures.kt", m24905l = {C13449BR.inLibrary}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21310N extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super EnumC21350o>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69222a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69223b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f69224c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19963E f69225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21310N(long j10, C19963E c19963e, Continuation<? super C21310N> continuation) {
        super(2, continuation);
        this.f69224c = j10;
        this.f69225d = c19963e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21310N c21310n = new C21310N(this.f69224c, this.f69225d, continuation);
        c21310n.f69223b = obj;
        return c21310n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super EnumC21350o> continuation) {
        return ((C21310N) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.List] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69222a;
        C19963E c19963e = this.f69225d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC19060c interfaceC19060c2 = (InterfaceC19060c) this.f69223b;
            C20040W0 c20040w0 = new C20040W0(c19963e, 1);
            this.f69223b = interfaceC19060c2;
            this.f69222a = 1;
            Object objM6332d = C4178S.m6332d(interfaceC19060c2, this.f69224c, c20040w0, this);
            if (objM6332d == enumC18475a) {
                return enumC18475a;
            }
            obj = objM6332d;
            interfaceC19060c = interfaceC19060c2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC19060c = (InterfaceC19060c) this.f69223b;
            C8541r.m11034b(obj);
        }
        if (((C19081x) obj) != null && (c19963e.f64586a & 9223372034707292159L) != 9205357640488583168L) {
            return EnumC21350o.Drag;
        }
        C19081x c19081x = (C19081x) C10083v.m14446b0(interfaceC19060c.mo25271R0().f61080a);
        if (!C4446c.m6769g(c19081x)) {
            return EnumC21350o.Cancel;
        }
        c19081x.m25297a();
        return EnumC21350o.f69325Up;
    }
}
