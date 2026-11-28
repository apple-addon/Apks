package p915vd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import md.C20652a;
import p674hd.InterfaceC18919A;
import p780nd.C20806j;
import p798od.InterfaceC21185c;

/* JADX INFO: renamed from: vd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23742d {

    /* JADX INFO: renamed from: vd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f79422a;

        static {
            int[] iArr = new int[InterfaceC18919A.a.values().length];
            f79422a = iArr;
            try {
                iArr[InterfaceC18919A.a.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f79422a[InterfaceC18919A.a.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f79422a[InterfaceC18919A.a.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f79422a[InterfaceC18919A.a.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f79422a[InterfaceC18919A.a.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC23742d mo30091a(InterfaceC21185c interfaceC21185c);

    /* JADX INFO: renamed from: b */
    public abstract String mo30092b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC18919A.a mo30093c();

    /* JADX INFO: renamed from: d */
    public final C20652a m30094d(Object obj, EnumC16307k enumC16307k) {
        C20652a c20652a = new C20652a(obj, enumC16307k);
        int i10 = a.f79422a[mo30093c().ordinal()];
        if (i10 == 1) {
            c20652a.f67119e = C20652a.a.PAYLOAD_PROPERTY;
            c20652a.f67118d = mo30092b();
            return c20652a;
        }
        if (i10 == 2) {
            c20652a.f67119e = C20652a.a.PARENT_PROPERTY;
            c20652a.f67118d = mo30092b();
            return c20652a;
        }
        if (i10 == 3) {
            c20652a.f67119e = C20652a.a.METADATA_PROPERTY;
            c20652a.f67118d = mo30092b();
            return c20652a;
        }
        if (i10 == 4) {
            c20652a.f67119e = C20652a.a.WRAPPER_ARRAY;
            return c20652a;
        }
        if (i10 == 5) {
            c20652a.f67119e = C20652a.a.WRAPPER_OBJECT;
            return c20652a;
        }
        int i11 = C20806j.f67552a;
        throw new RuntimeException("Internal error: this code path should never get executed");
    }

    /* JADX INFO: renamed from: e */
    public abstract C20652a mo30095e(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException;

    /* JADX INFO: renamed from: f */
    public abstract C20652a mo30096f(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException;
}
