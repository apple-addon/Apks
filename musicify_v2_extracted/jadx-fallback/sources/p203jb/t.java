package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements com.google.gson.JsonDeserializer<android.net.Uri>, com.google.gson.JsonSerializer<android.net.Uri> {
    @Override // com.google.gson.JsonDeserializer
    public final android.net.Uri deserialize(com.google.gson.JsonElement r1, java.lang.reflect.Type r2, com.google.gson.JsonDeserializationContext r3) {
            r0 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = r1.getAsString()     // Catch: java.lang.Throwable -> Le
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> Le
            goto L13
        Le:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L13:
            android.net.Uri r1 = android.net.Uri.EMPTY
            boolean r2 = r0 instanceof ai.q.a
            if (r2 == 0) goto L1a
            r0 = r1
        L1a:
            java.lang.String r1 = "getOrDefault(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.net.Uri r0 = (android.net.Uri) r0
            return r0
    }

    @Override // com.google.gson.JsonSerializer
    public final com.google.gson.JsonElement serialize(android.net.Uri r1, java.lang.reflect.Type r2, com.google.gson.JsonSerializationContext r3) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            return r0
    }
}
