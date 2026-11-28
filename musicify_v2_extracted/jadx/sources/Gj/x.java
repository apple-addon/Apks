package Gj;

import com.apple.android.music.library3.C3716v0;
import com.apple.android.music.library3.H;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5572a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5573b;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5572a) {
            case 0:
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iP = A.P(DelimitedRangesSequence, (char[]) this.f5573b, iIntValue, false);
                if (iP < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iP), 1);
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                C3716v0.g((H) this.f5573b, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ x(char[] cArr) {
        this.f5573b = cArr;
    }
}
