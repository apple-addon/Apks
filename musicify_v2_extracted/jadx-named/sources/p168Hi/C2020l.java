package p168Hi;

import bi.C10083v;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p782nj.C20908w;
import p803oi.InterfaceC21222a;
import p980yi.C25499y;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Hi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2020l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6575a;

    /* JADX INFO: renamed from: b */
    public final Object f6576b;

    public /* synthetic */ C2020l(Object obj, int i10) {
        this.f6575a = i10;
        this.f6576b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6575a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Scope for type parameter ");
                C2021m c2021m = (C2021m) this.f6576b;
                sb2.append(c2021m.f6577a.m24185e());
                return C20908w.a.m27465a(sb2.toString(), c2021m.f6578b.getUpperBounds());
            default:
                C25499y.a aVar = (C25499y.a) this.f6576b;
                aVar.getClass();
                InterfaceC23823l<Object>[] interfaceC23823lArr = C25499y.a.f87704n;
                InterfaceC23823l<Object> interfaceC23823l = interfaceC23823lArr[13];
                Object objInvoke = aVar.f87714l.invoke();
                C19981l.m26524f(objInvoke, "getValue(...)");
                InterfaceC23823l<Object> interfaceC23823l2 = interfaceC23823lArr[14];
                Object objInvoke2 = aVar.f87715m.invoke();
                C19981l.m26524f(objInvoke2, "getValue(...)");
                return C10083v.m14465u0((Collection) objInvoke2, (Collection) objInvoke);
        }
    }
}
