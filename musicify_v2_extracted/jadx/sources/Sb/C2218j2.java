package Sb;

import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2218j2 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f20253a;

    public C2218j2(CharSequence charSequence) {
        this.f20253a = charSequence;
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
            p446w0.S5.b(this.f20253a.toString(), iVarG, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
        }
        return Unit.f62964a;
    }
}
