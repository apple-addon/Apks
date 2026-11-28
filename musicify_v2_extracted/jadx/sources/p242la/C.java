package p242la;

import Bd.c;
import C4.f;
import Ck.D;
import K.C1524b;
import U0.d;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.ui.modal.W;
import java.util.List;
import kotlin.Unit;
import p064ci.b;
import p221k8.C5175b1;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5328d f63490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<d> f63492c;

    public C(C5328d c5328d, String str, InterfaceC7000t0<d> interfaceC7000t0) {
        this.f63490a = c5328d;
        this.f63491b = str;
        this.f63492c = interfaceC7000t0;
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
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Ba.C c10 = Ba.C.f988a;
            interfaceC6988n2.P(1327459479);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new W(this.f63492c, 1);
                interfaceC6988n2.t(objA);
            }
            l lVar = (l) objA;
            interfaceC6988n2.J();
            float f10 = I.f63563a;
            interfaceC6988n2.P(929153768);
            C5328d c5328d = this.f63490a;
            InterfaceC7000t0 interfaceC7000t0J = f.j(c5328d, interfaceC6988n2);
            Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
            boolean z10 = this.f63491b != null;
            interfaceC6988n2.P(534050202);
            boolean zO = interfaceC6988n2.O(resources) | interfaceC6988n2.c(z10);
            Object objA2 = interfaceC6988n2.A();
            if (zO || objA2 == c0912a) {
                b bVarI = c.i();
                if (z10) {
                    String string = resources.getString(R.string.open_in_apple_classical);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    bVarI.add(new Ba.C.d(string, R.drawable.ic_navbar_classical, null, new C5175b1(lVar, 1), new D(interfaceC7000t0J, 6), 4));
                }
                String string2 = resources.getString(R.string.share);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                bVarI.add(new Ba.C.d(string2, R.drawable.ic_actionsheet_share, null, null, new C1524b(interfaceC7000t0J, 4), 12));
                objA2 = c.d(bVarI);
                interfaceC6988n2.t(objA2);
            }
            List<Ba.C.d> list = (List) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            interfaceC6988n2.P(1327465313);
            boolean zO2 = interfaceC6988n2.O(c5328d);
            Object objA3 = interfaceC6988n2.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new p035bb.b(c5328d, 4);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            c10.a(list, (a) objA3, null, null, interfaceC6988n2, 24576, 12);
        }
        return Unit.f62964a;
    }
}
