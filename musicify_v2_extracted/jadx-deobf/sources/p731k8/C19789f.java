package p731k8;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: k8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19789f implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63966a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21238q f63967b;

    public /* synthetic */ C19789f(InterfaceC21238q interfaceC21238q, int i10) {
        this.f63966a = i10;
        this.f63967b = interfaceC21238q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f63966a;
        Integer num = (Integer) obj;
        num.intValue();
        List entitiesInShelf = (List) obj2;
        switch (i10) {
            case 0:
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                this.f63967b.invoke(num, entitiesInShelf, null);
                break;
            default:
                C19981l.m26525g(entitiesInShelf, "entities");
                this.f63967b.invoke(num, entitiesInShelf, null);
                break;
        }
        return Unit.f64582a;
    }
}
