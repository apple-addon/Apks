package p713jb;

import ai.C8540q;
import ai.C8541r;
import android.net.Uri;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: jb.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19495t implements JsonDeserializer<Uri>, JsonSerializer<Uri> {
    @Override // com.google.gson.JsonDeserializer
    public final Uri deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object objM11033a;
        C19981l.m26525g(json, "json");
        try {
            objM11033a = Uri.parse(json.getAsString());
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Uri uri = Uri.EMPTY;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = uri;
        }
        C19981l.m26524f(objM11033a, "getOrDefault(...)");
        return (Uri) objM11033a;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Uri uri, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive(String.valueOf(uri));
    }
}
