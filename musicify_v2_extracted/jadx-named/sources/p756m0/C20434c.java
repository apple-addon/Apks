package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116F7.C1339v;
import p293O.C4235n1;
import p419U0.C6543c;
import p558b0.EnumC9597F0;
import p683i1.C19072o;
import p683i1.C19080w;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19060c;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21237p;
import p807p0.C21314S;

/* JADX INFO: renamed from: m0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", m24904f = "PressDownGesture.kt", m24905l = {31, 37}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20434c extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19081x f66327a;

    /* JADX INFO: renamed from: b */
    public int f66328b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f66329c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20420A.b.a f66330d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1339v f66331e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20434c(C20420A.b.a aVar, C1339v c1339v, Continuation continuation) {
        super(2, continuation);
        this.f66330d = aVar;
        this.f66331e = c1339v;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20434c c20434c = new C20434c(this.f66330d, this.f66331e, continuation);
        c20434c.f66329c = obj;
        return c20434c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C20434c) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r13 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r13 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0083 -> B:25:0x0086). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        InterfaceC19060c interfaceC19060c2;
        C19081x c19081x;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66328b;
        C1339v c1339v = this.f66331e;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC19060c = (InterfaceC19060c) this.f66329c;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19081x = this.f66327a;
                interfaceC19060c2 = (InterfaceC19060c) this.f66329c;
                C8541r.m11034b(obj);
            }
            ?? r13 = ((C19072o) obj).f61080a;
            int size = ((Collection) r13).size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    c1339v.invoke();
                    return Unit.f64582a;
                }
                C19081x c19081x2 = (C19081x) r13.get(i11);
                if (C19080w.m25295a(c19081x2.f61093a, c19081x.f61093a) && c19081x2.f61096d) {
                    break;
                }
                i11++;
            }
            this.f66329c = interfaceC19060c2;
            this.f66327a = c19081x;
            this.f66328b = 2;
            obj = interfaceC19060c2.mo25269H1(EnumC19073p.Main, this);
        } else {
            C8541r.m11034b(obj);
            interfaceC19060c = (InterfaceC19060c) this.f66329c;
            this.f66329c = interfaceC19060c;
            this.f66328b = 1;
            obj = C4235n1.m6397c(interfaceC19060c, null, this, 2);
        }
        C19081x c19081x3 = (C19081x) obj;
        long j10 = c19081x3.f61095c;
        C20420A.b.a aVar = this.f66330d;
        C20448q c20448q = aVar.f66277a;
        InterfaceC20458A interfaceC20458AM26975q = c20448q.m26975q();
        c20448q.f66402o.setValue(new C6543c(interfaceC20458AM26975q != null ? interfaceC20458AM26975q.mo27001p(0L) : 9205357640488583168L));
        boolean z10 = aVar.f66278b;
        c20448q.m26984z(z10 ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd, C21314S.m28069a(c20448q.m26973o(z10)));
        interfaceC19060c2 = interfaceC19060c;
        c19081x = c19081x3;
        this.f66329c = interfaceC19060c2;
        this.f66327a = c19081x;
        this.f66328b = 2;
        obj = interfaceC19060c2.mo25269H1(EnumC19073p.Main, this);
    }
}
