package p212K;

import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p235L1.C3439i;
import p282N8.C3932d;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p389Sb.C5867G2;
import p419U0.C6544d;
import p438V0.InterfaceC6991f0;
import p507Y9.C7955f;
import p507Y9.C7958i;
import p648g0.C18596b;
import p682i0.InterfaceC19036h;
import p786o1.C20962H;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24116i6;
import p941x0.C24774F;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: K.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3061x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9936a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9937b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9938c;

    public /* synthetic */ C3061x(Object obj, int i10, Object obj2) {
        this.f9936a = i10;
        this.f9937b = obj;
        this.f9938c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f9936a) {
            case 0:
                C3064y c3064y = (C3064y) this.f9937b;
                InterfaceC6991f0 interfaceC6991f0 = c3064y.f9952T;
                C20962H c20962h = (C20962H) this.f9938c;
                c3064y.f9957Y = interfaceC6991f0.mo4869a(c20962h.f68192a.mo10050c(), c20962h.getLayoutDirection(), c20962h);
                return Unit.f64582a;
            case 1:
                C7955f c7955f = (C7955f) this.f9937b;
                String str = c7955f.f27185a;
                Iterator it = c7955f.f27187c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21233l) this.f9938c).invoke((MediaPlayerController.Listener) it.next());
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC21233l) this.f9937b).invoke((String) ((InterfaceC25623t0) this.f9938c).getValue());
                return Unit.f64582a;
            case 3:
                C18596b c18596b = (C18596b) this.f9937b;
                C7958i c7958i = c18596b.f59949g;
                C5867G2 c5867g2 = new C5867G2(c18596b, 3, (InterfaceC19036h) this.f9938c);
                C19964F c19964f = new C19964F();
                c18596b.f59947e.m5563c("positioner", c7958i, new C3439i(c19964f, 4, c5867g2));
                T t9 = c19964f.f64587a;
                if (t9 != 0) {
                    return (C6544d) t9;
                }
                C19981l.m26531m("result");
                throw null;
            case 4:
                C3932d c3932d = (C3932d) this.f9937b;
                if (c3932d != null) {
                    c3932d.m6037j((String) this.f9938c);
                }
                return Unit.f64582a;
            default:
                C4101g.m6221c((InterfaceC4052G) this.f9937b, null, null, new C24774F((C24116i6) this.f9938c, null), 3);
                return Boolean.TRUE;
        }
    }
}
