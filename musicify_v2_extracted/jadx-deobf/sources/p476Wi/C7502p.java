package p476Wi;

import bj.C10088a;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p495Xi.C7849a;
import p515Yi.C8006k;
import p552aj.C8554e;
import p583cj.C10372f;
import p626ej.AbstractC18320h;
import p754lj.C20408b;
import sj.EnumC23223n;
import sj.InterfaceC23224o;

/* JADX INFO: renamed from: Wi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7502p implements InterfaceC23224o {

    /* JADX INFO: renamed from: b */
    public final C20408b f25470b;

    /* JADX INFO: renamed from: c */
    public final C20408b f25471c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7507u f25472d;

    public C7502p() {
        throw null;
    }

    public C7502p(InterfaceC7507u kotlinClass, C8006k packageProto, C10372f nameResolver, EnumC23223n abiStability) {
        C19981l.m26525g(kotlinClass, "kotlinClass");
        C19981l.m26525g(packageProto, "packageProto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(abiStability, "abiStability");
        C20408b c20408b = new C20408b(C20408b.m26899e(kotlinClass.mo4768e()));
        C7849a c7849aMo4766b = kotlinClass.mo4766b();
        C20408b c20408bM26898c = null;
        String str = c7849aMo4766b.f26786a == C7849a.a.MULTIFILE_CLASS_PART ? c7849aMo4766b.f26791f : null;
        if (str != null && str.length() > 0) {
            c20408bM26898c = C20408b.m26898c(str);
        }
        this.f25470b = c20408b;
        this.f25471c = c20408bM26898c;
        this.f25472d = kotlinClass;
        AbstractC18320h.f<C8006k, Integer> packageModuleName = C10088a.f36834m;
        C19981l.m26524f(packageModuleName, "packageModuleName");
        Integer num = (Integer) C8554e.m11045a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.mo11043c(num.intValue());
        }
    }

    /* JADX INFO: renamed from: b */
    public final C18163b m9954b() {
        C18164c c18164c;
        C20408b c20408b = this.f25470b;
        String str = c20408b.f66193a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            c18164c = C18164c.f58405c;
            if (c18164c == null) {
                C20408b.m26896a(9);
                throw null;
            }
        } else {
            c18164c = new C18164c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strM26900d = c20408b.m26900d();
        C19981l.m26524f(strM26900d, "getInternalName(...)");
        return new C18163b(c18164c, C18167f.m24182o(C1708A.m2875f0('/', strM26900d, strM26900d)));
    }

    public final String toString() {
        return C7502p.class.getSimpleName() + ": " + this.f25470b;
    }
}
