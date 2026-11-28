package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p377S.InterfaceC5555R0;
import p389Sb.C6058g6;
import p389Sb.C6191z5;
import p559b1.C9743d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0336v implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1178a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f1179b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f1180c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1181d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1182e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1183f;

    public /* synthetic */ C0336v(C0280C c0280c, InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0, C9743d c9743d, InterfaceC21222a interfaceC21222a, int i10) {
        this.f1181d = c0280c;
        this.f1179b = interfaceC4280i;
        this.f1182e = interfaceC5555R0;
        this.f1183f = c9743d;
        this.f1180c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1178a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(24577);
                C9743d c9743d = (C9743d) this.f1183f;
                InterfaceC21222a interfaceC21222a = this.f1180c;
                ((C0280C) this.f1181d).m529c(this.f1179b, (InterfaceC5555R0) this.f1182e, c9743d, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(49);
                String str = (String) this.f1182e;
                String str2 = (String) this.f1183f;
                InterfaceC21222a interfaceC21222a2 = this.f1180c;
                C6058g6.m8407a(this.f1179b, (C6191z5) this.f1181d, str, str2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C0336v(InterfaceC4280i interfaceC4280i, C6191z5 c6191z5, String str, String str2, InterfaceC21222a interfaceC21222a, int i10) {
        this.f1179b = interfaceC4280i;
        this.f1181d = c6191z5;
        this.f1182e = str;
        this.f1183f = str2;
        this.f1180c = interfaceC21222a;
    }
}
