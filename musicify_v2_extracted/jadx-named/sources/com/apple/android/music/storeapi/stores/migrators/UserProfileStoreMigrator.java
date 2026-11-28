package com.apple.android.music.storeapi.stores.migrators;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/UserProfileStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UserProfileStoreMigrator {
    private final String TAG = "UserProfileStoreMigrator";

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"Range"})
    public final ArrayList<UserProfile> convert() {
        Long lValueOf;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        String string6;
        Integer numValueOf7;
        Integer numValueOf8;
        Long lValueOf2;
        ArrayList<UserProfile> arrayList = new ArrayList<>();
        File file = new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), "/mpl_db/accounts.sqlitedb");
        file.toString();
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            String str = null;
            Cursor cursorRawQuery = SQLiteDatabase.openDatabase(absolutePath, null, 1).rawQuery("SELECT * FROM profile;", null);
            C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
            cursorRawQuery.getCount();
            while (cursorRawQuery.moveToNext()) {
                try {
                    lValueOf = Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("entityId")));
                } catch (Exception unused) {
                    lValueOf = str;
                }
                if (lValueOf != 0) {
                    long jLongValue = lValueOf.longValue();
                    try {
                        string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("entityType"));
                    } catch (Exception unused2) {
                        string = str;
                    }
                    try {
                        string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
                    } catch (Exception unused3) {
                        string2 = str;
                    }
                    try {
                        string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PersonalSocialProfile.Attribute.HANDLE));
                    } catch (Exception unused4) {
                        string3 = str;
                    }
                    try {
                        cursorRawQuery.getString(cursorRawQuery.getColumnIndex("bio"));
                    } catch (Exception unused5) {
                    }
                    try {
                        string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("profileImage"));
                    } catch (Exception unused6) {
                        string4 = str;
                    }
                    try {
                        string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("backgroundImage"));
                    } catch (Exception unused7) {
                        string5 = str;
                    }
                    try {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isVerified")));
                    } catch (Exception unused8) {
                        numValueOf = str;
                    }
                    int iIntValue = numValueOf != 0 ? numValueOf.intValue() : 0;
                    try {
                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isFollowable")));
                    } catch (Exception unused9) {
                        numValueOf2 = str;
                    }
                    int iIntValue2 = numValueOf2 != 0 ? numValueOf2.intValue() : 0;
                    try {
                        numValueOf3 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("autoFollowEnable")));
                    } catch (Exception unused10) {
                        numValueOf3 = str;
                    }
                    int iIntValue3 = numValueOf3 != 0 ? numValueOf3.intValue() : 0;
                    try {
                        numValueOf4 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(PersonalSocialProfile.Attribute.IS_PRIVATE)));
                    } catch (Exception unused11) {
                        numValueOf4 = str;
                    }
                    int iIntValue4 = numValueOf4 != 0 ? numValueOf4.intValue() : 0;
                    try {
                        numValueOf5 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isOnBoarded")));
                    } catch (Exception unused12) {
                        numValueOf5 = null;
                    }
                    int iIntValue5 = numValueOf5 != null ? numValueOf5.intValue() : 0;
                    try {
                        numValueOf6 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT)));
                    } catch (Exception unused13) {
                        numValueOf6 = null;
                    }
                    int iIntValue6 = numValueOf6 != null ? numValueOf6.intValue() : 0;
                    try {
                        string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("socialProfileId"));
                    } catch (Exception unused14) {
                        string6 = null;
                    }
                    if (string6 == null) {
                        string6 = "";
                    }
                    int i10 = iIntValue5;
                    try {
                        numValueOf7 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isOnboardingBlocked")));
                    } catch (Exception unused15) {
                        numValueOf7 = null;
                    }
                    int iIntValue7 = numValueOf7 != null ? numValueOf7.intValue() : 0;
                    try {
                        numValueOf8 = Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("isContactsCheckAllowed")));
                    } catch (Exception unused16) {
                        numValueOf8 = null;
                    }
                    int iIntValue8 = numValueOf8 != null ? numValueOf8.intValue() : 0;
                    try {
                        lValueOf2 = Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("discoverabilityConsentVersion")));
                    } catch (Exception unused17) {
                        lValueOf2 = null;
                    }
                    Cursor cursor = cursorRawQuery;
                    long jLongValue2 = lValueOf2 != null ? lValueOf2.longValue() : 0L;
                    int i11 = iIntValue6;
                    UserProfile userProfile = new UserProfile();
                    userProfile.setProfileDSID(jLongValue);
                    userProfile.setEntityType(string);
                    userProfile.setName(string2);
                    userProfile.setHandle(string3);
                    userProfile.setProfileImage(string4 != null ? UserProfileImage.INSTANCE.from(string4) : null);
                    userProfile.setBackgroundImage(string5 != null ? UserProfileImage.INSTANCE.from(string5) : null);
                    userProfile.setVerified(iIntValue != 0);
                    userProfile.setFollowable(Boolean.valueOf(iIntValue2 != 0));
                    userProfile.setAutoFollowEnabled(iIntValue3 != 0);
                    userProfile.setPrivate(iIntValue4 != 0);
                    userProfile.setOnBoarded(i10 != 0);
                    userProfile.setDiscoverableByContact(i11 != 0);
                    userProfile.setSocialProfileId(string6);
                    userProfile.setOnboardingBlocked(iIntValue7 != 0);
                    userProfile.setContactsCheckAllowed(iIntValue8 != 0);
                    userProfile.setDiscoverabilityConsentVersion(jLongValue2);
                    arrayList.add(userProfile);
                    cursorRawQuery = cursor;
                    str = null;
                }
            }
        }
        return arrayList;
    }
}
