package p645fg;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;
import p118F9.C1364j;
import p194J2.C2443a;

/* JADX INFO: renamed from: fg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18468d {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f59701a;

    /* JADX INFO: renamed from: b */
    public final String f59702b;

    public C18468d(Context context, String str) throws IOException {
        this.f59702b = str;
        this.f59701a = context.getApplicationContext().getSharedPreferences("storeapi_encrypted_keystore", 0);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m24618a() throws IOException {
        String str = this.f59702b;
        try {
            String string = this.f59701a.getString(str, null);
            if (string != null) {
                return C2443a.m3842e(string);
            }
            throw new FileNotFoundException("can't read keyset; the pref value " + str + " does not exist");
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(C1364j.m2297c("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }
}
