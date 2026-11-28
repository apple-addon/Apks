package la;

import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: la.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20191S implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20227d f65359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f65361c;

    public /* synthetic */ C20191S(C20227d c20227d, String str, int i10) {
        this.f65359a = c20227d;
        this.f65360b = str;
        this.f65361c = i10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        num.getClass();
        List list = (List) obj2;
        C19981l.m26525g(list, "list");
        C19981l.m26525g((ClickEvent.ClickTargetType) obj3, "<unused var>");
        this.f65359a.f65533h.mo3070k("FEATURED_CONTENT", this.f65360b, list, Integer.valueOf(this.f65361c), num);
        return Unit.f64582a;
    }
}
