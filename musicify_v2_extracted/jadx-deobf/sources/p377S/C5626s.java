package p377S;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p581cb.C10222b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5626s implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19084a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f19085b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19086c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f19087d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19088e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC8529f f19089f;

    public /* synthetic */ C5626s(InterfaceC4280i interfaceC4280i, C4276e c4276e, C1852h c1852h, int i10, int i11) {
        this.f19085b = interfaceC4280i;
        this.f19088e = c4276e;
        this.f19089f = c1852h;
        this.f19086c = i10;
        this.f19087d = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19084a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f19086c | 1);
                C1852h c1852h = (C1852h) this.f19089f;
                C5632u.m8234a(this.f19085b, (C4276e) this.f19088e, c1852h, (InterfaceC25604n) obj, iM16738m, this.f19087d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f19086c | 1);
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f19089f;
                C10222b0.m14726c((InterfaceC21222a) this.f19088e, this.f19085b, interfaceC21222a, (InterfaceC25604n) obj, iM16738m2, this.f19087d);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C5626s(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a2, int i10, int i11) {
        this.f19088e = interfaceC21222a;
        this.f19085b = interfaceC4280i;
        this.f19089f = interfaceC21222a2;
        this.f19086c = i10;
        this.f19087d = i11;
    }
}
