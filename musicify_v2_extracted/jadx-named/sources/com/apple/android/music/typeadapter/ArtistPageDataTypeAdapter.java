package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.ArtistPageData;
import com.apple.android.music.model.HeroImage;
import com.apple.android.music.model.PageData;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtistPageDataTypeAdapter extends TypeAdapter<PageData> {
    private void readAdamIdArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            if (strNextOptionalString != null) {
                arrayListM3234d.add(strNextOptionalString);
            }
        }
        jsonReader.endArray();
        if (arrayListM3234d.isEmpty()) {
            return;
        }
        arrayListM3234d.trimToSize();
        pageModule.setContentIds(arrayListM3234d);
    }

    private void readContentArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            PageModule pageModuleObject = readPageModuleObject(jsonReader);
            if (pageModuleObject != null) {
                arrayListM3234d.add(pageModuleObject);
            }
        }
        jsonReader.endArray();
        arrayListM3234d.trimToSize();
        pageModule.setChildren(arrayListM3234d);
    }

    private void readHeroImage(JsonReader jsonReader, ArtistPageData artistPageData) throws IOException {
        HeroImage heroImage = new HeroImage();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("artwork".equals(strNextName)) {
                heroImage.setImageUrl(new ArtworkUrlTypeAdapter().read(jsonReader));
            } else if ("safeCropCodes".equals(strNextName)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("true".equals(jsonReader.nextString())) {
                        heroImage.addCropCode(strNextName2);
                    }
                }
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        artistPageData.setHeroImage(heroImage);
    }

    private PageModule readPageModuleObject(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("title".equals(strNextName)) {
                pageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("dkExternalId".equals(strNextName)) {
                String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                if (Relationship.SONG_RELATIONSHIP_KEY.equals(strNextOptionalString)) {
                    pageModule.setGroupedCollection(true);
                    pageModule.setContentType(1);
                } else if (Relationship.PLAYLIST_RELATIONSHIP_KEY.equals(strNextOptionalString)) {
                    pageModule.setContentType(4);
                } else if (Relationship.ALBUM_RELATIONSHIP_KEY.equals(strNextOptionalString)) {
                    pageModule.setContentType(3);
                } else if ("musicVideo".equalsIgnoreCase(strNextOptionalString)) {
                    pageModule.setContentType(2);
                }
            } else if ("adamIds".equals(strNextName)) {
                readAdamIdArray(jsonReader, pageModule);
            } else if ("seeAllUrl".equals(strNextName)) {
                pageModule.setRoomUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("sectionName".equals(strNextName)) {
                pageModule.setSectionName(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return pageModule;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageData pageData) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageData read(JsonReader jsonReader) throws IOException {
        ArtistPageData artistPageData = new ArtistPageData();
        new ArrayList();
        jsonReader.beginObject();
        PageModule pageModule = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("id".equals(strNextName)) {
                artistPageData.setId(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(strNextName)) {
                if (pageModule == null) {
                    pageModule = new PageModule();
                }
                readContentArray(jsonReader, pageModule);
            } else if ("heroImage".equals(strNextName)) {
                readHeroImage(jsonReader, artistPageData);
            } else if ("artistContainerUrl".equals(strNextName)) {
                artistPageData.setArtistContainerUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("featuredRelease".equals(strNextName)) {
                artistPageData.setFeaturedRelease(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        artistPageData.setRootPageModule(pageModule);
        if (pageModule != null) {
            for (PageModule pageModule2 : pageModule.getChildren()) {
                if ("featuredRelease".equals(pageModule2.getSectionName())) {
                    artistPageData.setFeaturedReleaseContentType(pageModule2.getContentType());
                    break;
                }
            }
        }
        return artistPageData;
    }
}
