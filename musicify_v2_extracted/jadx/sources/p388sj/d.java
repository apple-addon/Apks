package p388sj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Hi.U;
import Mi.c;
import Yi.b;
import p151gj.g;
import p308oi.a;
import p348qj.F;
import p503yi.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f75713b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f75712a = i10;
        this.f75713b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f75712a) {
            case 0:
                j jVar = (j) this.f75713b;
                b bVar = jVar.f75733e;
                if ((bVar.f27052c & 4) == 4) {
                    InterfaceC1075h interfaceC1075hG = jVar.U().g(F.b(jVar.f75739x.f74462b, bVar.f27058f), c.FROM_DESERIALIZATION);
                    if (interfaceC1075hG instanceof InterfaceC1072e) {
                        return (InterfaceC1072e) interfaceC1075hG;
                    }
                }
                return null;
            default:
                a0.b bVar2 = (a0.b) this.f75713b;
                U getter = bVar2.w().r().getGetter();
                return getter == null ? g.c(bVar2.w().r(), Fi.g.a.f4448a) : getter;
        }
    }
}
