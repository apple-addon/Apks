package Mc;

import Kc.g;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f12421b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Fc.a f12424e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f12423d = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12422c = 262144000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12420a = new f();

    @Deprecated
    public c(File file) {
        this.f12421b = file;
    }

    public final synchronized Fc.a a() throws IOException {
        try {
            if (this.f12424e == null) {
                this.f12424e = Fc.a.l(this.f12421b, this.f12422c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f12424e;
    }

    @Override // Mc.a
    public final File b(Ic.f fVar) {
        String strA = this.f12420a.a(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(fVar);
        }
        try {
            Fc.a.e eVarJ = a().j(strA);
            if (eVarJ != null) {
                return eVarJ.f4365a[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Mc.a
    public final void c(Ic.f fVar, g gVar) {
        b.a aVar;
        String strA = this.f12420a.a(fVar);
        b bVar = this.f12423d;
        synchronized (bVar) {
            aVar = (b.a) bVar.f12415a.get(strA);
            if (aVar == null) {
                b.C0118b c0118b = bVar.f12416b;
                synchronized (c0118b.f12419a) {
                    aVar = (b.a) c0118b.f12419a.poll();
                }
                if (aVar == null) {
                    aVar = new b.a();
                }
                bVar.f12415a.put(strA, aVar);
            }
            aVar.f12418b++;
        }
        aVar.f12417a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(fVar);
            }
            try {
                Fc.a aVarA = a();
                if (aVarA.j(strA) != null) {
                    this.f12423d.a(strA);
                    return;
                }
                Fc.a.c cVarH = aVarA.h(strA);
                if (cVarH == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(strA));
                }
                try {
                    if (gVar.f10780a.c(gVar.f10781b, cVarH.b(), gVar.f10782c)) {
                        Fc.a.a(Fc.a.this, cVarH, true);
                        cVarH.f4356c = true;
                    }
                    if (!cVarH.f4356c) {
                        try {
                            cVarH.a();
                        } catch (IOException unused) {
                        }
                    }
                    this.f12423d.a(strA);
                } catch (Throwable th2) {
                    if (!cVarH.f4356c) {
                        try {
                            cVarH.a();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused3) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } catch (Throwable th3) {
            this.f12423d.a(strA);
            throw th3;
        }
    }
}
