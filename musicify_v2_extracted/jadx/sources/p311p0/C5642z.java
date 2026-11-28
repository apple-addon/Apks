package p311p0;

import Q7.f;
import Zj.c;
import android.app.RemoteAction;
import android.content.Context;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.Unit;
import p046c0.d;
import p068d0.a;
import p090e0.h;
import p108ei.e;
import p308oi.l;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p507z1.W;

/* JADX INFO: renamed from: p0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5642z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f67743a = new E1(new f(5));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C5641y f67744b = new C5641y();

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(a aVar, Context context, boolean z10, CharSequence charSequence, W w, InterfaceC5635s interfaceC5635s, l<? super a, Unit> lVar) {
        TextClassification textClassification;
        if (charSequence == null || w == null || interfaceC5635s == null || !(interfaceC5635s instanceof C5640x)) {
            lVar.invoke(aVar);
            if (charSequence == null || w == null) {
                return;
            }
            d.a(aVar, context, z10, charSequence, w.f86329a);
            return;
        }
        C5640x c5640x = (C5640x) interfaceC5635s;
        c cVar = c5640x.f67737e;
        TextClassification textClassification2 = null;
        if (cVar.f()) {
            e0 e0Var = (e0) c5640x.f67739g.getValue();
            if (e0Var != null) {
                if (W.c(w.f86329a, e0Var.f67594b) && kotlin.jvm.internal.l.c(charSequence, e0Var.f67593a)) {
                    textClassification = e0Var.f67595c;
                } else {
                    textClassification = null;
                }
            } else {
                textClassification = null;
            }
            cVar.b(null);
            textClassification2 = textClassification;
        }
        if (textClassification2 == null) {
            lVar.invoke(aVar);
        } else {
            boolean zIsEmpty = textClassification2.getActions().isEmpty();
            Object obj = c5640x.f67740h;
            if (!zIsEmpty) {
                aVar.f56508a.g(new h(obj, textClassification2, 0));
            } else if ((textClassification2.getIcon() != null || !TextUtils.isEmpty(textClassification2.getLabel())) && (textClassification2.getIntent() != null || textClassification2.getOnClickListener() != null)) {
                aVar.f56508a.g(new h(obj, textClassification2, -1));
            }
            lVar.invoke(aVar);
            List<RemoteAction> actions = textClassification2.getActions();
            int size = actions.size();
            for (int i10 = 0; i10 < size; i10++) {
                actions.get(i10);
                if (i10 > 0) {
                    aVar.f56508a.g(new h(obj, textClassification2, i10));
                }
            }
        }
        d.a(aVar, context, z10, charSequence, w.f86329a);
    }

    public static final InterfaceC5635s b(C c10, G1.c cVar, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(430530635);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        e eVar = (e) interfaceC6988n.y(f67743a);
        boolean zO = interfaceC6988n.O(eVar) | interfaceC6988n.O(context) | interfaceC6988n.O(cVar);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            f67744b.getClass();
            objA = new C5640x(eVar, context, c10, cVar);
            interfaceC6988n.t(objA);
        }
        InterfaceC5635s interfaceC5635s = (InterfaceC5635s) objA;
        interfaceC6988n.J();
        return interfaceC5635s;
    }
}
