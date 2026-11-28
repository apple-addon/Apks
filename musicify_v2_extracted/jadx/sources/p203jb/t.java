package p203jb;

import android.net.Uri;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements JsonDeserializer<Uri>, JsonSerializer<Uri> {
    @Override // com.google.gson.JsonDeserializer
    public final Uri deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object objA;
        l.g(json, "json");
        try {
            objA = Uri.parse(json.getAsString());
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Uri uri = Uri.EMPTY;
        if (objA instanceof q.a) {
            objA = uri;
        }
        l.f(objA, "getOrDefault(...)");
        return (Uri) objA;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Uri uri, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive(String.valueOf(uri));
    }
}
