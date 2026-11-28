package p480X2;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p930wa.C24580N0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X2.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7591B implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25840a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f25841b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f25842c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f25843d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f25844e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f25845f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f25846g;

    public /* synthetic */ C7591B(int i10, int i11, String str, ArrayList arrayList, List list, InterfaceC21222a interfaceC21222a) {
        this.f25841b = str;
        this.f25844e = arrayList;
        this.f25842c = i10;
        this.f25845f = list;
        this.f25846g = interfaceC21222a;
        this.f25843d = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25840a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f25843d | 1);
                InterfaceC7594E interfaceC7594E = (InterfaceC7594E) this.f25844e;
                int i10 = this.f25842c;
                C7603f c7603f = (C7603f) this.f25846g;
                C7593D.m10094b(interfaceC7594E, this.f25841b, (InterfaceC7616s) this.f25845f, i10, c7603f, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f25843d | 1);
                ArrayList arrayList = (ArrayList) this.f25844e;
                List list = (List) this.f25845f;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f25846g;
                String str = this.f25841b;
                C24580N0.m30661a(this.f25842c, iM16738m2, str, arrayList, list, interfaceC21222a, (InterfaceC25604n) obj);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C7591B(InterfaceC7594E interfaceC7594E, String str, InterfaceC7616s interfaceC7616s, int i10, C7603f c7603f, int i11) {
        this.f25844e = interfaceC7594E;
        this.f25841b = str;
        this.f25845f = interfaceC7616s;
        this.f25842c = i10;
        this.f25846g = c7603f;
        this.f25843d = i11;
    }
}
