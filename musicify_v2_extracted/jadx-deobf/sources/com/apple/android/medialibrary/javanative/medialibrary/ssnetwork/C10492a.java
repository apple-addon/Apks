package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.C16311C;
import com.google.gson.GsonBuilder;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10492a {
    /* JADX INFO: renamed from: a */
    public static LookupItem.LookupItemPtr m15057a(CollectionItemView collectionItemView) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        String json = gsonBuilder.create().toJson(collectionItemView);
        new GsonBuilder().setPrettyPrinting().serializeNulls().create().toJson(collectionItemView);
        json.length();
        LookupItem.LookupItemPtr lookupItemPtrCreateWithJSONByteArray = null;
        try {
            byte[] bytes = json.getBytes(C16311C.UTF8_NAME);
            int length = bytes.length;
            lookupItemPtrCreateWithJSONByteArray = LookupItem.LookupItemPtr.createWithJSONByteArray(bytes, bytes.length);
            lookupItemPtrCreateWithJSONByteArray.get().setValueForKeyLongLong("persistentId", collectionItemView.getPersistentId());
            return lookupItemPtrCreateWithJSONByteArray;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return lookupItemPtrCreateWithJSONByteArray;
        }
    }
}
