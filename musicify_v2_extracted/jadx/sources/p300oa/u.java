package p300oa;

import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;
import p252m1.H;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f67227b;

    public /* synthetic */ u(InterfaceC2826f interfaceC2826f, int i10) {
        this.f67226a = i10;
        this.f67227b = interfaceC2826f;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f67226a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                l.g(entitiesInShelf, "entitiesInShelf");
                ((q) this.f67227b).invoke(num, entitiesInShelf, new Bundle());
                break;
            default:
                ((H) this.f67227b).invoke(obj);
                break;
        }
        return Unit.f62964a;
    }
}
