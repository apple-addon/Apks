package p807p0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p0.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21311O implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f69226a;

    /* JADX INFO: renamed from: p0.O$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", m24904f = "SelectionGestures.kt", m24905l = {94}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69227a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69228b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f69229c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f69229c = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f69229c, continuation);
            aVar.f69228b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r4.f69227a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r4.f69228b
                i1.c r1 = (p683i1.InterfaceC19060c) r1
                ai.C8541r.m11034b(r5)
                goto L2e
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                ai.C8541r.m11034b(r5)
                java.lang.Object r5 = r4.f69228b
                i1.c r5 = (p683i1.InterfaceC19060c) r5
                r1 = r5
            L21:
                i1.p r5 = p683i1.EnumC19073p.Initial
                r4.f69228b = r1
                r4.f69227a = r2
                java.lang.Object r5 = r1.mo25269H1(r5, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                i1.o r5 = (p683i1.C19072o) r5
                boolean r5 = com.apple.android.music.library3.librarypin.C13017o.m16735j(r5)
                r5 = r5 ^ r2
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                oi.l<java.lang.Boolean, kotlin.Unit> r3 = r4.f69229c
                r3.invoke(r5)
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: p807p0.C21311O.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21311O(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l) {
        this.f69226a = interfaceC21233l;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objMo25258F0 = interfaceC19043E.mo25258F0(new a(this.f69226a, null), continuation);
        return objMo25258F0 == EnumC18475a.COROUTINE_SUSPENDED ? objMo25258F0 : Unit.f64582a;
    }
}
