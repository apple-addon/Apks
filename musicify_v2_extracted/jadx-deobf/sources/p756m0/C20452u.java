package p756m0;

import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", m24904f = "TextFieldSelectionState.kt", m24905l = {566}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20452u extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66456a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f66457b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20448q f66458c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20452u(C20448q c20448q, Continuation<? super C20452u> continuation) {
        super(2, continuation);
        this.f66458c = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20452u c20452u = new C20452u(this.f66458c, continuation);
        c20452u.f66457b = obj;
        return c20452u;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C20452u) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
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
            int r1 = r4.f66456a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f66457b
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
            java.lang.Object r5 = r4.f66457b
            i1.c r5 = (p683i1.InterfaceC19060c) r5
            r1 = r5
        L21:
            i1.p r5 = p683i1.EnumC19073p.Initial
            r4.f66457b = r1
            r4.f66456a = r2
            java.lang.Object r5 = r1.mo25269H1(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            i1.o r5 = (p683i1.C19072o) r5
            boolean r5 = com.apple.android.music.library3.librarypin.C13017o.m16735j(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            m0.q r3 = r4.f66458c
            z0.C0 r3 = r3.f66399l
            r3.setValue(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p756m0.C20452u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
