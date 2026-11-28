package p859rj;

import dj.C18164c;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.InterfaceC0412c;
import p106Ei.InterfaceC1108D;
import p515Yi.C8007l;
import p536Zi.C8344a;
import p536Zi.C8345b;
import p626ej.AbstractC18314b;
import p626ej.C18316d;
import p626ej.C18318f;
import p626ej.C18322j;
import p626ej.InterfaceC18328p;
import p738kj.C19955d;
import p838qj.AbstractC22860p;
import tj.C23360c;

/* JADX INFO: renamed from: rj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23000c extends AbstractC22860p implements InterfaceC0412c {

    /* JADX INFO: renamed from: rj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:19:0x0054  */
        /* JADX INFO: renamed from: a */
        public static C23000c m29332a(C18164c fqName, C23360c c23360c, InterfaceC1108D module, InputStream inputStream) throws IOException {
            C8007l c8007l;
            InterfaceC18328p interfaceC18328p;
            C19981l.m26525g(fqName, "fqName");
            C19981l.m26525g(module, "module");
            try {
                C8344a c8344a = C8344a.f29000f;
                C8344a c8344aM10871a = C8344a.a.m10871a(inputStream);
                C8344a ourVersion = C8344a.f29000f;
                C19981l.m26525g(ourVersion, "ourVersion");
                int i10 = c8344aM10871a.f29547c;
                int i11 = ourVersion.f29547c;
                int i12 = ourVersion.f29546b;
                int i13 = c8344aM10871a.f29546b;
                if (i13 == 0) {
                    if (i12 == 0 && i10 == i11) {
                        C18318f c18318f = new C18318f();
                        C8345b.m10872a(c18318f);
                        C8007l.a aVar = C8007l.f27586l;
                        aVar.getClass();
                        C18316d c18316d = new C18316d(inputStream);
                        interfaceC18328p = (InterfaceC18328p) aVar.mo10460a(c18316d, c18318f);
                        try {
                            c18316d.m24356a(0);
                            AbstractC18314b.m24336b(interfaceC18328p);
                            c8007l = (C8007l) interfaceC18328p;
                        } catch (C18322j e10) {
                            e10.f58917a = interfaceC18328p;
                            throw e10;
                        }
                    } else {
                        c8007l = null;
                    }
                } else if (i13 != i12 || i10 > i11) {
                    c8007l = null;
                } else {
                    C18318f c18318f2 = new C18318f();
                    C8345b.m10872a(c18318f2);
                    C8007l.a aVar2 = C8007l.f27586l;
                    aVar2.getClass();
                    C18316d c18316d2 = new C18316d(inputStream);
                    interfaceC18328p = (InterfaceC18328p) aVar2.mo10460a(c18316d2, c18318f2);
                    c18316d2.m24356a(0);
                    AbstractC18314b.m24336b(interfaceC18328p);
                    c8007l = (C8007l) interfaceC18328p;
                }
                Pair pair = new Pair(c8007l, c8344aM10871a);
                inputStream.close();
                C8007l c8007l2 = (C8007l) pair.component1();
                C8344a c8344a2 = (C8344a) pair.component2();
                if (c8007l2 != null) {
                    return new C23000c(fqName, c23360c, module, c8007l2, c8344a2);
                }
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + c8344a2 + ". Please update Kotlin");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(inputStream, th2);
                    throw th3;
                }
            }
        }
    }

    @Override // p168Hi.AbstractC1992P, p168Hi.AbstractC2027s
    public final String toString() {
        return "builtins package fragment for " + this.f6477e + " from " + C19955d.m26456j(this);
    }
}
