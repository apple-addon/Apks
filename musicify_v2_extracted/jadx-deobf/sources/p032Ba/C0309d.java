package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import kotlin.Unit;
import mh.C20704w;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p730k7.C19684b;
import p730k7.C19689g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0309d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1073b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1074c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1075d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1076e;

    public /* synthetic */ C0309d(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f1072a = i11;
        this.f1073b = obj;
        this.f1074c = obj2;
        this.f1075d = obj3;
        this.f1076e = obj4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1072a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(3079);
                ArrayList arrayList = (ArrayList) this.f1076e;
                ((C0280C) this.f1073b).m534h((InterfaceC25623t0) this.f1074c, (C0326l0) this.f1075d, arrayList, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(385);
                C20704w c20704w = (C20704w) this.f1074c;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C19684b.m26267a((C19689g) this.f1073b, c20704w, (C3932d) this.f1075d, (InterfaceC21222a) this.f1076e, aVar, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
