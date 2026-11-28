package p379S1;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: S1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", m24904f = "AndroidPopup.android.kt", m24905l = {C13449BR.seeking}, m24906m = "invokeSuspend", m24907v = 1)
public final class C5714q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f19317a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f19318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5688L f19319c;

    /* JADX INFO: renamed from: S1.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Long, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f19320a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(Long l) {
            l.longValue();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5714q(C5688L c5688l, Continuation<? super C5714q> continuation) {
        super(2, continuation);
        this.f19319c = c5688l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5714q c5714q = new C5714q(this.f19319c, continuation);
        c5714q.f19318b = obj;
        return c5714q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5714q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0054
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r8.f19317a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f19318b
            Nj.G r1 = (p292Nj.InterfaceC4052G) r1
            ai.C8541r.m11034b(r9)
            goto L55
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L19:
            ai.C8541r.m11034b(r9)
            java.lang.Object r9 = r8.f19318b
            Nj.G r9 = (p292Nj.InterfaceC4052G) r9
            r1 = r9
        L21:
            boolean r9 = p292Nj.C4054H.m6148g(r1)
            if (r9 == 0) goto L76
            r8.f19318b = r1
            r8.f19317a = r2
            ei.e r9 = r8.getContext()
            p1.D0$a r3 = p808p1.InterfaceC21384D0.a.f69469a
            ei.e$a r9 = r9.get(r3)
            p1.D0 r9 = (p808p1.InterfaceC21384D0) r9
            S1.q$a r3 = p379S1.C5714q.a.f19320a
            if (r9 != 0) goto L48
            ei.e r9 = r8.getContext()
            z0.k0 r9 = p984z0.C25602m0.m31793a(r9)
            java.lang.Object r9 = r9.mo25628o(r3, r8)
            goto L52
        L48:
            p1.E0 r4 = new p1.E0
            r5 = 0
            r4.<init>(r3, r5)
            java.lang.Object r9 = r9.m28147d0()
        L52:
            if (r9 != r0) goto L55
            return r0
        L55:
            S1.L r9 = r8.f19319c
            boolean r3 = r9.isAttachedToWindow()
            if (r3 != 0) goto L5e
            goto L21
        L5e:
            int[] r3 = r9.f19256h0
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f19260y
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L72
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L72:
            r9.m8283m()
            goto L21
        L76:
            kotlin.Unit r8 = kotlin.Unit.f64582a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p379S1.C5714q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
