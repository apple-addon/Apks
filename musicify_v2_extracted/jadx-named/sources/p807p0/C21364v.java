package p807p0;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {C13449BR.secondaryLabelColor, C13449BR.lineText, C13449BR.maskCornerRadiusBottom}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21364v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f69396a;

    /* JADX INFO: renamed from: b */
    public C21368x f69397b;

    /* JADX INFO: renamed from: c */
    public int f69398c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21368x f69399d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC18781i f69400e;

    /* JADX INFO: renamed from: p0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {C13449BR.maskCornerRadiusTop}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69401a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextClassifier f69402b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f69403c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(TextClassifier textClassifier, InterfaceC21237p<? super TextClassifier, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f69402b = textClassifier;
            this.f69403c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f69402b, this.f69403c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69401a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            TextClassifier textClassifier = this.f69402b;
            if (textClassifier == null) {
                return null;
            }
            this.f69401a = 1;
            Object objInvoke = this.f69403c.invoke(textClassifier, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    /* JADX INFO: renamed from: p0.v$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super TextClassifier>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21368x f69404a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C21368x c21368x, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f69404a = c21368x;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f69404a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super TextClassifier> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C21368x c21368x = this.f69404a;
            Context context = c21368x.f69417b;
            EnumC21299C enumC21299C = c21368x.f69418c;
            TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
            int i10 = C21333f0.f69281a[enumC21299C.ordinal()];
            if (i10 == 1) {
                str = "edittext";
            } else {
                if (i10 != 2) {
                    throw new C8537n();
                }
                str = "textview";
            }
            TextClassifier textClassifierCreateTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
            c21368x.f69421f = textClassifierCreateTextClassificationSession;
            return textClassifierCreateTextClassificationSession;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21364v(C21368x c21368x, InterfaceC21237p<? super TextClassifier, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super C21364v> continuation) {
        super(2, continuation);
        this.f69399d = c21368x;
        this.f69400e = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21364v(this.f69399d, this.f69400e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C21364v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v8, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C21368x c21368x;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        TextClassifier textClassifier;
        Object objM6185d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69398c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c21368x = this.f69399d;
                interfaceC8346a = c21368x.f69420e;
                this.f69396a = interfaceC8346a;
                this.f69397b = c21368x;
                this.f69398c = 1;
                if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                interfaceC8346a2 = this.f69396a;
                try {
                    C8541r.m11034b(obj);
                    textClassifier = (TextClassifier) obj;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC8346a.mo10874b(null);
                    a aVar = new a(textClassifier, this.f69400e, null);
                    this.f69396a = null;
                    this.f69397b = null;
                    this.f69398c = 3;
                    objM6185d = C4076S0.m6185d(200L, aVar, this);
                    if (objM6185d == enumC18475a) {
                        return enumC18475a;
                    }
                    return objM6185d;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC8346a2.mo10874b(null);
                    throw th;
                }
            }
            c21368x = this.f69397b;
            InterfaceC8346a interfaceC8346a3 = this.f69396a;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            textClassifier = c21368x.f69421f;
            if (textClassifier == null || textClassifier.isDestroyed()) {
                b bVar = new b(c21368x, null);
                this.f69396a = interfaceC8346a;
                this.f69397b = null;
                this.f69398c = 2;
                Object objM6185d2 = C4076S0.m6185d(300L, bVar, this);
                if (objM6185d2 != enumC18475a) {
                    interfaceC8346a2 = interfaceC8346a;
                    obj = objM6185d2;
                    textClassifier = (TextClassifier) obj;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC8346a.mo10874b(null);
                    a aVar2 = new a(textClassifier, this.f69400e, null);
                    this.f69396a = null;
                    this.f69397b = null;
                    this.f69398c = 3;
                    objM6185d = C4076S0.m6185d(200L, aVar2, this);
                    if (objM6185d == enumC18475a) {
                        return objM6185d;
                    }
                }
            } else {
                interfaceC8346a.mo10874b(null);
                a aVar3 = new a(textClassifier, this.f69400e, null);
                this.f69396a = null;
                this.f69397b = null;
                this.f69398c = 3;
                objM6185d = C4076S0.m6185d(200L, aVar3, this);
                if (objM6185d == enumC18475a) {
                    return objM6185d;
                }
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            interfaceC8346a2 = interfaceC8346a;
            interfaceC8346a2.mo10874b(null);
            throw th;
        }
    }
}
