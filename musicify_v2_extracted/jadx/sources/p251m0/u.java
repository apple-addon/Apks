package p251m0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p173i1.InterfaceC5046c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", l = {566}, m = "invokeSuspend", v = 1)
public final class u extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f64807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f64808c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(q qVar, Continuation<? super u> continuation) {
        super(2, continuation);
        this.f64808c = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        u uVar = new u(this.f64808c, continuation);
        uVar.f64807b = obj;
        return uVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((u) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f64806a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f64807b
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f64807b
            i1.c r5 = (p173i1.InterfaceC5046c) r5
            r1 = r5
        L21:
            i1.p r5 = p173i1.EnumC5059p.Initial
            r4.f64807b = r1
            r4.f64806a = r2
            java.lang.Object r5 = r1.H1(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            i1.o r5 = (p173i1.C5058o) r5
            boolean r5 = com.apple.android.music.library3.librarypin.o.j(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            m0.q r3 = r4.f64808c
            z0.C0 r3 = r3.l
            r3.setValue(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p251m0.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
