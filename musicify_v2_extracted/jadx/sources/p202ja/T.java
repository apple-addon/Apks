package p202ja;

import Gj.C1150b;
import K2.InterfaceC1581i;
import Nj.Y;
import O2.e;
import O2.h;
import O2.j;
import Qj.InterfaceC1832g;
import Xj.b;
import Xj.c;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.utils.H;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f60556a = new T();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f60557b = T.class.getSimpleName();

    public static e.a a(String str) {
        return h.d(str + "__cipher");
    }

    public static InterfaceC1581i b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return (InterfaceC1581i) C0.f60407e.a(AppleMusicApplication.a.a(), C0.f60403a[3]);
    }

    public static e.a d(String str) {
        return h.d(str + "__iv");
    }

    public static final void f(String str, String str2) {
        String strConcat = "key_api_token_".concat(str);
        f60556a.getClass();
        String TAG = f60557b;
        l.f(TAG, "TAG");
        c cVar = Y.f13596a;
        H.a(TAG, b.f26480b, new N(strConcat, str2, null));
    }

    public final synchronized SecretKey c() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("music_token_store_key", null);
        if (entry != null) {
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            l.f(secretKey, "getSecretKey(...)");
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("music_token_store_key", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        l.f(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(String str, p150gi.c cVar) {
        L l;
        String str2;
        if (cVar instanceof L) {
            l = (L) cVar;
            int i10 = l.f60506e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l.f60506e = i10 - Integer.MIN_VALUE;
            } else {
                l = new L(this, cVar);
            }
        } else {
            l = new L(this, cVar);
        }
        Object objV = l.f60504c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = l.f60506e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    str = l.f60503b;
                    this = l.f60502a;
                    r.b(objV);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(objV);
                }
                return null;
            }
            r.b(objV);
            InterfaceC1832g data = b().getData();
            l.f60502a = this;
            l.f60503b = str;
            l.f60506e = 1;
            objV = Q0.v(data, l);
            if (objV == aVar) {
            }
            return aVar;
            e eVar = (e) objV;
            this.getClass();
            String str3 = (String) eVar.c(a(str));
            if (str3 != null && (str2 = (String) eVar.c(d(str))) != null) {
                try {
                    byte[] bArrDecode = Base64.decode(str3, 0);
                    l.f(bArrDecode, "decode(...)");
                    byte[] bArrDecode2 = Base64.decode(str2, 0);
                    l.f(bArrDecode2, "decode(...)");
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, this.c(), new GCMParameterSpec(128, bArrDecode2));
                    byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
                    l.f(bArrDoFinal, "doFinal(...)");
                    return new String(bArrDoFinal, C1150b.f5517b);
                } catch (Exception unused) {
                    InterfaceC1581i interfaceC1581iB = b();
                    M m10 = new M(str, null);
                    l.f60502a = null;
                    l.f60503b = null;
                    l.f60506e = 2;
                    if (j.f(interfaceC1581iB, m10, l) == aVar) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (O2.j.f(r5, r7, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (O2.j.f(r2, r4, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r6, java.lang.String r7, p150gi.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof p202ja.P
            if (r0 == 0) goto L13
            r0 = r8
            ja.P r0 = (p202ja.P) r0
            int r1 = r0.f60545c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60545c = r1
            goto L18
        L13:
            ja.P r0 = new ja.P
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f60543a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60545c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L94
            goto L94
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L4e
            goto L4e
        L36:
            p020ai.r.b(r8)
            r8 = 0
            if (r7 != 0) goto L51
            K2.i r5 = b()     // Catch: java.lang.Exception -> L4e
            ja.Q r7 = new ja.Q     // Catch: java.lang.Exception -> L4e
            r7.<init>(r6, r8)     // Catch: java.lang.Exception -> L4e
            r0.f60545c = r4     // Catch: java.lang.Exception -> L4e
            java.lang.Object r5 = O2.j.f(r5, r7, r0)     // Catch: java.lang.Exception -> L4e
            if (r5 != r1) goto L4e
            goto L93
        L4e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L51:
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)     // Catch: java.lang.Exception -> L97
            javax.crypto.SecretKey r5 = r5.c()     // Catch: java.lang.Exception -> L97
            r2.init(r4, r5)     // Catch: java.lang.Exception -> L97
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L97
            byte[] r5 = r7.getBytes(r5)     // Catch: java.lang.Exception -> L97
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Exception -> L97
            byte[] r5 = r2.doFinal(r5)     // Catch: java.lang.Exception -> L97
            byte[] r7 = r2.getIV()     // Catch: java.lang.Exception -> L97
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Exception -> L97
            r2.<init>(r5, r7)     // Catch: java.lang.Exception -> L97
            java.lang.Object r5 = r2.getFirst()     // Catch: java.lang.Exception -> L97
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Exception -> L97
            java.lang.Object r7 = r2.getSecond()     // Catch: java.lang.Exception -> L97
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Exception -> L97
            K2.i r2 = b()     // Catch: java.lang.Exception -> L94
            ja.S r4 = new ja.S     // Catch: java.lang.Exception -> L94
            r4.<init>(r6, r5, r7, r8)     // Catch: java.lang.Exception -> L94
            r0.f60545c = r3     // Catch: java.lang.Exception -> L94
            java.lang.Object r5 = O2.j.f(r2, r4, r0)     // Catch: java.lang.Exception -> L94
            if (r5 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L97:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p202ja.T.g(java.lang.String, java.lang.String, gi.c):java.lang.Object");
    }
}
