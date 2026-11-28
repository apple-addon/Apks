package O4;

import android.annotation.SuppressLint;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"TypeParameterUnusedInFormals"})
public final class T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f14696b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f14697a = new LinkedHashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static String a(Class cls) {
            LinkedHashMap linkedHashMap = T.f14696b;
            String strValue = (String) linkedHashMap.get(cls);
            if (strValue == null) {
                S.b bVar = (S.b) cls.getAnnotation(S.b.class);
                strValue = bVar != null ? bVar.value() : null;
                if (strValue == null || strValue.length() <= 0) {
                    throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
                }
                linkedHashMap.put(cls, strValue);
            }
            kotlin.jvm.internal.l.d(strValue);
            return strValue;
        }
    }

    public final void a(S s10) {
        String strA = a.a(s10.getClass());
        if (strA.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f14697a;
        S s11 = (S) linkedHashMap.get(strA);
        if (kotlin.jvm.internal.l.c(s11, s10)) {
            return;
        }
        boolean z10 = false;
        if (s11 != null && s11.f14695b) {
            z10 = true;
        }
        if (z10) {
            throw new IllegalStateException(("Navigator " + s10 + " is replacing an already attached " + s11).toString());
        }
        if (!s10.f14695b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + s10 + " is already attached to another NavController").toString());
    }

    public final <T extends S<?>> T b(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        T t9 = (T) this.f14697a.get(name);
        if (t9 != null) {
            return t9;
        }
        throw new IllegalStateException(F9.j.c("Could not find Navigator with name \"", name, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
