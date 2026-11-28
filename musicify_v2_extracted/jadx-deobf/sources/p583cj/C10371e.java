package p583cj;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p552aj.AbstractC8550a;

/* JADX INFO: renamed from: cj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10371e extends AbstractC8550a {

    /* JADX INFO: renamed from: g */
    public static final C10371e f37936g;

    /* JADX INFO: renamed from: h */
    public static final C10371e f37937h;

    /* JADX INFO: renamed from: f */
    public final boolean f37938f;

    static {
        C10371e c10371e = new C10371e(new int[]{2, 1, 0}, false);
        f37936g = c10371e;
        int i10 = c10371e.f29547c;
        int i11 = c10371e.f29546b;
        f37937h = (i11 == 1 && i10 == 9) ? new C10371e(new int[]{2, 0, 0}, false) : new C10371e(new int[]{i11, i10 + 1, 0}, false);
        new C10371e(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10371e(int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        C19981l.m26525g(versionArray, "versionArray");
        this.f37938f = z10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14860b(C10371e metadataVersionFromLanguageVersion) {
        C19981l.m26525g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        C10371e c10371e = f37936g;
        int i10 = this.f29546b;
        int i11 = this.f29547c;
        if (i10 == 2 && i11 == 0 && c10371e.f29546b == 1 && c10371e.f29547c == 8) {
            return true;
        }
        if (!this.f37938f) {
            c10371e = f37937h;
        }
        c10371e.getClass();
        int i12 = metadataVersionFromLanguageVersion.f29546b;
        int i13 = c10371e.f29546b;
        if (i13 > i12 || (i13 >= i12 && c10371e.f29547c > metadataVersionFromLanguageVersion.f29547c)) {
            metadataVersionFromLanguageVersion = c10371e;
        }
        boolean z10 = false;
        if ((i10 == 1 && i11 == 0) || i10 == 0) {
            return false;
        }
        int i14 = metadataVersionFromLanguageVersion.f29546b;
        if (i10 > i14 || (i10 >= i14 && i11 > metadataVersionFromLanguageVersion.f29547c)) {
            z10 = true;
        }
        return !z10;
    }
}
