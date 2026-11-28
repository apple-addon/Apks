package p476Wi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Wi.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7484B {
    /* JADX INFO: renamed from: a */
    public static String[] m9905a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashSet m9906b(String internalName, String... signatures) {
        C19981l.m26525g(internalName, "internalName");
        C19981l.m26525g(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashSet m9907c(String str, String... signatures) {
        C19981l.m26525g(signatures, "signatures");
        return m9906b("java/lang/".concat(str), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: d */
    public static LinkedHashSet m9908d(String str, String... strArr) {
        return m9906b("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
