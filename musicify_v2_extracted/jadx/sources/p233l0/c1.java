package p233l0;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p024b0.N0;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$clipboardKeyCommandsHandler$1$1", f = "TextFieldDecoratorModifier.kt", l = {394, BR.showcaseFootnote, BR.showcaseFootnoteVisibility}, m = "invokeSuspend", v = 1)
public final class c1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N0 f63193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f63194c;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63195a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.CUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N0.PASTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f63195a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(N0 n10, b1 b1Var, Continuation<? super c1> continuation) {
        super(2, continuation);
        this.f63193b = n10;
        this.f63194c = b1Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c1(this.f63193b, this.f63194c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r6.s(r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.f(r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r6.e(false, r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        return r0;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f63192a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto Lf
            if (r1 == r3) goto Lf
            if (r1 != r2) goto L13
        Lf:
            p020ai.r.b(r6)
            goto L53
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            int[] r6 = l0.c1.a.f63195a
            b0.N0 r1 = r5.f63193b
            int r1 = r1.ordinal()
            r6 = r6[r1]
            l0.b1 r1 = r5.f63194c
            if (r6 == r4) goto L47
            if (r6 == r3) goto L3c
            if (r6 == r2) goto L31
            goto L53
        L31:
            m0.q r6 = r1.f63155U
            r5.f63192a = r2
            java.lang.Object r5 = r6.s(r5)
            if (r5 != r0) goto L53
            goto L52
        L3c:
            m0.q r6 = r1.f63155U
            r5.f63192a = r3
            java.lang.Object r5 = r6.f(r5)
            if (r5 != r0) goto L53
            goto L52
        L47:
            m0.q r6 = r1.f63155U
            r5.f63192a = r4
            r1 = 0
            java.lang.Object r5 = r6.e(r1, r5)
            if (r5 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p233l0.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
