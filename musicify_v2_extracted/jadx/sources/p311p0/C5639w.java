package p311p0;

import Nj.C1727u0;
import Zj.c;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p507z1.W;

/* JADX INFO: renamed from: p0.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", l = {BR.secondaryLabelColor, BR.hasProfile}, m = "invokeSuspend", v = 1)
public final class C5639w extends i implements p<TextClassifier, Continuation<? super W>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f67723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C5640x f67724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f67725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f67726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f67728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CharSequence f67729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f67730h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C5640x f67731j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5639w(long j10, CharSequence charSequence, Continuation continuation, C5640x c5640x) {
        super(2, continuation);
        this.f67729g = charSequence;
        this.f67730h = j10;
        this.f67731j = c5640x;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5639w c5639w = new C5639w(this.f67730h, this.f67729g, continuation, this.f67731j);
        c5639w.f67728f = obj;
        return c5639w;
    }

    @Override // p308oi.p
    public final Object invoke(TextClassifier textClassifier, Continuation<? super W> continuation) {
        return ((C5639w) create(textClassifier, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        long j10;
        c cVar;
        TextSelection textSelection;
        C5640x c5640x;
        CharSequence charSequence;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67727e;
        if (i10 == 0) {
            r.b(obj);
            TextClassifier textClassifier = (TextClassifier) this.f67728f;
            long j11 = this.f67730h;
            int iG = W.g(j11);
            int iF = W.f(j11);
            CharSequence charSequence2 = this.f67729g;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, iG, iF);
            C5640x c5640x2 = this.f67731j;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(c5640x2.e());
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jD = C1727u0.d(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            if (i11 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.f67726d = jD;
                this.f67727e = 2;
                if (C5640x.d(this.f67731j, this.f67729g, jD, textClassifier, this) != aVar) {
                    j10 = jD;
                }
            } else {
                this.f67728f = textSelectionSuggestSelection;
                cVar = c5640x2.f67737e;
                this.f67723a = cVar;
                this.f67724b = c5640x2;
                this.f67725c = charSequence2;
                this.f67726d = jD;
                this.f67727e = 1;
                if (cVar.a(this) != aVar) {
                    textSelection = textSelectionSuggestSelection;
                    c5640x = c5640x2;
                    charSequence = charSequence2;
                    j10 = jD;
                    TextClassification textClassification = textSelection.getTextClassification();
                    l.d(textClassification);
                    c5640x.f67739g.setValue(new e0(charSequence, j10, textClassification));
                    Unit unit = Unit.f62964a;
                }
            }
            return aVar;
        }
        if (i10 == 1) {
            j10 = this.f67726d;
            charSequence = this.f67725c;
            c5640x = this.f67724b;
            cVar = this.f67723a;
            textSelection = (TextSelection) this.f67728f;
            r.b(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                l.d(textClassification2);
                c5640x.f67739g.setValue(new e0(charSequence, j10, textClassification2));
                Unit unit2 = Unit.f62964a;
            } finally {
                cVar.b(null);
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f67726d;
            r.b(obj);
        }
        return new W(j10);
    }
}
