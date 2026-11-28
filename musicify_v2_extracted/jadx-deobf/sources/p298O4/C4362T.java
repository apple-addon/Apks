package p298O4;

import android.annotation.SuppressLint;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: O4.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"TypeParameterUnusedInFormals"})
public final class C4362T {

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f14884b = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f14885a = new LinkedHashMap();

    /* JADX INFO: renamed from: O4.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m6698a(Class cls) {
            LinkedHashMap linkedHashMap = C4362T.f14884b;
            String strValue = (String) linkedHashMap.get(cls);
            if (strValue == null) {
                AbstractC4361S.b bVar = (AbstractC4361S.b) cls.getAnnotation(AbstractC4361S.b.class);
                strValue = bVar != null ? bVar.value() : null;
                if (strValue == null || strValue.length() <= 0) {
                    throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
                }
                linkedHashMap.put(cls, strValue);
            }
            C19981l.m26522d(strValue);
            return strValue;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6696a(AbstractC4361S abstractC4361S) {
        String strM6698a = a.m6698a(abstractC4361S.getClass());
        if (strM6698a.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f14885a;
        AbstractC4361S abstractC4361S2 = (AbstractC4361S) linkedHashMap.get(strM6698a);
        if (C19981l.m26521c(abstractC4361S2, abstractC4361S)) {
            return;
        }
        boolean z10 = false;
        if (abstractC4361S2 != null && abstractC4361S2.f14883b) {
            z10 = true;
        }
        if (z10) {
            throw new IllegalStateException(("Navigator " + abstractC4361S + " is replacing an already attached " + abstractC4361S2).toString());
        }
        if (!abstractC4361S.f14883b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + abstractC4361S + " is already attached to another NavController").toString());
    }

    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC4361S<?>> T m6697b(String name) {
        C19981l.m26525g(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        T t9 = (T) this.f14885a.get(name);
        if (t9 != null) {
            return t9;
        }
        throw new IllegalStateException(C1364j.m2297c("Could not find Navigator with name \"", name, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
