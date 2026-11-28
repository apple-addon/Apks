package p446w0;

import B3.h;
import F9.f;
import Nj.K;
import O0.c;
import O0.i;
import S.C2062f1;
import S.C2076l;
import S1.C2115j;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3280f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: w0.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6492s1 implements InterfaceC6518w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6492s1 f79713a = new C6492s1();

    /* JADX INFO: renamed from: w0.s1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6525x f79714a;

        public a(C6525x c6525x) {
            this.f79714a = c6525x;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                String strL = h.l(interfaceC6988n2, R.string.m3c_dialog);
                C6525x c6525x = this.f79714a;
                i iVarR = C2062f1.r(c6525x.f79948b, C6442l.f79334a, 0.0f, C6442l.f79335b, 10);
                i.a aVar = i.a.f14365a;
                boolean zO = interfaceC6988n2.O(strL);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3280f0(strL, 1);
                    interfaceC6988n2.t(objA);
                }
                i iVarD1 = iVarR.d1(v.b(aVar, false, (l) objA));
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                int iK = interfaceC6988n2.K();
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = O0.h.c(iVarD1, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                    f.d(iK, interfaceC6988n2, iK, bVar);
                }
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                c6525x.f79950d.invoke(interfaceC6988n2, 0);
                interfaceC6988n2.u();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    @Override // p446w0.InterfaceC6518w
    public final void a(final C6525x c6525x, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1565826668);
        int i11 = (c6994qI.O(c6525x) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            C2115j.a(c6525x.f79947a, c6525x.f79949c, H0.i.c(1163527043, true, new a(c6525x), c6994qI), c6994qI, BR.showDescription);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c6525x, i10) { // from class: w0.r1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C6525x f79672b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C6525x c6525x2 = this.f79672b;
                    this.f79671a.a(c6525x2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
