package p980yi;

import ai.C8535l;
import ai.C8537n;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.library3.C12969b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23572d0;
import vi.C23829r;
import vi.EnumC23830s;

/* JADX INFO: renamed from: yi.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25463c0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25467e0 f87621a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a f87622b;

    public C25463c0(C25467e0 c25467e0, InterfaceC21222a interfaceC21222a) {
        this.f87621a = c25467e0;
        this.f87622b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C23829r c23829r;
        C25467e0 c25467e0 = this.f87621a;
        List<InterfaceC23572d0> listMo25158y = c25467e0.f87629a.mo25158y();
        if (listMo25158y.isEmpty()) {
            return C10085x.f36819a;
        }
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.PUBLICATION, new C12969b0(c25467e0, 2));
        List<InterfaceC23572d0> list = listMo25158y;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) obj;
            if (interfaceC23572d0.mo29882b()) {
                c23829r = C23829r.f79651c;
            } else {
                AbstractC23607z type = interfaceC23572d0.getType();
                C19981l.m26524f(type, "getType(...)");
                C25467e0 c25467e1 = new C25467e0(type, this.f87622b != null ? new C25465d0(c25467e0, i10, interfaceC8534kM11030a) : null);
                int i12 = C25467e0.a.f87633a[interfaceC23572d0.mo29883c().ordinal()];
                if (i12 == 1) {
                    c23829r = new C23829r(EnumC23830s.INVARIANT, c25467e1);
                } else if (i12 == 2) {
                    c23829r = new C23829r(EnumC23830s.f79655IN, c25467e1);
                } else {
                    if (i12 != 3) {
                        throw new C8537n();
                    }
                    c23829r = new C23829r(EnumC23830s.OUT, c25467e1);
                }
            }
            arrayList.add(c23829r);
            i10 = i11;
        }
        return arrayList;
    }
}
