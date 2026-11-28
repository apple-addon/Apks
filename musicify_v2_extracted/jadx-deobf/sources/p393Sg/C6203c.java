package p393Sg;

import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kg.C19945f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Sg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6203c {

    /* JADX INFO: renamed from: a */
    public File f20905a;

    /* JADX INFO: renamed from: b */
    public final C19945f f20906b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Sg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a ATTEMPT_MIGRATION;
        public static final a NOT_GENERATED;
        public static final a REGISTERED;
        public static final a REGISTER_ERROR;
        public static final a UNREGISTERED;

        static {
            a aVar = new a("ATTEMPT_MIGRATION", 0);
            ATTEMPT_MIGRATION = aVar;
            a aVar2 = new a("NOT_GENERATED", 1);
            NOT_GENERATED = aVar2;
            a aVar3 = new a("UNREGISTERED", 2);
            UNREGISTERED = aVar3;
            a aVar4 = new a("REGISTERED", 3);
            REGISTERED = aVar4;
            a aVar5 = new a("REGISTER_ERROR", 4);
            REGISTER_ERROR = aVar5;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C6203c(C19945f c19945f) {
        this.f20906b = c19945f;
    }

    /* JADX INFO: renamed from: a */
    public final File m8477a() {
        if (this.f20905a == null) {
            synchronized (this) {
                try {
                    if (this.f20905a == null) {
                        C19945f c19945f = this.f20906b;
                        c19945f.m26416a();
                        this.f20905a = new File(c19945f.f64510a.getFilesDir(), "PersistedInstallation." + this.f20906b.m26418d() + ".json");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f20905a;
    }

    /* JADX INFO: renamed from: b */
    public final void m8478b(C6201a c6201a) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", c6201a.f20888b);
            jSONObject.put("Status", c6201a.f20889c.ordinal());
            jSONObject.put("AuthToken", c6201a.f20890d);
            jSONObject.put("RefreshToken", c6201a.f20891e);
            jSONObject.put("TokenCreationEpochInSecs", c6201a.f20893g);
            jSONObject.put("ExpiresInSecs", c6201a.f20892f);
            jSONObject.put("FisError", c6201a.f20894h);
            C19945f c19945f = this.f20906b;
            c19945f.m26416a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", c19945f.f64510a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(C16311C.UTF8_NAME));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m8477a())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final C6201a m8479c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK];
        try {
            FileInputStream fileInputStream = new FileInputStream(m8477a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    if (i10 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        a aVar = a.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", aVar.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i11 = AbstractC6204d.f20907a;
        if (aVar == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        a aVar2 = a.values()[iOptInt];
        if (aVar2 != null) {
            return new C6201a(strOptString, aVar2, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        throw new NullPointerException("Null registrationStatus");
    }
}
