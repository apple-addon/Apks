package Hd;

import J3.B;
import android.util.Base64;
import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class u {

    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
    }

    public static l.a a() {
        l.a aVar = new l.a();
        Ed.e eVar = Ed.e.DEFAULT;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        aVar.f6278c = eVar;
        return aVar;
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract Ed.e d();

    public final l e(Ed.e eVar) {
        l.a aVarA = a();
        aVarA.b(b());
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        aVarA.f6278c = eVar;
        aVarA.f6277b = c();
        return aVarA.a();
    }

    public final String toString() {
        String strB = b();
        Ed.e eVarD = d();
        String strEncodeToString = c() == null ? "" : Base64.encodeToString(c(), 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(strB);
        sb2.append(", ");
        sb2.append(eVarD);
        sb2.append(", ");
        return B.a(sb2, strEncodeToString, ")");
    }
}
