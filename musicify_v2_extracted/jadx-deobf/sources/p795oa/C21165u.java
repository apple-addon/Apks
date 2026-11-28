package p795oa;

import ai.InterfaceC8529f;
import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p757m1.C20472H;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: oa.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C21165u implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68901a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8529f f68902b;

    public /* synthetic */ C21165u(InterfaceC8529f interfaceC8529f, int i10) {
        this.f68901a = i10;
        this.f68902b = interfaceC8529f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f68901a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((InterfaceC21238q) this.f68902b).invoke(num, entitiesInShelf, new Bundle());
                break;
            default:
                ((C20472H) this.f68902b).invoke(obj);
                break;
        }
        return Unit.f64582a;
    }
}
