package p311p0;

import Nj.G;
import Nj.S0;
import android.content.Context;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: p0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", l = {BR.secondaryLabelColor, BR.lineText, BR.maskCornerRadiusBottom}, m = "invokeSuspend", v = 1)
public final class C5638v extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f67713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C5640x f67714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5640x f67716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f67717e;

    /* JADX INFO: renamed from: p0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", l = {BR.maskCornerRadiusTop}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextClassifier f67719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f67720c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(TextClassifier textClassifier, p<? super TextClassifier, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67719b = textClassifier;
            this.f67720c = (i) pVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f67719b, this.f67720c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<Object> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f67718a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            TextClassifier textClassifier = this.f67719b;
            if (textClassifier == null) {
                return null;
            }
            this.f67718a = 1;
            Object objInvoke = this.f67720c.invoke(textClassifier, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    /* JADX INFO: renamed from: p0.v$b */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", f = "PlatformSelectionBehaviors.android.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super TextClassifier>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5640x f67721a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5640x c5640x, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f67721a = c5640x;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f67721a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super TextClassifier> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            C5640x c5640x = this.f67721a;
            Context context = c5640x.f67734b;
            C c10 = c5640x.f67735c;
            TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
            int i10 = f0.f67601a[c10.ordinal()];
            if (i10 == 1) {
                str = "edittext";
            } else {
                if (i10 != 2) {
                    throw new n();
                }
                str = "textview";
            }
            TextClassifier textClassifierCreateTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
            c5640x.f67738f = textClassifierCreateTextClassificationSession;
            return textClassifierCreateTextClassificationSession;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5638v(C5640x c5640x, p<? super TextClassifier, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super C5638v> continuation) {
        super(2, continuation);
        this.f67716d = c5640x;
        this.f67717e = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5638v(this.f67716d, this.f67717e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((C5638v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v8, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C5640x c5640x;
        Zj.a aVar;
        Zj.a aVar2;
        TextClassifier textClassifier;
        Object objD;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f67715c;
        try {
            if (i10 == 0) {
                r.b(obj);
                c5640x = this.f67716d;
                aVar = c5640x.f67737e;
                this.f67713a = aVar;
                this.f67714b = c5640x;
                this.f67715c = 1;
                if (aVar.a(this) != aVar3) {
                }
                return aVar3;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                aVar2 = this.f67713a;
                try {
                    r.b(obj);
                    textClassifier = (TextClassifier) obj;
                    aVar = aVar2;
                    aVar.b(null);
                    a aVar4 = new a(textClassifier, this.f67717e, null);
                    this.f67713a = null;
                    this.f67714b = null;
                    this.f67715c = 3;
                    objD = S0.d(200L, aVar4, this);
                    if (objD == aVar3) {
                        return aVar3;
                    }
                    return objD;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.b(null);
                    throw th;
                }
            }
            c5640x = this.f67714b;
            Zj.a aVar5 = this.f67713a;
            r.b(obj);
            aVar = aVar5;
            textClassifier = c5640x.f67738f;
            if (textClassifier == null || textClassifier.isDestroyed()) {
                b bVar = new b(c5640x, null);
                this.f67713a = aVar;
                this.f67714b = null;
                this.f67715c = 2;
                Object objD2 = S0.d(300L, bVar, this);
                if (objD2 != aVar3) {
                    aVar2 = aVar;
                    obj = objD2;
                    textClassifier = (TextClassifier) obj;
                    aVar = aVar2;
                    aVar.b(null);
                    a aVar6 = new a(textClassifier, this.f67717e, null);
                    this.f67713a = null;
                    this.f67714b = null;
                    this.f67715c = 3;
                    objD = S0.d(200L, aVar6, this);
                    if (objD == aVar3) {
                        return objD;
                    }
                }
            } else {
                aVar.b(null);
                a aVar7 = new a(textClassifier, this.f67717e, null);
                this.f67713a = null;
                this.f67714b = null;
                this.f67715c = 3;
                objD = S0.d(200L, aVar7, this);
                if (objD == aVar3) {
                    return objD;
                }
            }
            return aVar3;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            aVar2.b(null);
            throw th;
        }
    }
}
