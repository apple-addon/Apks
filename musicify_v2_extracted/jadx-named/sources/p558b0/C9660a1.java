package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4235n1;
import p683i1.C19072o;
import p683i1.C19080w;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", m24904f = "LongPressTextDragObserver.kt", m24905l = {77, 81}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9660a1 extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19081x f34992a;

    /* JADX INFO: renamed from: b */
    public int f34993b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f34994c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC9700m1 f34995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9660a1(InterfaceC9700m1 interfaceC9700m1, Continuation<? super C9660a1> continuation) {
        super(2, continuation);
        this.f34995d = interfaceC9700m1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9660a1 c9660a1 = new C9660a1(this.f34995d, continuation);
        c9660a1.f34994c = obj;
        return c9660a1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C9660a1) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:17:0x0054). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        InterfaceC19060c interfaceC19060c2;
        C19081x c19081x;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34993b;
        InterfaceC9700m1 interfaceC9700m1 = this.f34995d;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC19060c = (InterfaceC19060c) this.f34994c;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19081x = this.f34992a;
                interfaceC19060c2 = (InterfaceC19060c) this.f34994c;
                C8541r.m11034b(obj);
            }
            ?? r13 = ((C19072o) obj).f61080a;
            int size = ((Collection) r13).size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    interfaceC9700m1.mo14033d();
                    return Unit.f64582a;
                }
                C19081x c19081x2 = (C19081x) r13.get(i11);
                if (C19080w.m25295a(c19081x2.f61093a, c19081x.f61093a) && c19081x2.f61096d) {
                    break;
                }
                i11++;
            }
            this.f34994c = interfaceC19060c2;
            this.f34992a = c19081x;
            this.f34993b = 2;
            obj = interfaceC19060c2.mo25269H1(EnumC19073p.Main, this);
        } else {
            C8541r.m11034b(obj);
            interfaceC19060c = (InterfaceC19060c) this.f34994c;
            this.f34994c = interfaceC19060c;
            this.f34993b = 1;
            obj = C4235n1.m6397c(interfaceC19060c, null, this, 2);
        }
        C19081x c19081x3 = (C19081x) obj;
        long j10 = c19081x3.f61095c;
        interfaceC9700m1.mo14031b();
        interfaceC19060c2 = interfaceC19060c;
        c19081x = c19081x3;
        this.f34994c = interfaceC19060c2;
        this.f34992a = c19081x;
        this.f34993b = 2;
        obj = interfaceC19060c2.mo25269H1(EnumC19073p.Main, this);
    }
}
