package p807p0;

import android.app.RemoteAction;
import android.content.Context;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p131G1.C1483c;
import p343Q7.C4747f;
import p537Zj.C8348c;
import p571c0.C10104d;
import p591d0.C18029a;
import p610e0.C18223h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21372z {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f69426a = new C25519E1(new C4747f(5));

    /* JADX INFO: renamed from: b */
    public static final C21370y f69427b = new C21370y();

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m28137a(C18029a c18029a, Context context, boolean z10, CharSequence charSequence, C25664W c25664w, InterfaceC21358s interfaceC21358s, InterfaceC21233l<? super C18029a, Unit> interfaceC21233l) {
        TextClassification textClassification;
        if (charSequence == null || c25664w == null || interfaceC21358s == null || !(interfaceC21358s instanceof C21368x)) {
            interfaceC21233l.invoke(c18029a);
            if (charSequence == null || c25664w == null) {
                return;
            }
            C10104d.m14491a(c18029a, context, z10, charSequence, c25664w.f88247a);
            return;
        }
        C21368x c21368x = (C21368x) interfaceC21358s;
        C8348c c8348c = c21368x.f69420e;
        TextClassification textClassification2 = null;
        if (c8348c.m10876f()) {
            C21331e0 c21331e0 = (C21331e0) c21368x.f69422g.getValue();
            if (c21331e0 != null) {
                if (C25664W.m31987c(c25664w.f88247a, c21331e0.f69274b) && C19981l.m26521c(charSequence, c21331e0.f69273a)) {
                    textClassification = c21331e0.f69275c;
                } else {
                    textClassification = null;
                }
            } else {
                textClassification = null;
            }
            c8348c.mo10874b(null);
            textClassification2 = textClassification;
        }
        if (textClassification2 == null) {
            interfaceC21233l.invoke(c18029a);
        } else {
            boolean zIsEmpty = textClassification2.getActions().isEmpty();
            Object obj = c21368x.f69423h;
            if (!zIsEmpty) {
                c18029a.f58005a.m2024g(new C18223h(obj, textClassification2, 0));
            } else if ((textClassification2.getIcon() != null || !TextUtils.isEmpty(textClassification2.getLabel())) && (textClassification2.getIntent() != null || textClassification2.getOnClickListener() != null)) {
                c18029a.f58005a.m2024g(new C18223h(obj, textClassification2, -1));
            }
            interfaceC21233l.invoke(c18029a);
            List<RemoteAction> actions = textClassification2.getActions();
            int size = actions.size();
            for (int i10 = 0; i10 < size; i10++) {
                actions.get(i10);
                if (i10 > 0) {
                    c18029a.f58005a.m2024g(new C18223h(obj, textClassification2, i10));
                }
            }
        }
        C10104d.m14491a(c18029a, context, z10, charSequence, c25664w.f88247a);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC21358s m28138b(EnumC21299C enumC21299C, C1483c c1483c, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(430530635);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        InterfaceC18310e interfaceC18310e = (InterfaceC18310e) interfaceC25604n.mo31835y(f69426a);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC18310e) | interfaceC25604n.mo31809O(context) | interfaceC25604n.mo31809O(c1483c);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            f69427b.getClass();
            objMo31795A = new C21368x(interfaceC18310e, context, enumC21299C, c1483c);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21358s interfaceC21358s = (InterfaceC21358s) objMo31795A;
        interfaceC25604n.mo31804J();
        return interfaceC21358s;
    }
}
