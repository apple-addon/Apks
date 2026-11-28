package p446w0;

import H0.i;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6433j4 implements q<e6, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79287a;

    public C6433j4(String str) {
        this.f79287a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(e6 e6Var, InterfaceC6988n interfaceC6988n, Integer num) {
        e6 e6Var2 = e6Var;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(e6Var2) : interfaceC6988n2.C(e6Var2) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            c6.a(e6Var2, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, i.c(-999924215, true, new C6426i4(this.f79287a), interfaceC6988n2), interfaceC6988n2, (iIntValue & 14) | C.ENCODING_PCM_32BIT);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
