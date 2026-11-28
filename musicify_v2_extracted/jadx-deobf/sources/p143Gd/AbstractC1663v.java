package p143Gd;

import android.util.JsonReader;
import android.util.JsonToken;
import com.google.auto.value.AutoValue;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: Gd.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC1663v {
    /* JADX INFO: renamed from: a */
    public static C1653l m2793a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C1653l c1653l = new C1653l(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c1653l;
                    }
                    C1653l c1653l2 = new C1653l(jsonReader.nextLong());
                    jsonReader.close();
                    return c1653l2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th2) {
            jsonReader.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo2790b();
}
