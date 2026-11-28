package Sb;

import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: Sb.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2211i2 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f20209a;

    public C2211i2(CharSequence charSequence) {
        this.f20209a = charSequence;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i iVarG = S.O0.g(ExtensionsKt.b(O0.i.a.f14365a, "preference_summary", interfaceC6988n2), E1.M.f(interfaceC6988n2, R.dimen.default_padding), E1.M.f(interfaceC6988n2, R.dimen.padding_8));
            p446w0.S5.c((C7015c) this.f20209a, iVarG, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 262136);
        }
        return Unit.f62964a;
    }
}
