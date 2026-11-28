package E5;

import E1.L;
import F5.f;
import Gj.A;
import Qj.C1835j;
import Qj.InterfaceC1832g;
import Qj.s0;
import Qj.u0;
import Qj.x0;
import Re.Q;
import Rj.z;
import Uj.C;
import android.view.inputmethod.ExtractedText;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p108ei.e;
import p308oi.p;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements u0, Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f3195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3196c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3197a;

    public /* synthetic */ c(int i10) {
        this.f3197a = i10;
    }

    public static final ExtractedText c(L l) {
        ExtractedText extractedText = new ExtractedText();
        String str = l.f3071a.f86347b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = l.f3072b;
        extractedText.selectionStart = W.g(j10);
        extractedText.selectionEnd = W.f(j10);
        extractedText.flags = !A.G(l.f3071a.f86347b, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final Object d(e eVar, Object obj, Object obj2, p pVar, Continuation frame) {
        Object objInvoke;
        Object objC = C.c(eVar, obj2);
        try {
            z zVar = new z(frame, eVar);
            if (pVar == null) {
                objInvoke = com.apple.android.music.library3.W.e(pVar, obj, zVar);
            } else {
                J.d(2, pVar);
                objInvoke = pVar.invoke(obj, zVar);
            }
            C.a(eVar, objC);
            if (objInvoke == p129fi.a.COROUTINE_SUSPENDED) {
                l.g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th2) {
            C.a(eVar, objC);
            throw th2;
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f3197a) {
            case 4:
                return Boolean.valueOf(((P5) L5.f53551b.get()).f());
            default:
                return Boolean.valueOf(((InterfaceC4683r5) C4690s5.f53879b.get()).e());
        }
    }

    @Override // Qj.u0
    public InterfaceC1832g b(x0 x0Var) {
        return new C1835j(s0.START);
    }

    public String toString() {
        switch (this.f3197a) {
            case 3:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public c() {
        this.f3197a = 0;
        f.f3888a.getClass();
        f.a();
    }
}
