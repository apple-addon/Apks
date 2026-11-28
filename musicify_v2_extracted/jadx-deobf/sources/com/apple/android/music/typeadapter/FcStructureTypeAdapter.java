package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.firebase.messaging.Constants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class FcStructureTypeAdapter extends TypeAdapter<PageModule> {
    private final ArtworkUrlTypeAdapter artworkAdapter = new ArtworkUrlTypeAdapter();

    private void readChildrenArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            PageModule modelObject = readModelObject(jsonReader);
            if (modelObject != null) {
                arrayListM3234d.add(modelObject);
            }
        }
        jsonReader.endArray();
        arrayListM3234d.trimToSize();
        pageModule.setChildren(arrayListM3234d);
    }

    private void readContentArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            String contentId = readContentId(jsonReader);
            if (contentId != null) {
                arrayListM3234d.add(contentId);
            }
        }
        jsonReader.endArray();
        if (arrayListM3234d.isEmpty()) {
            return;
        }
        arrayListM3234d.trimToSize();
        pageModule.setContentIds(arrayListM3234d);
    }

    private String readContentId(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextOptionalString = null;
        while (jsonReader.hasNext()) {
            if ("contentId".equals(jsonReader.nextName())) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return strNextOptionalString;
    }

    private Object readLink(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        String strNextOptionalString2 = null;
        String strNextOptionalString3 = null;
        String strNextOptionalString4 = null;
        String strNextOptionalString5 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("type".equals(strNextName)) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if ("contentId".equals(strNextName)) {
                strNextOptionalString5 = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if (Constants.ScionAnalytics.PARAM_LABEL.equals(strNextName)) {
                strNextOptionalString2 = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if ("url".equals(strNextName)) {
                strNextOptionalString3 = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if (InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET.equals(strNextName)) {
                strNextOptionalString4 = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(strNextOptionalString)) {
            return strNextOptionalString5;
        }
        Link link = new Link();
        link.setLabel(strNextOptionalString2);
        link.setUrl(strNextOptionalString3);
        if (strNextOptionalString4 != null) {
            link.setExternal("external".equals(strNextOptionalString4));
        }
        return link;
    }

    private void readLinksArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            Object link = readLink(jsonReader);
            if (link instanceof String) {
                arrayListM3234d.add((String) link);
            } else if (link instanceof Link) {
                arrayList.add((Link) link);
            }
        }
        jsonReader.endArray();
        arrayList.trimToSize();
        arrayListM3234d.trimToSize();
        if (!arrayList.isEmpty()) {
            arrayList.trimToSize();
            pageModule.setLinks(arrayList);
        }
        if (arrayListM3234d.isEmpty()) {
            return;
        }
        arrayListM3234d.trimToSize();
        pageModule.setContentIds(arrayListM3234d);
    }

    private PageModule readModelObject(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        boolean z10 = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (!z10) {
                jsonReader.skipValue();
            } else if ("name".equals(strNextName.toLowerCase()) || "title".equals(strNextName)) {
                pageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("adamId".equals(strNextName)) {
                pageModule.setId(jsonReader.nextString());
            } else if ("Description".equals(strNextName)) {
                pageModule.setDescription(TypeAdapterUtil.nextHTMLString(jsonReader));
            } else if ("fcKind".equals(strNextName)) {
                int iNextInt = jsonReader.nextInt();
                boolean zIsValidFcKind = isValidFcKind(iNextInt);
                pageModule.setKind(iNextInt);
                z10 = zIsValidFcKind;
            } else if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(strNextName)) {
                readContentArray(jsonReader, pageModule);
            } else if ("links".equals(strNextName)) {
                readLinksArray(jsonReader, pageModule);
            } else if (OfferKt.LINK_OFFER.equals(strNextName)) {
                Object link = readLink(jsonReader);
                if (link instanceof String) {
                    pageModule.setContentIds(new ArrayList(Collections.singletonList((String) link)));
                } else {
                    pageModule.setLinks(new ArrayList(Collections.singletonList((Link) link)));
                }
            } else if ("children".equals(strNextName)) {
                readChildrenArray(jsonReader, pageModule);
            } else if ("artwork".equals(strNextName)) {
                pageModule.setImageUrl(this.artworkAdapter.read(jsonReader));
            } else if ("seeAllUrl".equals(strNextName)) {
                pageModule.setRoomUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("designBadge".equals(strNextName)) {
                pageModule.setBadge(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("designTag".equals(strNextName)) {
                pageModule.setTag(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("displayStyle".equals(strNextName)) {
                pageModule.setViewDisplayType(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("separatorOverride".equals(strNextName)) {
                pageModule.setSeparatorOverride(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (z10) {
            return pageModule;
        }
        return null;
    }

    public boolean isValidFcKind(int i10) {
        if (i10 == 83 || i10 == 330 || i10 == 332 || i10 == 345 || i10 == 367 || i10 == 391 || i10 == 394 || i10 == 407 || i10 == 410 || i10 == 382 || i10 == 383 || i10 == 401 || i10 == 402 || i10 == 404 || i10 == 405) {
            return true;
        }
        switch (i10) {
            case 315:
            case 316:
            case 317:
                return true;
            default:
                switch (i10) {
                    case 320:
                    case 321:
                    case 322:
                    case 323:
                        return true;
                    default:
                        switch (i10) {
                            case 326:
                            case 327:
                            case 328:
                                return true;
                            default:
                                switch (i10) {
                                    case 336:
                                    case 337:
                                    case 338:
                                    case 339:
                                        return true;
                                    default:
                                        switch (i10) {
                                            case 353:
                                            case 354:
                                            case 355:
                                            case 356:
                                                return true;
                                            default:
                                                switch (i10) {
                                                    case 385:
                                                    case 386:
                                                    case 387:
                                                    case 388:
                                                    case 389:
                                                        return true;
                                                    default:
                                                        return false;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        PageModule modelObject = null;
        while (jsonReader.hasNext()) {
            if ("model".equals(jsonReader.nextName())) {
                modelObject = readModelObject(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return modelObject;
    }
}
