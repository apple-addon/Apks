package p210Ji;

import dj.C18163b;
import dj.C18164c;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p435Ui.InterfaceC6846g;
import p476Wi.InterfaceC7505s;
import p583cj.C10371e;
import p859rj.C23001d;

/* JADX INFO: renamed from: Ji.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2935g implements InterfaceC7505s {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f9526a;

    /* JADX INFO: renamed from: b */
    public final C23001d f9527b = new C23001d();

    public C2935g(ClassLoader classLoader) {
        this.f9526a = classLoader;
    }

    @Override // p476Wi.InterfaceC7505s
    /* JADX INFO: renamed from: a */
    public final InterfaceC7505s.a.b mo4770a(C18163b classId, C10371e jvmMetadataVersion) {
        C2934f c2934fM4769a;
        C19981l.m26525g(classId, "classId");
        C19981l.m26525g(jvmMetadataVersion, "jvmMetadataVersion");
        String strM2971C = C1732w.m2971C(classId.f58403b.f58406a.f58409a, '.', '$');
        C18164c c18164c = classId.f58402a;
        if (!c18164c.f58406a.m24175c()) {
            strM2971C = c18164c + '.' + strM2971C;
        }
        Class clsM4763i = C2933e.m4763i(this.f9526a, strM2971C);
        if (clsM4763i == null || (c2934fM4769a = C2934f.a.m4769a(clsM4763i)) == null) {
            return null;
        }
        return new InterfaceC7505s.a.b(c2934fM4769a);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7505s.a.b m4771b(InterfaceC6846g javaClass, C10371e jvmMetadataVersion) {
        String str;
        Class clsM4763i;
        C2934f c2934fM4769a;
        C19981l.m26525g(javaClass, "javaClass");
        C19981l.m26525g(jvmMetadataVersion, "jvmMetadataVersion");
        C18164c c18164cMo5245c = javaClass.mo5245c();
        if (c18164cMo5245c == null || (str = c18164cMo5245c.f58406a.f58409a) == null || (clsM4763i = C2933e.m4763i(this.f9526a, str)) == null || (c2934fM4769a = C2934f.a.m4769a(clsM4763i)) == null) {
            return null;
        }
        return new InterfaceC7505s.a.b(c2934fM4769a);
    }
}
