package Hd;

import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class p {

    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
        public final void a(String str, String str2) {
            HashMap map = ((j.a) this).f6263f;
            if (map == null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put(str, str2);
        }
    }

    public final String a(String str) {
        String str2 = b().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map<String, String> b();

    public abstract Integer c();

    public abstract o d();

    public abstract long e();

    public abstract byte[] f();

    public abstract byte[] g();

    public final int h(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract Integer i();

    public abstract String j();

    public abstract String k();

    public abstract long l();

    public final j.a m() {
        j.a aVar = new j.a();
        String strK = k();
        if (strK == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar.f6258a = strK;
        aVar.f6259b = c();
        aVar.f6264g = i();
        aVar.f6265h = j();
        aVar.f6266i = f();
        aVar.f6267j = g();
        o oVarD = d();
        if (oVarD == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        aVar.f6260c = oVarD;
        aVar.f6261d = Long.valueOf(e());
        aVar.f6262e = Long.valueOf(l());
        aVar.f6263f = new HashMap(b());
        return aVar;
    }
}
