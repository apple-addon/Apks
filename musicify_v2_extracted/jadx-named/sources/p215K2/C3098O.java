package p215K2;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p398T0.C6228J;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: K2.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3098O extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10051b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3098O(Object obj, int i10) {
        super(0);
        this.f10050a = i10;
        this.f10051b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f10050a) {
            case 0:
                Object obj = C3099P.f10053e;
                File file = (File) this.f10051b;
                synchronized (obj) {
                    C3099P.f10052d.remove(file.getAbsolutePath());
                }
                return Unit.f64582a;
            default:
                ((C6228J) this.f10051b).m8512t2();
                return Unit.f64582a;
        }
    }
}
