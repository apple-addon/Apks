package p449Vb;

import android.icu.text.BreakIterator;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5068n;
import p377S.InterfaceC5579c0;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.C20535o;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p930wa.C24577M;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7119Y implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f24153a;

    public C7119Y(ArrayList arrayList) {
        this.f24153a = arrayList;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2;
        InterfaceC5579c0 FlowRow = interfaceC5579c0;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            for (String str : this.f24153a) {
                if (C24577M.f83790b.m2935a(str)) {
                    interfaceC25604n3.mo31810P(78768006);
                    C7118X.m9629f(str, interfaceC25604n3, 0);
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n2 = interfaceC25604n3;
                } else {
                    interfaceC25604n3.mo31810P(78841228);
                    C20535o c20535o = ExtensionsKt.f52459a;
                    Locale locale = Locale.getDefault();
                    C19981l.m26525g(locale, "locale");
                    ArrayList arrayList = new ArrayList();
                    BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                    wordInstance.setText(str);
                    int iFirst = wordInstance.first();
                    int next = wordInstance.next();
                    while (true) {
                        int i10 = next;
                        int i11 = iFirst;
                        iFirst = i10;
                        if (iFirst == -1) {
                            break;
                        }
                        String strSubstring = str.substring(i11, iFirst);
                        C19981l.m26524f(strSubstring, "substring(...)");
                        if (!arrayList.isEmpty() && iFirst == str.length() && strSubstring.length() == 1) {
                            String str2 = (String) C10083v.m14456l0(arrayList);
                            C10080s.m14410N(arrayList);
                            arrayList.add(str2 + strSubstring);
                        } else {
                            arrayList.add(strSubstring);
                        }
                        next = wordInstance.next();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                        C23995S5.m30325b((String) it.next(), null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36248b.m24823d(interfaceC25604n3), interfaceC25604n4, 0, 0, 131066);
                        interfaceC25604n3 = interfaceC25604n4;
                    }
                    interfaceC25604n2 = interfaceC25604n3;
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n3 = interfaceC25604n2;
            }
        }
        return Unit.f64582a;
    }
}
