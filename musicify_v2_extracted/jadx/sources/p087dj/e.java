package p087dj;

import Gj.w;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56904a;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56904a = iArr;
        }
    }

    public static final c a(c cVar, c prefix) {
        l.g(cVar, "<this>");
        l.g(prefix, "prefix");
        boolean zEquals = cVar.equals(prefix);
        d dVar = cVar.f56897a;
        d dVar2 = prefix.f56897a;
        if (!zEquals && !dVar2.c()) {
            String str = dVar.f56900a;
            String str2 = dVar2.f56900a;
            if (!w.E(str, str2, false) || str.charAt(str2.length()) != '.') {
                return cVar;
            }
        }
        if (dVar2.c()) {
            return cVar;
        }
        if (cVar.equals(prefix)) {
            return c.f56896c;
        }
        String strSubstring = dVar.f56900a.substring(dVar2.f56900a.length() + 1);
        l.f(strSubstring, "substring(...)");
        return new c(strSubstring);
    }
}
