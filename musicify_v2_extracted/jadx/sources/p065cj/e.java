package p065cj;

import java.util.Arrays;
import kotlin.jvm.internal.l;
import p021aj.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f37353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f37354h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37355f;

    static {
        e eVar = new e(new int[]{2, 1, 0}, false);
        f37353g = eVar;
        int i10 = eVar.f29133c;
        int i11 = eVar.f29132b;
        f37354h = (i11 == 1 && i10 == 9) ? new e(new int[]{2, 0, 0}, false) : new e(new int[]{i11, i10 + 1, 0}, false);
        new e(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        l.g(versionArray, "versionArray");
        this.f37355f = z10;
    }

    public final boolean b(e metadataVersionFromLanguageVersion) {
        l.g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        e eVar = f37353g;
        int i10 = this.f29132b;
        int i11 = this.f29133c;
        if (i10 == 2 && i11 == 0 && eVar.f29132b == 1 && eVar.f29133c == 8) {
            return true;
        }
        if (!this.f37355f) {
            eVar = f37354h;
        }
        eVar.getClass();
        int i12 = metadataVersionFromLanguageVersion.f29132b;
        int i13 = eVar.f29132b;
        if (i13 > i12 || (i13 >= i12 && eVar.f29133c > metadataVersionFromLanguageVersion.f29133c)) {
            metadataVersionFromLanguageVersion = eVar;
        }
        boolean z10 = false;
        if ((i10 == 1 && i11 == 0) || i10 == 0) {
            return false;
        }
        int i14 = metadataVersionFromLanguageVersion.f29132b;
        if (i10 > i14 || (i10 >= i14 && i11 > metadataVersionFromLanguageVersion.f29133c)) {
            z10 = true;
        }
        return !z10;
    }
}
