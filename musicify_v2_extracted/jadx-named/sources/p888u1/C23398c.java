package p888u1;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C19981l;
import org.xmlpull.v1.XmlPullParserException;
import p108F.C1175B;
import p149Gj.C1708A;
import p438V0.C6992g;
import p438V0.InterfaceC6969O;
import p518Z0.AbstractC8041c;
import p518Z0.C8039a;
import p559b1.C9753n;
import p559b1.C9754o;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: u1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23398c {
    /* JADX INFO: renamed from: a */
    public static final AbstractC8041c m29691a(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        TypedValue typedValueM2118b;
        boolean z10;
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        Resources resources = (Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        C23399d c23399d = (C23399d) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30412e);
        synchronized (c23399d) {
            typedValueM2118b = c23399d.f78142a.m2118b(i10);
            z10 = true;
            if (typedValueM2118b == null) {
                typedValueM2118b = new TypedValue();
                resources.getValue(i10, typedValueM2118b, true);
                C1175B<TypedValue> c1175b = c23399d.f78142a;
                int iM1997d = c1175b.m1997d(i10);
                Object[] objArr = c1175b.f3651c;
                Object obj = objArr[iM1997d];
                c1175b.f3650b[iM1997d] = i10;
                objArr[iM1997d] = typedValueM2118b;
            }
        }
        CharSequence charSequence = typedValueM2118b.string;
        if (charSequence == null || !C1708A.m2851H(charSequence, ".xml")) {
            interfaceC25604n.mo31810P(-1771643000);
            Object theme = context.getTheme();
            boolean zMo31809O = interfaceC25604n.mo31809O(charSequence);
            if ((((i11 & 14) ^ 6) <= 4 || !interfaceC25604n.mo31815e(i10)) && (i11 & 6) != 4) {
                z10 = false;
            }
            boolean zMo31809O2 = zMo31809O | z10 | interfaceC25604n.mo31809O(theme);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                try {
                    Drawable drawable = resources.getDrawable(i10, null);
                    C19981l.m26523e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    objMo31795A = new C6992g(((BitmapDrawable) drawable).getBitmap());
                    interfaceC25604n.mo31830t(objMo31795A);
                } catch (Exception e10) {
                    throw new C23400e("Error attempting to load resource: " + ((Object) charSequence), e10);
                }
            }
            C8039a c8039a = new C8039a((InterfaceC6969O) objMo31795A);
            interfaceC25604n.mo31804J();
            return c8039a;
        }
        interfaceC25604n.mo31810P(-1771798434);
        Resources.Theme theme2 = context.getTheme();
        int i12 = typedValueM2118b.changingConfigurations;
        C23397b c23397b = (C23397b) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30411d);
        C23397b.b bVar = new C23397b.b(theme2, i10);
        WeakReference<C23397b.a> weakReference = c23397b.f78137a.get(bVar);
        C23397b.a aVarM29693a = weakReference != null ? weakReference.get() : null;
        if (aVarM29693a == null) {
            XmlResourceParser xml = resources.getXml(i10);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!C19981l.m26521c(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            aVarM29693a = C23401f.m29693a(theme2, resources, xml, i12);
            c23397b.f78137a.put(bVar, new WeakReference<>(aVarM29693a));
        }
        C9753n c9753nM14066b = C9754o.m14066b(aVarM29693a.f78138a, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return c9753nM14066b;
    }
}
