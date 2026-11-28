package Vb;

import S.InterfaceC2052c0;
import android.icu.text.BreakIterator;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import p252m1.C5461o;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y implements p308oi.q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f23843a;

    public Y(ArrayList arrayList) {
        this.f23843a = arrayList;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2;
        InterfaceC2052c0 FlowRow = interfaceC2052c0;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            for (String str : this.f23843a) {
                if (p456wa.M.f81949b.a(str)) {
                    interfaceC6988n3.P(78768006);
                    X.f(str, interfaceC6988n3, 0);
                    interfaceC6988n3.J();
                    interfaceC6988n2 = interfaceC6988n3;
                } else {
                    interfaceC6988n3.P(78841228);
                    C5461o c5461o = ExtensionsKt.f51081a;
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.l.g(locale, "locale");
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
                        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                        if (!arrayList.isEmpty() && iFirst == str.length() && strSubstring.length() == 1) {
                            String str2 = (String) p042bi.v.l0(arrayList);
                            p042bi.s.N(arrayList);
                            arrayList.add(str2 + strSubstring);
                        } else {
                            arrayList.add(strSubstring);
                        }
                        next = wordInstance.next();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                        S5.b((String) it.next(), null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).f35699b.d(interfaceC6988n3), interfaceC6988n4, 0, 0, 131066);
                        interfaceC6988n3 = interfaceC6988n4;
                    }
                    interfaceC6988n2 = interfaceC6988n3;
                    interfaceC6988n2.J();
                }
                interfaceC6988n3 = interfaceC6988n2;
            }
        }
        return Unit.f62964a;
    }
}
