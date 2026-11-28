package com.apple.android.music.model.rooms;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.typeadapter.TypeAdapterUtil;
import com.apple.android.music.typeadapter.UberArtworkTypeAdapter;
import com.apple.mediaservices.amskit.AMSException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p163Hd.C1938a;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiRoomTypeAdapter extends TypeAdapter<PageModule> {
    private PageModule cloneSegmentInformation(PageModule pageModule) {
        PageModule pageModule2 = new PageModule();
        pageModule2.setTitle(pageModule.getTitle());
        pageModule2.setRoomUrl(pageModule.getRoomUrl());
        pageModule2.setDescription(pageModule.getDescription());
        if (pageModule.getSeparatorOverride() != null) {
            pageModule2.setSeparatorOverride(pageModule.getSeparatorOverride().getSeparatorOverrideType());
        }
        if (pageModule.getDisplayType() != null) {
            pageModule2.setViewDisplayType(pageModule.getDisplayType().getDisplayType());
        }
        pageModule2.setKind(pageModule.getKind());
        return pageModule2;
    }

    private List<String> readAdamIds(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            arrayListM3234d.add(String.valueOf(jsonReader.nextString()));
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    private CollectionItemView readLink(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        BaseContentItem baseContentItem = new BaseContentItem(16);
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("url".equals(strNextName)) {
                baseContentItem.setUrl(jsonReader.nextString());
            } else if ("title".equals(strNextName)) {
                baseContentItem.setTitle(jsonReader.nextString());
            } else if (InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET.equals(strNextName)) {
                baseContentItem.setLinkExternal("external".equals(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return baseContentItem;
    }

    private List<PageModule> readSegment(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            arrayList.add(pageModule);
            return arrayList;
        }
        ArrayList<CollectionItemView> arrayList2 = new ArrayList();
        jsonReader.beginObject();
        String strNextString = null;
        boolean zNextBoolean = false;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("title".equals(strNextName)) {
                pageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("fcMetadata".equals(strNextName)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("lockupStyle".equals(jsonReader.nextName())) {
                        String strNextString3 = jsonReader.nextString();
                        if ("Spotlight".equals(strNextString3)) {
                            pageModule.setKind(1);
                        } else if ("Spotlight+ShortCopy".equals(strNextString3) || "Spotlight+Copy".equals(strNextString3)) {
                            pageModule.setKind(2);
                        } else if ("Grid".equals(strNextString3)) {
                            pageModule.setKind(3);
                        } else if ("Grid+ShortCopy".equals(strNextString3) || "Grid+Copy".equals(strNextString3)) {
                            pageModule.setKind(4);
                        } else if ("Default".equals(strNextString3)) {
                            pageModule.setKind(5);
                        } else if ("Default+ShortCopy".equals(strNextString3) || "Default+Copy".equals(strNextString3)) {
                            pageModule.setKind(6);
                        } else if ("Exclusive".equals(strNextString3)) {
                            pageModule.setKind(7);
                        } else if ("Exclusive+ShortCopy".equals(strNextString3) || "Exclusive+Copy".equals(strNextString3)) {
                            pageModule.setKind(8);
                        } else if ("SmallStack".equals(strNextString3)) {
                            pageModule.setKind(9);
                        } else {
                            pageModule.setKind(5);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else if ("adamIds".equals(strNextName)) {
                pageModule.setContentIds(readAdamIds(jsonReader));
            } else if ("seeAllUrl".equals(strNextName)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("url".equals(jsonReader.nextName())) {
                        pageModule.setRoomUrl(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else if ("fcKind".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("displayStyle".equals(strNextName)) {
                strNextString2 = jsonReader.nextString();
            } else if ("children".equals(strNextName)) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList2.add(readLink(jsonReader));
                }
                jsonReader.endArray();
            } else if (AMSException.ErrorDescription.equals(strNextName)) {
                pageModule.setDescription(jsonReader.nextString());
            } else if ("title".equals(strNextName)) {
                pageModule.setTitle(jsonReader.nextString());
            } else if ("separatorOverride".equals(strNextName)) {
                pageModule.setSeparatorOverride(jsonReader.nextString());
            } else if ("listType".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else {
                jsonReader.skipValue();
            }
        }
        if (pageModule.getKind() != 0 || strNextString == null || strNextString2 == null) {
            if (Integer.toString(345).equals(strNextString) && zNextBoolean) {
                pageModule.setViewDisplayType(PageModule.DisplayType.EXPANDED.getDisplayType());
            }
        } else if (strNextString.equals(String.valueOf(405))) {
            if (strNextString2.equals(OfferKt.LINK_OFFER)) {
                pageModule.setKind(13);
            } else if (strNextString2.equals(EnumC13331b.ACTION_CONTEXT_BUTTON)) {
                pageModule.setKind(14);
            }
        } else if (strNextString.equals(String.valueOf(404))) {
            pageModule.setKind(15);
            pageModule.setViewDisplayType(strNextString2);
        }
        if (pageModule.getKind() == 0) {
            pageModule.setKind(5);
        }
        jsonReader.endObject();
        if (arrayList2.isEmpty()) {
            arrayList.add(pageModule);
            return arrayList;
        }
        for (CollectionItemView collectionItemView : arrayList2) {
            PageModule pageModuleCloneSegmentInformation = cloneSegmentInformation(pageModule);
            pageModuleCloneSegmentInformation.setLabel(collectionItemView.getTitle());
            pageModuleCloneSegmentInformation.setUrl(collectionItemView.getUrl());
            pageModuleCloneSegmentInformation.setContentType(collectionItemView.getContentType());
            pageModuleCloneSegmentInformation.setLinkExternal(collectionItemView.isLinkExternal());
            arrayList.add(pageModuleCloneSegmentInformation);
        }
        return arrayList;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        PageModule pageModule2 = null;
        PageModule pageModule3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("pageTitle".equals(strNextName)) {
                if (pageModule2 == null) {
                    pageModule2 = new PageModule();
                }
                pageModule2.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
                pageModule2.setKind(10);
            } else if (AMSException.ErrorDescription.equals(strNextName)) {
                pageModule3 = new PageModule();
                pageModule3.setDescription(TypeAdapterUtil.nextHTMLString(jsonReader));
                pageModule3.setKind(12);
            } else if ("uber".equals(strNextName)) {
                C24287b<String, Integer> c24287b = new UberArtworkTypeAdapter().read(jsonReader);
                if (c24287b != null) {
                    pageModule2 = new PageModule();
                    pageModule2.setImageUrl(c24287b.f82021a);
                    pageModule2.setUberBgColor(c24287b.f82022b.intValue());
                    pageModule2.setUberImage(true);
                    pageModule2.setKind(10);
                }
            } else if ("segments".equals(strNextName)) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList2.addAll(readSegment(jsonReader));
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (pageModule2 != null) {
            arrayList.add(pageModule2);
        }
        if (pageModule3 != null) {
            arrayList.add(pageModule3);
        }
        arrayList.addAll(arrayList2);
        pageModule.setChildren(arrayList);
        return pageModule;
    }
}
