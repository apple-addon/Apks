package dj;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: dj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18166e {

    /* JADX INFO: renamed from: dj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58413a;

        static {
            int[] iArr = new int[EnumC18172k.values().length];
            try {
                iArr[EnumC18172k.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18172k.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18172k.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f58413a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C18164c m24179a(C18164c c18164c, C18164c prefix) {
        C19981l.m26525g(c18164c, "<this>");
        C19981l.m26525g(prefix, "prefix");
        boolean zEquals = c18164c.equals(prefix);
        C18165d c18165d = c18164c.f58406a;
        C18165d c18165d2 = prefix.f58406a;
        if (!zEquals && !c18165d2.m24175c()) {
            String str = c18165d.f58409a;
            String str2 = c18165d2.f58409a;
            if (!C1732w.m2973E(str, str2, false) || str.charAt(str2.length()) != '.') {
                return c18164c;
            }
        }
        if (c18165d2.m24175c()) {
            return c18164c;
        }
        if (c18164c.equals(prefix)) {
            return C18164c.f58405c;
        }
        String strSubstring = c18165d.f58409a.substring(c18165d2.f58409a.length() + 1);
        C19981l.m26524f(strSubstring, "substring(...)");
        return new C18164c(strSubstring);
    }
}
