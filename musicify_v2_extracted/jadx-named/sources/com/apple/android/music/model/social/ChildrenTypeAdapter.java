package com.apple.android.music.model.social;

import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PageModuleExtras;
import com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter;
import com.apple.android.music.typeadapter.TypeAdapterUtil;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChildrenTypeAdapter extends TypeAdapter<PageModule> {
    private ArtworkUrlTypeAdapter artworkAdapter;
    PageModule parent;

    public ChildrenTypeAdapter() {
        this.parent = new PageModule();
    }

    private List<String> readAlternateIds(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(1);
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        return arrayList;
    }

    private void readChildrenArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            PageModule pageModule2 = new PageModule();
            PageModuleExtras pageModuleExtras = new PageModuleExtras();
            int iNextInt = -1;
            boolean z10 = true;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if ("contentId".equals(strNextName) || "id".equals(strNextName)) {
                    String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                    if (strNextOptionalString != null) {
                        arrayList.add(strNextOptionalString);
                        pageModule2.setId(strNextOptionalString);
                        pageModuleExtras.setContentId(strNextOptionalString);
                    }
                } else {
                    if ("children".equals(strNextName)) {
                        readChildrenArray(jsonReader, pageModule2);
                    } else if ("reason".equals(strNextName)) {
                        String reason = readReason(jsonReader);
                        pageModuleExtras.setReason(reason);
                        pageModule2.setReason(reason);
                    } else if ("viewType".equals(strNextName)) {
                        readViewType(jsonReader, pageModule2);
                        pageModule2.setGroupedCollection(pageModule2.getKind() == 56);
                    } else if ("timestamp".equals(strNextName)) {
                        pageModule2.setTimeStamp(jsonReader.nextString());
                    } else if ("isUnavailableInAppleMusic".equals(strNextName)) {
                        pageModule2.setUnavailableInAppleMusic("true".equals(jsonReader.nextString()));
                    } else if ("contentType".equals(strNextName)) {
                        iNextInt = jsonReader.nextInt();
                    } else if ("artwork".equals(strNextName)) {
                        if (this.artworkAdapter == null) {
                            this.artworkAdapter = new ArtworkUrlTypeAdapter();
                        }
                        pageModule2.setImageUrl(this.artworkAdapter.read(jsonReader));
                    } else if ("source".equals(strNextName)) {
                        pageModuleExtras.setSource(jsonReader.nextString());
                    } else if ("altIds".equals(strNextName)) {
                        pageModule2.setAlternateIds(readAlternateIds(jsonReader));
                    } else if ("actionText".equals(strNextName)) {
                        pageModule2.setCaption(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                    z10 = false;
                }
            }
            if (!z10) {
                if (iNextInt >= 0) {
                    pageModule2.setKind(iNextInt);
                }
                arrayListM3234d.add(pageModule2);
            } else if (iNextInt >= 0) {
                pageModule2.setContentType(iNextInt);
            }
            if (iNextInt == 13) {
                map.put(pageModule2.getId(), pageModule2);
                arrayList.remove(pageModule2.getId());
            } else if (pageModuleExtras.getContentId() != null) {
                map2.put(pageModuleExtras.getContentId(), pageModuleExtras);
            }
            jsonReader.endObject();
        }
        jsonReader.endArray();
        if (!arrayList.isEmpty()) {
            pageModule.setContentIds(arrayList);
        }
        if (!map2.isEmpty()) {
            pageModule.setRecommendedProfilesToSocialNetworks(map2);
        }
        if (!map.isEmpty()) {
            pageModule.setStaticContentItems(map);
        }
        if (arrayListM3234d.isEmpty()) {
            return;
        }
        pageModule.setChildren(arrayListM3234d);
    }

    private String readReason(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("stringForDisplay".equals(jsonReader.nextName())) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return strNextString;
    }

    private void readViewType(JsonReader jsonReader, PageModule pageModule) throws IOException {
        pageModule.setKind(new PageModuleKindTypeAdapter(pageModule, TypeAdapterUtil.nextOptionalString(jsonReader)).read(jsonReader).intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        readChildrenArray(jsonReader, this.parent);
        return this.parent;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }

    public ChildrenTypeAdapter(PageModule pageModule) {
        this.parent = pageModule;
    }
}
