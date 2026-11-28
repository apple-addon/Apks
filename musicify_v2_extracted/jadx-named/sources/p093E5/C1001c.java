package p093E5;

import android.view.inputmethod.ExtractedText;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import fi.EnumC18475a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p114F5.C1284f;
import p149Gj.C1708A;
import p355Qj.C4870j;
import p355Qj.EnumC4889s0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p371Re.InterfaceC5193Q;
import p376Rj.C5511z;
import p436Uj.C6868C;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p985z1.C25664W;

/* JADX INFO: renamed from: E5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1001c implements InterfaceC4893u0, InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static long f3200b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f3201c = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3202a;

    public /* synthetic */ C1001c(int i10) {
        this.f3202a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static final ExtractedText m1721c(C0952L c0952l) {
        ExtractedText extractedText = new ExtractedText();
        String str = c0952l.f3074a.f88265b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = c0952l.f3075b;
        extractedText.selectionStart = C25664W.m31991g(j10);
        extractedText.selectionEnd = C25664W.m31990f(j10);
        extractedText.flags = !C1708A.m2850G(c0952l.f3074a.f88265b, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m1722d(InterfaceC18310e interfaceC18310e, Object obj, Object obj2, InterfaceC21237p interfaceC21237p, Continuation frame) {
        Object objInvoke;
        Object objM9239c = C6868C.m9239c(interfaceC18310e, obj2);
        try {
            C5511z c5511z = new C5511z(frame, interfaceC18310e);
            if (interfaceC21237p == null) {
                objInvoke = C12957W.m16700e(interfaceC21237p, obj, c5511z);
            } else {
                C19968J.m26506d(2, interfaceC21237p);
                objInvoke = interfaceC21237p.invoke(obj, c5511z);
            }
            C6868C.m9237a(interfaceC18310e, objM9239c);
            if (objInvoke == EnumC18475a.COROUTINE_SUSPENDED) {
                C19981l.m26525g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th2) {
            C6868C.m9237a(interfaceC18310e, objM9239c);
            throw th2;
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3202a) {
            case 4:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21018f());
            default:
                return Boolean.valueOf(((InterfaceC17242r5) C17249s5.f55324b.get()).mo21674e());
        }
    }

    @Override // p355Qj.InterfaceC4893u0
    /* JADX INFO: renamed from: b */
    public InterfaceC4864g mo1723b(InterfaceC4899x0 interfaceC4899x0) {
        return new C4870j(EnumC4889s0.START);
    }

    public String toString() {
        switch (this.f3202a) {
            case 3:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public C1001c() {
        this.f3202a = 0;
        C1284f.f3901a.getClass();
        C1284f.m2243a();
    }
}
