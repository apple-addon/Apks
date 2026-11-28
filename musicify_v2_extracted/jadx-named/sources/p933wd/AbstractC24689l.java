package p933wd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import md.C20652a;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p915vd.InterfaceC23740b;

/* JADX INFO: renamed from: wd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24689l extends AbstractC23742d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23740b f84166a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21185c f84167b;

    public AbstractC24689l(InterfaceC23740b interfaceC23740b, InterfaceC21185c interfaceC21185c) {
        this.f84166a = interfaceC23740b;
        this.f84167b = interfaceC21185c;
    }

    @Override // p915vd.AbstractC23742d
    /* JADX INFO: renamed from: b */
    public String mo30092b() {
        return null;
    }

    @Override // p915vd.AbstractC23742d
    /* JADX INFO: renamed from: e */
    public final C20652a mo30095e(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException {
        if (c20652a.f67117c == null) {
            Object obj = c20652a.f67115a;
            Class<?> cls = c20652a.f67116b;
            InterfaceC23740b interfaceC23740b = this.f84166a;
            c20652a.f67117c = cls == null ? interfaceC23740b.mo30087a(obj) : interfaceC23740b.mo30088b(cls, obj);
        }
        abstractC16302f.getClass();
        Object obj2 = c20652a.f67117c;
        String strValueOf = obj2 instanceof String ? (String) obj2 : String.valueOf(obj2);
        c20652a.f67121g = true;
        C20652a.a aVar = c20652a.f67119e;
        EnumC16307k enumC16307k = EnumC16307k.START_OBJECT;
        EnumC16307k enumC16307k2 = c20652a.f67120f;
        if (enumC16307k2 != enumC16307k) {
            aVar.getClass();
            if (aVar == C20652a.a.METADATA_PROPERTY || aVar == C20652a.a.PAYLOAD_PROPERTY) {
                aVar = C20652a.a.WRAPPER_ARRAY;
                c20652a.f67119e = aVar;
            }
        }
        int i10 = AbstractC16302f.a.f53888a[aVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                abstractC16302f.mo633l0(c20652a.f67115a);
                abstractC16302f.mo20137A0(c20652a.f67118d, strValueOf);
                return c20652a;
            }
            if (i10 != 4) {
                abstractC16302f.mo627e0();
                abstractC16302f.mo637o0(strValueOf);
            } else {
                abstractC16302f.mo628f0();
                abstractC16302f.mo635n(strValueOf);
            }
        }
        if (enumC16307k2 == enumC16307k) {
            abstractC16302f.mo633l0(c20652a.f67115a);
            return c20652a;
        }
        if (enumC16307k2 == EnumC16307k.START_ARRAY) {
            abstractC16302f.mo627e0();
        }
        return c20652a;
    }

    @Override // p915vd.AbstractC23742d
    /* JADX INFO: renamed from: f */
    public final C20652a mo30096f(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException {
        abstractC16302f.getClass();
        EnumC16307k enumC16307k = c20652a.f67120f;
        if (enumC16307k == EnumC16307k.START_OBJECT) {
            abstractC16302f.mo634m();
        } else if (enumC16307k == EnumC16307k.START_ARRAY) {
            abstractC16302f.mo632l();
        }
        if (c20652a.f67121g) {
            int i10 = AbstractC16302f.a.f53888a[c20652a.f67119e.ordinal()];
            if (i10 == 1) {
                Object obj = c20652a.f67117c;
                abstractC16302f.mo20137A0(c20652a.f67118d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (i10 != 2 && i10 != 3) {
                if (i10 != 5) {
                    abstractC16302f.mo634m();
                    return c20652a;
                }
                abstractC16302f.mo632l();
                return c20652a;
            }
        }
        return c20652a;
    }
}
