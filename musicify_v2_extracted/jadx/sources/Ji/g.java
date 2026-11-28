package Ji;

import Gj.w;
import Wi.s;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f9414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p369rj.d f9415b = new p369rj.d();

    public g(ClassLoader classLoader) {
        this.f9414a = classLoader;
    }

    @Override // Wi.s
    public final s.a.b a(p087dj.b classId, p065cj.e jvmMetadataVersion) {
        f fVarA;
        l.g(classId, "classId");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        String strC = w.C(classId.f56894b.f56897a.f56900a, '.', '$');
        p087dj.c cVar = classId.f56893a;
        if (!cVar.f56897a.c()) {
            strC = cVar + '.' + strC;
        }
        Class clsI = e.i(this.f9414a, strC);
        if (clsI == null || (fVarA = f.a.a(clsI)) == null) {
            return null;
        }
        return new s.a.b(fVarA);
    }

    public final s.a.b b(Ui.g javaClass, p065cj.e jvmMetadataVersion) {
        String str;
        Class clsI;
        f fVarA;
        l.g(javaClass, "javaClass");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        p087dj.c cVarC = javaClass.c();
        if (cVarC == null || (str = cVarC.f56897a.f56900a) == null || (clsI = e.i(this.f9414a, str)) == null || (fVarA = f.a.a(clsI)) == null) {
            return null;
        }
        return new s.a.b(fVarA);
    }
}
