package p424U5;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4746e;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: U5.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6663x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22448c;

    public /* synthetic */ C6663x(Object obj, int i10, Object obj2) {
        this.f22446a = i10;
        this.f22447b = obj;
        this.f22448c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        InterfaceC21222a<Unit> interfaceC21222a;
        Object obj2 = this.f22448c;
        Object obj3 = this.f22447b;
        switch (this.f22446a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6664y) obj3).f22450b.insert(_connection, (C6661v) obj2);
                break;
            default:
                int i10 = LibraryComposeContentFragment.f45610U;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                libraryComposeContentFragment.getClass();
                C13332c.m16937h(libraryComposeContentFragment, clickTargetType, clickActionType, "Close", null, null, null, null, (String) obj, null, 512);
                C4746e c4746e = (C4746e) ((InterfaceC25623t0) obj2).getValue();
                if (c4746e != null && (interfaceC21222a = c4746e.f15901h) != null) {
                    interfaceC21222a.invoke();
                }
                break;
        }
        return Unit.f64582a;
    }
}
