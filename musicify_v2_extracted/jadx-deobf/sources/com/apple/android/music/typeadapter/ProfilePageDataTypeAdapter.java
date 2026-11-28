package com.apple.android.music.typeadapter;

import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.ProfilePageData;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import p108F.C1199a;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ProfilePageDataTypeAdapter extends TypeAdapter<ProfilePageData> {
    private void readChildrenArray(JsonReader jsonReader, PageModule pageModule, ProfilePageData profilePageData) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            String contentObject = readContentObject(jsonReader, profilePageData);
            if (contentObject != null) {
                arrayListM3234d.add(contentObject);
            }
        }
        jsonReader.endArray();
        pageModule.setContentIds(arrayListM3234d);
    }

    private String readContentObject(JsonReader jsonReader, ProfilePageData profilePageData) throws IOException {
        jsonReader.beginObject();
        SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_NONE;
        Boolean boolValueOf = Boolean.FALSE;
        String strNextOptionalString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("contentId".equals(strNextName)) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if (SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE.equals(strNextName)) {
                socialProfileStatus = new SocialProfileFollowStatusTypeAdapter().read(jsonReader);
            } else if ("isHidden".equals(strNextName)) {
                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
            } else {
                jsonReader.skipValue();
            }
        }
        profilePageData.profileFollowMap.put(strNextOptionalString, socialProfileStatus);
        profilePageData.contentExtras.put(strNextOptionalString, boolValueOf);
        jsonReader.endObject();
        return strNextOptionalString;
    }

    private PageModule readProfilePageDataSection(JsonReader jsonReader, ProfilePageData profilePageData) throws IOException {
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return pageModule;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("moduleType".equals(strNextName)) {
                pageModule.setModuleType(jsonReader.nextString());
            } else if ("viewType".equals(strNextName)) {
                pageModule.setViewDisplayType(jsonReader.nextString());
            } else if ("seeAllUrl".equals(strNextName)) {
                pageModule.setRoomUrl(jsonReader.nextString());
            } else if ("children".equals(strNextName)) {
                readChildrenArray(jsonReader, pageModule, profilePageData);
            } else if ("isHidden".equals(strNextName)) {
                pageModule.setHiddenOnSocialProfile(jsonReader.nextBoolean());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return pageModule;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ProfilePageData profilePageData) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public ProfilePageData read(JsonReader jsonReader) throws IOException {
        ProfilePageData profilePageData = new ProfilePageData(new PageModule(), new C1199a(), new C1199a());
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            PageModule profilePageDataSection = readProfilePageDataSection(jsonReader, profilePageData);
            if (profilePageDataSection != null) {
                arrayListM3234d.add(profilePageDataSection);
            }
        }
        jsonReader.endArray();
        profilePageData.pageModule.setChildren(arrayListM3234d);
        return profilePageData;
    }
}
