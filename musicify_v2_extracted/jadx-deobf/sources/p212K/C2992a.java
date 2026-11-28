package p212K;

import bi.C10076o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import p089E1.C0952L;
import p089E1.C0963X;
import p089E1.C0967b;
import p089E1.C0979n;
import p089E1.InterfaceC0975j;
import p149Gj.C1708A;
import p292Nj.C4130u0;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p398T0.InterfaceC6251o;
import p537Zj.C8348c;
import p558b0.C9641U0;
import p740l0.C20101t;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: K.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2992a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9686b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9687c;

    public /* synthetic */ C2992a(Object obj, int i10, Object obj2) {
        this.f9685a = i10;
        this.f9686b = obj;
        this.f9687c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10 = true;
        Object obj2 = this.f9687c;
        Object obj3 = this.f9686b;
        switch (this.f9685a) {
            case 0:
                ((InterfaceC4709k) obj3).mo6985a((InterfaceC4711m.a) obj2);
                return Unit.f64582a;
            case 1:
                C19961C c19961c = (C19961C) obj3;
                float fFloatValue = c19961c.f64584a - ((Float) obj).floatValue();
                c19961c.f64584a = fFloatValue;
                ((InterfaceC21233l) obj2).invoke(Float.valueOf(fFloatValue));
                return Unit.f64582a;
            case 2:
                ((C8348c.a) obj2).getClass();
                ((C8348c) obj3).mo10874b(null);
                return Unit.f64582a;
            case 3:
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) obj3;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
                ((InterfaceC6251o) obj2).mo8556x(false);
                return Unit.f64582a;
            default:
                C25672c c25672c = (C25672c) obj;
                C20101t c20101t = (C20101t) obj3;
                c20101t.getClass();
                if (c20101t.f64994V) {
                    C0963X c0963x = c20101t.f64993U.f34921e;
                    if (c0963x != null) {
                        List<? extends InterfaceC0975j> listM14390t = C10076o.m14390t(new C0979n(), new C0967b(c25672c, 1));
                        C9641U0 c9641u0 = c20101t.f64993U;
                        C0952L c0952lM1686a = c9641u0.f34920d.m1686a(listM14390t);
                        c0963x.m1683a(null, c0952lM1686a);
                        c9641u0.f34938v.invoke(c0952lM1686a);
                    } else {
                        C0952L c0952l = c20101t.f64992T;
                        String str = c0952l.f3074a.f88265b;
                        int i10 = C25664W.f88246c;
                        long j10 = c0952l.f3075b;
                        String string = C1708A.m2867X(str, (int) (j10 >> 32), (int) (j10 & 4294967295L), c25672c).toString();
                        int length = c25672c.f88265b.length() + ((int) (c20101t.f64992T.f3075b >> 32));
                        c20101t.f64993U.f34938v.invoke(new C0952L(4, C4130u0.m6260d(length, length), string));
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
