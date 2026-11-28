package p740l0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p558b0.EnumC9621N0;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: l0.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$clipboardKeyCommandsHandler$1$1", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {394, C13449BR.showcaseFootnote, C13449BR.showcaseFootnoteVisibility}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20055c1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64813a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC9621N0 f64814b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20052b1 f64815c;

    /* JADX INFO: renamed from: l0.c1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f64816a;

        static {
            int[] iArr = new int[EnumC9621N0.values().length];
            try {
                iArr[EnumC9621N0.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9621N0.CUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9621N0.PASTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f64816a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20055c1(EnumC9621N0 enumC9621N0, C20052b1 c20052b1, Continuation<? super C20055c1> continuation) {
        super(2, continuation);
        this.f64814b = enumC9621N0;
        this.f64815c = c20052b1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20055c1(this.f64814b, this.f64815c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20055c1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r6.m26977s(r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.m26966f(r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r6.m26965e(false, r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        return r0;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64813a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            int i11 = a.f64816a[this.f64814b.ordinal()];
            C20052b1 c20052b1 = this.f64815c;
            if (i11 == 1) {
                C20448q c20448q = c20052b1.f64776U;
                this.f64813a = 1;
            } else if (i11 == 2) {
                C20448q c20448q2 = c20052b1.f64776U;
                this.f64813a = 2;
            } else if (i11 == 3) {
                C20448q c20448q3 = c20052b1.f64776U;
                this.f64813a = 3;
            }
        } else {
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
