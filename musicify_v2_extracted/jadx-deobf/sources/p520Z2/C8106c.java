package p520Z2;

import android.widget.RemoteViews;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p480X2.InterfaceC7616s;
import p558b0.C9683h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: Z2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8106c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28125b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28126c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f28127d;

    public /* synthetic */ C8106c(int i10, int i11, Object obj, Object obj2) {
        this.f28124a = i11;
        this.f28126c = obj;
        this.f28127d = obj2;
        this.f28125b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28124a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f28125b | 1);
                C8115f.m10637b((RemoteViews) this.f28126c, (InterfaceC7616s) this.f28127d, (InterfaceC25604n) obj, iM16738m);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iM16738m2 = C13017o.m16738m(this.f28125b | 1);
                C9683h.m14024a((C25672c) this.f28126c, (List) this.f28127d, (InterfaceC25604n) obj, iM16738m2);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) this.f28126c).f65533h.mo3070k("TOP_SONGS", (String) this.f28127d, list, Integer.valueOf(this.f28125b), num);
                break;
        }
        return Unit.f64582a;
    }
}
