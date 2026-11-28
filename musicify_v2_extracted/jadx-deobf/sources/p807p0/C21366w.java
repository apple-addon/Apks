package p807p0;

import ai.C8541r;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p537Zj.C8348c;
import p803oi.InterfaceC21237p;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {C13449BR.secondaryLabelColor, C13449BR.hasProfile}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21366w extends AbstractC18781i implements InterfaceC21237p<TextClassifier, Continuation<? super C25664W>, Object> {

    /* JADX INFO: renamed from: a */
    public C8348c f69406a;

    /* JADX INFO: renamed from: b */
    public C21368x f69407b;

    /* JADX INFO: renamed from: c */
    public CharSequence f69408c;

    /* JADX INFO: renamed from: d */
    public long f69409d;

    /* JADX INFO: renamed from: e */
    public int f69410e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f69411f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ CharSequence f69412g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f69413h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C21368x f69414j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21366w(long j10, CharSequence charSequence, Continuation continuation, C21368x c21368x) {
        super(2, continuation);
        this.f69412g = charSequence;
        this.f69413h = j10;
        this.f69414j = c21368x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21366w c21366w = new C21366w(this.f69413h, this.f69412g, continuation, this.f69414j);
        c21366w.f69411f = obj;
        return c21366w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(TextClassifier textClassifier, Continuation<? super C25664W> continuation) {
        return ((C21366w) create(textClassifier, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        long j10;
        C8348c c8348c;
        TextSelection textSelection;
        C21368x c21368x;
        CharSequence charSequence;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69410e;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            TextClassifier textClassifier = (TextClassifier) this.f69411f;
            long j11 = this.f69413h;
            int iM31991g = C25664W.m31991g(j11);
            int iM31990f = C25664W.m31990f(j11);
            CharSequence charSequence2 = this.f69412g;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, iM31991g, iM31990f);
            C21368x c21368x2 = this.f69414j;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(c21368x2.m28135e());
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jM6260d = C4130u0.m6260d(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            if (i11 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.f69409d = jM6260d;
                this.f69410e = 2;
                if (C21368x.m28134d(this.f69414j, this.f69412g, jM6260d, textClassifier, this) != enumC18475a) {
                    j10 = jM6260d;
                }
            } else {
                this.f69411f = textSelectionSuggestSelection;
                c8348c = c21368x2.f69420e;
                this.f69406a = c8348c;
                this.f69407b = c21368x2;
                this.f69408c = charSequence2;
                this.f69409d = jM6260d;
                this.f69410e = 1;
                if (c8348c.mo10873a(this) != enumC18475a) {
                    textSelection = textSelectionSuggestSelection;
                    c21368x = c21368x2;
                    charSequence = charSequence2;
                    j10 = jM6260d;
                    TextClassification textClassification = textSelection.getTextClassification();
                    C19981l.m26522d(textClassification);
                    c21368x.f69422g.setValue(new C21331e0(charSequence, j10, textClassification));
                    Unit unit = Unit.f64582a;
                }
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            j10 = this.f69409d;
            charSequence = this.f69408c;
            c21368x = this.f69407b;
            c8348c = this.f69406a;
            textSelection = (TextSelection) this.f69411f;
            C8541r.m11034b(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                C19981l.m26522d(textClassification2);
                c21368x.f69422g.setValue(new C21331e0(charSequence, j10, textClassification2));
                Unit unit2 = Unit.f64582a;
            } finally {
                c8348c.mo10874b(null);
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f69409d;
            C8541r.m11034b(obj);
        }
        return new C25664W(j10);
    }
}
