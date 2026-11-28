package Sg;

import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p229kg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f20643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f20644b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public c(f fVar) {
        this.f20644b = fVar;
    }

    public final File a() {
        if (this.f20643a == null) {
            synchronized (this) {
                try {
                    if (this.f20643a == null) {
                        f fVar = this.f20644b;
                        fVar.a();
                        this.f20643a = new File(fVar.f62893a.getFilesDir(), "PersistedInstallation." + this.f20644b.d() + ".json");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f20643a;
    }

    public final void b(Sg.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f20626b);
            jSONObject.put("Status", aVar.f20627c.ordinal());
            jSONObject.put("AuthToken", aVar.f20628d);
            jSONObject.put("RefreshToken", aVar.f20629e);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f20631g);
            jSONObject.put("ExpiresInSecs", aVar.f20630f);
            jSONObject.put("FisError", aVar.f20632h);
            f fVar = this.f20644b;
            fVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", fVar.f62893a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(C.UTF8_NAME));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(a())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final Sg.a c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[C.ROLE_FLAG_HAS_CHAPTER_TRACK];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, C.ROLE_FLAG_HAS_CHAPTER_TRACK);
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
        int i11 = d.f20645a;
        if (aVar == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        a aVar2 = a.values()[iOptInt];
        if (aVar2 != null) {
            return new Sg.a(strOptString, aVar2, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        throw new NullPointerException("Null registrationStatus");
    }
}
