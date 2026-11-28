package Sb;

import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Locale;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2197g2 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.a f20171a;

    public C2197g2(com.apple.android.music.settings2.model.b.a aVar) {
        this.f20171a = aVar;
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
            com.apple.android.music.settings2.model.b.a aVar = this.f20171a;
            if (aVar.f49935a.length() > 0) {
                O0.i.a aVar2 = O0.i.a.f14365a;
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                String str = aVar.f49935a;
                String upperCase = str.toUpperCase(locale);
                kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                O0.i iVarG = S.O0.g(ExtensionsKt.b(aVar2, "preference_category_".concat(upperCase), interfaceC6988n2), E1.M.f(interfaceC6988n2, R.dimen.default_padding), E1.M.f(interfaceC6988n2, R.dimen.padding_8));
                Locale locale2 = Locale.getDefault();
                kotlin.jvm.internal.l.f(locale2, "getDefault(...)");
                String upperCase2 = str.toUpperCase(locale2);
                kotlin.jvm.internal.l.f(upperCase2, "toUpperCase(...)");
                p446w0.S5.b(upperCase2, iVarG, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
            }
        }
        return Unit.f62964a;
    }
}
