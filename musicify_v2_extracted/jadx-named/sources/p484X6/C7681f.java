package p484X6;

import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.profiles.C14085d0;
import com.apple.android.music.profiles.C14087e0;
import java.util.ArrayList;
import kotlin.Unit;
import mh.C20704w;
import p029B7.C0258c;
import p149Gj.C1710a;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p912v7.C23681F;
import p912v7.C23703r;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: X6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7681f implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26223a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26224b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26225c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26226d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f26227e;

    public /* synthetic */ C7681f(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f26223a = i11;
        this.f26224b = obj;
        this.f26225c = obj2;
        this.f26226d = obj3;
        this.f26227e = obj4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f26223a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                String str = (String) this.f26224b;
                ArrayList arrayList = (ArrayList) this.f26226d;
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f26227e;
                C1710a.m2889c(str, (String) this.f26225c, arrayList, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C25672c c25672c = (C25672c) this.f26226d;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f26227e;
                C14087e0.m17629a((InterfaceC4280i.a) this.f26224b, (C14085d0) this.f26225c, c25672c, interfaceC21222a, (InterfaceC25604n) obj, iM16738m2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m3 = C13017o.m16738m(385);
                C23681F c23681f = (C23681F) this.f26224b;
                C20704w c20704w = (C20704w) this.f26227e;
                C23703r.m30064a(c23681f, (C11148b) this.f26225c, (C0258c) this.f26226d, c20704w, (InterfaceC25604n) obj, iM16738m3);
                break;
        }
        return Unit.f64582a;
    }
}
