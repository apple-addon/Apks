package com.apple.android.music.typeadapter;

import com.apple.android.music.data.subscription.Subscription2;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionsTypeAdapter extends TypeAdapter<List<Subscription2>> {
    private Subscription2 getMusicRelatedSubscription(JsonReader jsonReader) throws IOException {
        Subscription2 subscription2 = new Subscription2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("isAutoRenewEnabled".equals(strNextName)) {
                subscription2.setAutoRenewEnabled(jsonReader.nextBoolean());
            } else if ("isEligibleForTrialCancellation".equals(strNextName)) {
                subscription2.setEligibleForTrialCancellation(jsonReader.nextBoolean());
            } else if ("isInFreeTrialPeriod".equals(strNextName)) {
                subscription2.setInFreeTrialPeriod(jsonReader.nextBoolean());
            } else if ("subscriptionId".equals(strNextName)) {
                subscription2.setSubscriptionId(jsonReader.nextString());
            } else if ("serviceType".equals(strNextName)) {
                subscription2.setServiceType(jsonReader.nextString());
            } else if ("childSubscriptions".equals(strNextName)) {
                ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
                while (jsonReader.hasNext()) {
                    Subscription2 musicRelatedSubscription = getMusicRelatedSubscription(jsonReader);
                    if (musicRelatedSubscription != null) {
                        arrayListM3234d.add(musicRelatedSubscription);
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if ("bundle".equalsIgnoreCase(subscription2.getServiceType()) || "music".equalsIgnoreCase(subscription2.getServiceType())) {
            return subscription2;
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<Subscription2> list) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public List<Subscription2> read(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return arrayList;
        }
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            Subscription2 musicRelatedSubscription = getMusicRelatedSubscription(jsonReader);
            if (musicRelatedSubscription != null) {
                arrayList.add(musicRelatedSubscription);
            }
        }
        jsonReader.endArray();
        return arrayList;
    }
}
