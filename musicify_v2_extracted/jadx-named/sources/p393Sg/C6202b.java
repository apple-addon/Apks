package p393Sg;

import android.content.SharedPreferences;
import android.util.Base64;
import com.google.firebase.messaging.FirebaseMessaging;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kg.C19945f;
import kg.C19946g;

/* JADX INFO: renamed from: Sg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6202b {

    /* JADX INFO: renamed from: c */
    public static final String[] f20902c = {"*", FirebaseMessaging.INSTANCE_ID_SCOPE, "GCM", ""};

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f20903a;

    /* JADX INFO: renamed from: b */
    public final String f20904b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public C6202b(C19945f c19945f) {
        c19945f.m26416a();
        this.f20903a = c19945f.f64510a.getSharedPreferences("com.google.android.gms.appid", 0);
        c19945f.m26416a();
        C19946g c19946g = c19945f.f64512c;
        String str = c19946g.f64527e;
        if (str == null) {
            c19945f.m26416a();
            str = c19946g.f64524b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f20904b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m8476a() {
        PublicKey publicKeyGeneratePublic;
        synchronized (this.f20903a) {
            String strEncodeToString = null;
            String string = this.f20903a.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            try {
                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 8)));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
                e10.toString();
                publicKeyGeneratePublic = null;
            }
            if (publicKeyGeneratePublic == null) {
                return null;
            }
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
            } catch (NoSuchAlgorithmException unused) {
            }
            return strEncodeToString;
        }
    }
}
