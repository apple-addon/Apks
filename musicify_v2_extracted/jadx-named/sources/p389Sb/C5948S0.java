package p389Sb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2134o;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: Sb.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5948S0 {

    /* JADX INFO: renamed from: a */
    public final C6509L f20029a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4052G f20030b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<Integer, Integer, Unit> f20031c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<Integer, Unit> f20032d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l<Integer, Unit> f20033e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f20034f;

    /* JADX INFO: renamed from: g */
    public final C4677c f20035g;

    /* JADX INFO: renamed from: h */
    public final C25641z0 f20036h;

    /* JADX INFO: renamed from: i */
    public final C25506A0 f20037i;

    /* JADX INFO: renamed from: j */
    public final C25512C0 f20038j;

    /* JADX INFO: renamed from: k */
    public final C2098c<Float, C2134o> f20039k;

    /* JADX INFO: renamed from: Sb.S0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.DragDropState$onDragInterrupted$1", m24904f = "ComposeDragAndDrop.kt", m24905l = {C13449BR.extendGradientColor, 140}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f20040a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f20042c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20042c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5948S0.this.new a(this.f20042c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (p170I.C2098c.m3480c(r5, r6, r7, null, r11, 12) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f20040a;
            C5948S0 c5948s0 = C5948S0.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<Float, C2134o> c2098c = c5948s0.f20039k;
                Float f10 = new Float(this.f20042c);
                this.f20040a = 1;
                if (c2098c.m3482e(f10, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c5948s0.f20038j.setValue(null);
            return Unit.f64582a;
            C2098c<Float, C2134o> c2098c2 = c5948s0.f20039k;
            Float f11 = new Float(0.0f);
            C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new Float(1.0f), 1);
            this.f20040a = 2;
        }
    }

    public C5948S0(C6509L c6509l, InterfaceC4052G scope, InterfaceC21237p interfaceC21237p, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
        C19981l.m26525g(scope, "scope");
        this.f20029a = c6509l;
        this.f20030b = scope;
        this.f20031c = interfaceC21237p;
        this.f20032d = interfaceC21233l;
        this.f20033e = interfaceC21233l2;
        this.f20034f = C0558f.m1093h(null);
        this.f20035g = C4685k.m6971a(0, 7, null);
        this.f20036h = new C25641z0(0.0f);
        this.f20037i = new C25506A0(0);
        this.f20038j = C0558f.m1093h(null);
        this.f20039k = C2104e.m3484a(0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Integer m8359a() {
        return (Integer) this.f20034f.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC6526l m8360b() {
        Object next;
        Iterator<T> it = this.f20029a.m8759j().mo8799h().iterator();
        while (it.hasNext()) {
            next = it.next();
            int index = ((InterfaceC6526l) next).getIndex();
            Integer numM8359a = m8359a();
            if (numM8359a != null && index == numM8359a.intValue()) {
                return (InterfaceC6526l) next;
            }
        }
        next = null;
        return (InterfaceC6526l) next;
    }

    /* JADX INFO: renamed from: c */
    public final float m8361c() {
        InterfaceC6526l interfaceC6526lM8360b = m8360b();
        if (interfaceC6526lM8360b == null) {
            return 0.0f;
        }
        return (this.f20036h.mo31756a() + this.f20037i.mo31950p()) - interfaceC6526lM8360b.mo8727a();
    }

    /* JADX INFO: renamed from: d */
    public final void m8362d() {
        if (m8359a() != null) {
            this.f20038j.setValue(m8359a());
            C4101g.m6221c(this.f20030b, null, null, new a(m8361c(), null), 3);
        }
        this.f20033e.invoke(m8359a());
        this.f20036h.mo31896o(0.0f);
        this.f20034f.setValue(null);
        this.f20037i.mo31949f(0);
    }
}
