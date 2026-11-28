package U5;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: U5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2449x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22165c;

    public /* synthetic */ C2449x(Object obj, int i10, Object obj2) {
        this.f22163a = i10;
        this.f22164b = obj;
        this.f22165c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        p308oi.a<Unit> aVar;
        Object obj2 = this.f22165c;
        Object obj3 = this.f22164b;
        switch (this.f22163a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((y) obj3).f22167b.insert(_connection, (C2447v) obj2);
                break;
            default:
                int i10 = LibraryComposeContentFragment.f44381U;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                libraryComposeContentFragment.getClass();
                com.apple.android.music.metrics.c.h(libraryComposeContentFragment, clickTargetType, clickActionType, "Close", null, null, null, null, (String) obj, null, 512);
                Q7.e eVar = (Q7.e) ((InterfaceC7000t0) obj2).getValue();
                if (eVar != null && (aVar = eVar.f15705h) != null) {
                    aVar.invoke();
                }
                break;
        }
        return Unit.f62964a;
    }
}
