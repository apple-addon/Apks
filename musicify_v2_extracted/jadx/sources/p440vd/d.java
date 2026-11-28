package p440vd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p164hd.A;
import p282nd.j;
import p303od.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77663a;

        static {
            int[] iArr = new int[A.a.values().length];
            f77663a = iArr;
            try {
                iArr[A.a.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77663a[A.a.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f77663a[A.a.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f77663a[A.a.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f77663a[A.a.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public abstract d a(c cVar);

    public abstract String b();

    public abstract A.a c();

    public final p264md.a d(Object obj, k kVar) {
        p264md.a aVar = new p264md.a(obj, kVar);
        int i10 = a.f77663a[c().ordinal()];
        if (i10 == 1) {
            aVar.f65463e = p264md.a.EnumC0774a.PAYLOAD_PROPERTY;
            aVar.f65462d = b();
            return aVar;
        }
        if (i10 == 2) {
            aVar.f65463e = p264md.a.EnumC0774a.PARENT_PROPERTY;
            aVar.f65462d = b();
            return aVar;
        }
        if (i10 == 3) {
            aVar.f65463e = p264md.a.EnumC0774a.METADATA_PROPERTY;
            aVar.f65462d = b();
            return aVar;
        }
        if (i10 == 4) {
            aVar.f65463e = p264md.a.EnumC0774a.WRAPPER_ARRAY;
            return aVar;
        }
        if (i10 == 5) {
            aVar.f65463e = p264md.a.EnumC0774a.WRAPPER_OBJECT;
            return aVar;
        }
        int i11 = j.f65896a;
        throw new RuntimeException("Internal error: this code path should never get executed");
    }

    public abstract p264md.a e(f fVar, p264md.a aVar) throws IOException;

    public abstract p264md.a f(f fVar, p264md.a aVar) throws IOException;
}
