package p411u1;

import F.B;
import Gj.A;
import V0.C2541g;
import V0.O;
import Z0.a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.l;
import org.xmlpull.v1.XmlPullParserException;
import p025b1.n;
import p025b1.o;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Z0.c a(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        TypedValue typedValueB;
        boolean z10;
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        Resources resources = (Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c);
        d dVar = (d) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29975e);
        synchronized (dVar) {
            typedValueB = dVar.f76396a.b(i10);
            z10 = true;
            if (typedValueB == null) {
                typedValueB = new TypedValue();
                resources.getValue(i10, typedValueB, true);
                B<TypedValue> b10 = dVar.f76396a;
                int iD = b10.d(i10);
                Object[] objArr = b10.f3641c;
                Object obj = objArr[iD];
                b10.f3640b[iD] = i10;
                objArr[iD] = typedValueB;
            }
        }
        CharSequence charSequence = typedValueB.string;
        if (charSequence == null || !A.H(charSequence, ".xml")) {
            interfaceC6988n.P(-1771643000);
            Object theme = context.getTheme();
            boolean zO = interfaceC6988n.O(charSequence);
            if ((((i11 & 14) ^ 6) <= 4 || !interfaceC6988n.e(i10)) && (i11 & 6) != 4) {
                z10 = false;
            }
            boolean zO2 = zO | z10 | interfaceC6988n.O(theme);
            Object objA = interfaceC6988n.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                try {
                    Drawable drawable = resources.getDrawable(i10, null);
                    l.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    objA = new C2541g(((BitmapDrawable) drawable).getBitmap());
                    interfaceC6988n.t(objA);
                } catch (Exception e10) {
                    throw new e("Error attempting to load resource: " + ((Object) charSequence), e10);
                }
            }
            a aVar = new a((O) objA);
            interfaceC6988n.J();
            return aVar;
        }
        interfaceC6988n.P(-1771798434);
        Resources.Theme theme2 = context.getTheme();
        int i12 = typedValueB.changingConfigurations;
        b bVar = (b) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29974d);
        b.C0833b c0833b = new b.C0833b(theme2, i10);
        WeakReference<b.a> weakReference = bVar.f76391a.get(c0833b);
        b.a aVarA = weakReference != null ? weakReference.get() : null;
        if (aVarA == null) {
            XmlResourceParser xml = resources.getXml(i10);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!l.c(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            aVarA = f.a(theme2, resources, xml, i12);
            bVar.f76391a.put(c0833b, new WeakReference<>(aVarA));
        }
        n nVarB = o.b(aVarA.f76392a, interfaceC6988n);
        interfaceC6988n.J();
        return nVarB;
    }
}
