package p712ja;

import ai.C8541r;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.utils.C15497H;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p215K2.InterfaceC3125i;
import p292Nj.C4087Y;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p296O2.C4315j;
import p355Qj.InterfaceC4864g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;

/* JADX INFO: renamed from: ja.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19402T {

    /* JADX INFO: renamed from: a */
    public static final C19402T f62131a = new C19402T();

    /* JADX INFO: renamed from: b */
    public static final String f62132b = C19402T.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static AbstractC4310e.a m25706a(String str) {
        return C4313h.m6545d(str + "__cipher");
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC3125i m25707b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return (InterfaceC3125i) C19370C0.f61980e.m5777a(AppleMusicApplication.C10541a.m15193a(), C19370C0.f61976a[3]);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC4310e.a m25708d(String str) {
        return C4313h.m6545d(str + "__iv");
    }

    /* JADX INFO: renamed from: f */
    public static final void m25709f(String str, String str2) {
        String strConcat = "key_api_token_".concat(str);
        f62131a.getClass();
        String TAG = f62132b;
        C19981l.m26524f(TAG, "TAG");
        C7858c c7858c = C4087Y.f13770a;
        C15497H.m19337a(TAG, ExecutorC7857b.f26834b, new C19391N(strConcat, str2, null));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized SecretKey m25710c() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("music_token_store_key", null);
        if (entry != null) {
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            C19981l.m26524f(secretKey, "getSecretKey(...)");
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("music_token_store_key", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        C19981l.m26524f(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e */
    public final Object m25711e(String str, AbstractC18775c abstractC18775c) {
        C19387L c19387l;
        String str2;
        if (abstractC18775c instanceof C19387L) {
            c19387l = (C19387L) abstractC18775c;
            int i10 = c19387l.f62080e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19387l.f62080e = i10 - Integer.MIN_VALUE;
            } else {
                c19387l = new C19387L(this, abstractC18775c);
            }
        } else {
            c19387l = new C19387L(this, abstractC18775c);
        }
        Object objM16692v = c19387l.f62078c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19387l.f62080e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    str = c19387l.f62077b;
                    this = c19387l.f62076a;
                    C8541r.m11034b(objM16692v);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM16692v);
                }
                return null;
            }
            C8541r.m11034b(objM16692v);
            InterfaceC4864g data = m25707b().getData();
            c19387l.f62076a = this;
            c19387l.f62077b = str;
            c19387l.f62080e = 1;
            objM16692v = C12947Q0.m16692v(data, c19387l);
            if (objM16692v == enumC18475a) {
            }
            return enumC18475a;
            AbstractC4310e abstractC4310e = (AbstractC4310e) objM16692v;
            this.getClass();
            String str3 = (String) abstractC4310e.mo6534c(m25706a(str));
            if (str3 != null && (str2 = (String) abstractC4310e.mo6534c(m25708d(str))) != null) {
                try {
                    byte[] bArrDecode = Base64.decode(str3, 0);
                    C19981l.m26524f(bArrDecode, "decode(...)");
                    byte[] bArrDecode2 = Base64.decode(str2, 0);
                    C19981l.m26524f(bArrDecode2, "decode(...)");
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, this.m25710c(), new GCMParameterSpec(128, bArrDecode2));
                    byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
                    C19981l.m26524f(bArrDoFinal, "doFinal(...)");
                    return new String(bArrDoFinal, C1711b.f5563b);
                } catch (Exception unused) {
                    InterfaceC3125i interfaceC3125iM25707b = m25707b();
                    C19389M c19389m = new C19389M(str, null);
                    c19387l.f62076a = null;
                    c19387l.f62077b = null;
                    c19387l.f62080e = 2;
                    if (C4315j.m6551f(interfaceC3125iM25707b, c19389m, c19387l) == enumC18475a) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (p296O2.C4315j.m6551f(r5, r7, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (p296O2.C4315j.m6551f(r2, r4, r0) == r1) goto L28;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25712g(String str, String str2, AbstractC18775c abstractC18775c) {
        C19395P c19395p;
        if (abstractC18775c instanceof C19395P) {
            c19395p = (C19395P) abstractC18775c;
            int i10 = c19395p.f62120c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19395p.f62120c = i10 - Integer.MIN_VALUE;
            } else {
                c19395p = new C19395P(this, abstractC18775c);
            }
        } else {
            c19395p = new C19395P(this, abstractC18775c);
        }
        Object obj = c19395p.f62118a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19395p.f62120c;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        C8541r.m11034b(obj);
                        return Unit.f64582a;
                    }
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                if (str2 == null) {
                    InterfaceC3125i interfaceC3125iM25707b = m25707b();
                    C19397Q c19397q = new C19397Q(str, null);
                    c19395p.f62120c = 1;
                } else {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, m25710c());
                        byte[] bytes = str2.getBytes(C1711b.f5563b);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        Pair pair = new Pair(cipher.doFinal(bytes), cipher.getIV());
                        byte[] bArr = (byte[]) pair.getFirst();
                        byte[] bArr2 = (byte[]) pair.getSecond();
                        InterfaceC3125i interfaceC3125iM25707b2 = m25707b();
                        C19400S c19400s = new C19400S(str, bArr, bArr2, null);
                        c19395p.f62120c = 2;
                    } catch (Exception unused) {
                        return Unit.f64582a;
                    }
                }
                return enumC18475a;
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
    }
}
