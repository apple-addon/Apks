package p221k8;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;

/* JADX INFO: renamed from: k8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5185f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f62353b;

    public /* synthetic */ C5185f(q qVar, int i10) {
        this.f62352a = i10;
        this.f62353b = qVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f62352a;
        Integer num = (Integer) obj;
        num.intValue();
        List entitiesInShelf = (List) obj2;
        switch (i10) {
            case 0:
                l.g(entitiesInShelf, "entitiesInShelf");
                this.f62353b.invoke(num, entitiesInShelf, null);
                break;
            default:
                l.g(entitiesInShelf, "entities");
                this.f62353b.invoke(num, entitiesInShelf, null);
                break;
        }
        return Unit.f62964a;
    }
}
