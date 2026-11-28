package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.data.subscription.Subscription2>> {
    public SubscriptionsTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.data.subscription.Subscription2 getMusicRelatedSubscription(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.data.subscription.Subscription2 r0 = new com.apple.android.music.data.subscription.Subscription2
            r0.<init>()
            r4.beginObject()
        L8:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L86
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "isAutoRenewEnabled"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L22
            boolean r1 = r4.nextBoolean()
            r0.setAutoRenewEnabled(r1)
            goto L8
        L22:
            java.lang.String r2 = "isEligibleForTrialCancellation"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L32
            boolean r1 = r4.nextBoolean()
            r0.setEligibleForTrialCancellation(r1)
            goto L8
        L32:
            java.lang.String r2 = "isInFreeTrialPeriod"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L42
            boolean r1 = r4.nextBoolean()
            r0.setInFreeTrialPeriod(r1)
            goto L8
        L42:
            java.lang.String r2 = "subscriptionId"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L52
            java.lang.String r1 = r4.nextString()
            r0.setSubscriptionId(r1)
            goto L8
        L52:
            java.lang.String r2 = "serviceType"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L62
            java.lang.String r1 = r4.nextString()
            r0.setServiceType(r1)
            goto L8
        L62:
            java.lang.String r2 = "childSubscriptions"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L82
            java.util.ArrayList r1 = Hd.a.d(r4)
        L6e:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L7e
            com.apple.android.music.data.subscription.Subscription2 r2 = r3.getMusicRelatedSubscription(r4)
            if (r2 == 0) goto L6e
            r1.add(r2)
            goto L6e
        L7e:
            r4.endArray()
            goto L8
        L82:
            r4.skipValue()
            goto L8
        L86:
            r4.endObject()
            java.lang.String r3 = "bundle"
            java.lang.String r4 = r0.getServiceType()
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 != 0) goto La4
            java.lang.String r3 = "music"
            java.lang.String r4 = r0.getServiceType()
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto La2
            goto La4
        La2:
            r3 = 0
            return r3
        La4:
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<com.apple.android.music.data.subscription.Subscription2> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<com.apple.android.music.data.subscription.Subscription2> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L11
            r4.nextNull()
            return r0
        L11:
            r4.beginArray()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L24
            com.apple.android.music.data.subscription.Subscription2 r1 = r3.getMusicRelatedSubscription(r4)
            if (r1 == 0) goto L14
            r0.add(r1)
            goto L14
        L24:
            r4.endArray()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.data.subscription.Subscription2> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.data.subscription.Subscription2> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
