package p265Mc;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import p121Fc.C1411a;
import p183Ic.InterfaceC2361f;
import p225Kc.C3266g;

/* JADX INFO: renamed from: Mc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3696c implements InterfaceC3694a {

    /* JADX INFO: renamed from: b */
    public final File f12573b;

    /* JADX INFO: renamed from: e */
    public C1411a f12576e;

    /* JADX INFO: renamed from: d */
    public final C3695b f12575d = new C3695b();

    /* JADX INFO: renamed from: c */
    public final long f12574c = 262144000;

    /* JADX INFO: renamed from: a */
    public final C3699f f12572a = new C3699f();

    @Deprecated
    public C3696c(File file) {
        this.f12573b = file;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C1411a m5720a() throws IOException {
        try {
            if (this.f12576e == null) {
                this.f12576e = C1411a.m2415l(this.f12573b, this.f12574c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f12576e;
    }

    @Override // p265Mc.InterfaceC3694a
    /* JADX INFO: renamed from: b */
    public final File mo5717b(InterfaceC2361f interfaceC2361f) {
        String strM5723a = this.f12572a.m5723a(interfaceC2361f);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(interfaceC2361f);
        }
        try {
            C1411a.e eVarM2418j = m5720a().m2418j(strM5723a);
            if (eVarM2418j != null) {
                return eVarM2418j.f4385a[0];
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
    @Override // p265Mc.InterfaceC3694a
    /* JADX INFO: renamed from: c */
    public final void mo5718c(InterfaceC2361f interfaceC2361f, C3266g c3266g) {
        C3695b.a aVar;
        String strM5723a = this.f12572a.m5723a(interfaceC2361f);
        C3695b c3695b = this.f12575d;
        synchronized (c3695b) {
            aVar = (C3695b.a) c3695b.f12567a.get(strM5723a);
            if (aVar == null) {
                C3695b.b bVar = c3695b.f12568b;
                synchronized (bVar.f12571a) {
                    aVar = (C3695b.a) bVar.f12571a.poll();
                }
                if (aVar == null) {
                    aVar = new C3695b.a();
                }
                c3695b.f12567a.put(strM5723a, aVar);
            }
            aVar.f12570b++;
        }
        aVar.f12569a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(interfaceC2361f);
            }
            try {
                C1411a c1411aM5720a = m5720a();
                if (c1411aM5720a.m2418j(strM5723a) != null) {
                    this.f12575d.m5719a(strM5723a);
                    return;
                }
                C1411a.c cVarM2417h = c1411aM5720a.m2417h(strM5723a);
                if (cVarM2417h == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(strM5723a));
                }
                try {
                    if (c3266g.f10902a.mo1546c(c3266g.f10903b, cVarM2417h.m2426b(), c3266g.f10904c)) {
                        C1411a.m2411a(C1411a.this, cVarM2417h, true);
                        cVarM2417h.f4376c = true;
                    }
                    if (!cVarM2417h.f4376c) {
                        try {
                            cVarM2417h.m2425a();
                        } catch (IOException unused) {
                        }
                    }
                    this.f12575d.m5719a(strM5723a);
                } catch (Throwable th2) {
                    if (!cVarM2417h.f4376c) {
                        try {
                            cVarM2417h.m2425a();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused3) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } catch (Throwable th3) {
            this.f12575d.m5719a(strM5723a);
            throw th3;
        }
    }
}
