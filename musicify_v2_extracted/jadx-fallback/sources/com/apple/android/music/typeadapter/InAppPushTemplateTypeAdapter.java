package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InAppPushTemplateTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.notifications.CommandPayload> {
    private static final java.lang.String TAG = "InAppPushTemplateTypeAdapter";

    public InAppPushTemplateTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.notifications.CommandPayload read(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            r5.beginObject()
            com.apple.android.music.model.notifications.CommandPayload r4 = new com.apple.android.music.model.notifications.CommandPayload
            r4.<init>()
        L8:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L159
            java.lang.String r0 = r5.nextName()
            java.lang.String r1 = "messageType"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L14c
            java.lang.String r1 = "type"
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto L24
            goto L14c
        L24:
            java.lang.String r2 = "priority"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L44
            com.google.gson.stream.JsonToken r0 = r5.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            if (r0 != r1) goto L3c
            r5.skipValue()
            r0 = -1
            r4.setPriority(r0)
            goto L8
        L3c:
            int r0 = r5.nextInt()
            r4.setPriority(r0)
            goto L8
        L44:
            java.lang.String r2 = "notBefore"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L54
            long r0 = r5.nextLong()
            r4.setNotBefore(r0)
            goto L8
        L54:
            java.lang.String r2 = "notAfter"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L64
            long r0 = r5.nextLong()
            r4.setNotAfter(r0)
            goto L8
        L64:
            java.lang.String r2 = "maxUsage"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L74
            int r0 = r5.nextInt()
            r4.setMaxUsage(r0)
            goto L8
        L74:
            java.lang.String r2 = "template"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L147
            r5.beginObject()
        L7f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L142
            java.lang.String r0 = r5.nextName()
            java.lang.String r2 = "parameters"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L130
            r5.beginArray()
            com.apple.android.music.model.notifications.TemplateParameters r0 = new com.apple.android.music.model.notifications.TemplateParameters
            r0.<init>()
        L99:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L128
            r5.beginObject()
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            java.lang.String r3 = "actionType"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto Lbc
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            r0.setActionType(r2)
            goto L123
        Lbc:
            java.lang.String r3 = "actionUrl"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto Lcf
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            r0.setActionUrl(r2)
            goto L123
        Lcf:
            java.lang.String r3 = "style"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto Le6
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r2 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.getEnum(r2)
            r0.setDisplayStyle(r2)
            goto L123
        Le6:
            boolean r3 = r2.equals(r1)
            if (r3 == 0) goto Lf7
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            r0.setType(r2)
            goto L123
        Lf7:
            java.lang.String r3 = "text"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L10a
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            r0.setText(r2)
            goto L123
        L10a:
            java.lang.String r3 = "compactText"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L11d
            r5.nextName()
            java.lang.String r2 = r5.nextString()
            r0.setCompactText(r2)
            goto L123
        L11d:
            r5.nextName()
            r5.skipValue()
        L123:
            r5.endObject()
            goto L99
        L128:
            r4.setParameters(r0)
            r5.endArray()
            goto L7f
        L130:
            java.lang.String r2 = "url"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L13d
            r5.skipValue()
            goto L7f
        L13d:
            r5.skipValue()
            goto L7f
        L142:
            r5.endObject()
            goto L8
        L147:
            r5.skipValue()
            goto L8
        L14c:
            java.lang.String r0 = r5.nextString()
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.getEnum(r0)
            r4.setMessageType(r0)
            goto L8
        L159:
            r5.endObject()
            return r4
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.notifications.CommandPayload read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.notifications.CommandPayload r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.notifications.CommandPayload r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r2 = (com.apple.android.music.model.notifications.CommandPayload) r2
            r0.write2(r1, r2)
            return
    }
}
