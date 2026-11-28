package p163Hd;

import android.util.Base64;
import com.google.auto.value.AutoValue;
import p101Ed.EnumC1063e;
import p195J3.C2446B;

/* JADX INFO: renamed from: Hd.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC1958u {

    /* JADX INFO: renamed from: Hd.u$a */
    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
    }

    /* JADX INFO: renamed from: a */
    public static C1949l.a m3265a() {
        C1949l.a aVar = new C1949l.a();
        EnumC1063e enumC1063e = EnumC1063e.DEFAULT;
        if (enumC1063e == null) {
            throw new NullPointerException("Null priority");
        }
        aVar.f6332c = enumC1063e;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo3254b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo3255c();

    /* JADX INFO: renamed from: d */
    public abstract EnumC1063e mo3256d();

    /* JADX INFO: renamed from: e */
    public final C1949l m3266e(EnumC1063e enumC1063e) {
        C1949l.a aVarM3265a = m3265a();
        aVarM3265a.m3258b(mo3254b());
        if (enumC1063e == null) {
            throw new NullPointerException("Null priority");
        }
        aVarM3265a.f6332c = enumC1063e;
        aVarM3265a.f6331b = mo3255c();
        return aVarM3265a.m3257a();
    }

    public final String toString() {
        String strMo3254b = mo3254b();
        EnumC1063e enumC1063eMo3256d = mo3256d();
        String strEncodeToString = mo3255c() == null ? "" : Base64.encodeToString(mo3255c(), 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(strMo3254b);
        sb2.append(", ");
        sb2.append(enumC1063eMo3256d);
        sb2.append(", ");
        return C2446B.m3847a(sb2, strEncodeToString, ")");
    }
}
