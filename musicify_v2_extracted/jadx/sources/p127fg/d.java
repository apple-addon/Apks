package p127fg;

import F9.j;
import J2.a;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f58153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58154b;

    public d(Context context, String str) throws IOException {
        this.f58154b = str;
        this.f58153a = context.getApplicationContext().getSharedPreferences("storeapi_encrypted_keystore", 0);
    }

    public final byte[] a() throws IOException {
        String str = this.f58154b;
        try {
            String string = this.f58153a.getString(str, null);
            if (string != null) {
                return a.e(string);
            }
            throw new FileNotFoundException("can't read keyset; the pref value " + str + " does not exist");
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(j.c("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }
}
