package p038be;

import I3.C1283d;
import K9.i;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3122k extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f36020e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f36021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f36022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f36019d = {"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
    public static final Parcelable.Creator<C3122k> CREATOR = new X();

    static {
        i iVar = new i();
        iVar.f10728a = new HashMap();
        iVar.f10729b = new HashMap();
        iVar.f10730c = new HashMap();
        iVar.b(4, "com.google.android.gms.cast.metadata.CREATION_DATE", "creationDateTime");
        iVar.b(4, "com.google.android.gms.cast.metadata.RELEASE_DATE", "releaseDate");
        iVar.b(4, "com.google.android.gms.cast.metadata.BROADCAST_DATE", "originalAirdate");
        iVar.b(1, "com.google.android.gms.cast.metadata.TITLE", "title");
        iVar.b(1, "com.google.android.gms.cast.metadata.SUBTITLE", "subtitle");
        iVar.b(1, "com.google.android.gms.cast.metadata.ARTIST", "artist");
        iVar.b(1, "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "albumArtist");
        iVar.b(1, "com.google.android.gms.cast.metadata.ALBUM_TITLE", "albumName");
        iVar.b(1, "com.google.android.gms.cast.metadata.COMPOSER", "composer");
        iVar.b(2, "com.google.android.gms.cast.metadata.DISC_NUMBER", "discNumber");
        iVar.b(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER", "trackNumber");
        iVar.b(2, "com.google.android.gms.cast.metadata.SEASON_NUMBER", "season");
        iVar.b(2, "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "episode");
        iVar.b(1, "com.google.android.gms.cast.metadata.SERIES_TITLE", "seriesTitle");
        iVar.b(1, "com.google.android.gms.cast.metadata.STUDIO", "studio");
        iVar.b(2, "com.google.android.gms.cast.metadata.WIDTH", "width");
        iVar.b(2, "com.google.android.gms.cast.metadata.HEIGHT", "height");
        iVar.b(1, "com.google.android.gms.cast.metadata.LOCATION_NAME", "location");
        iVar.b(3, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "latitude");
        iVar.b(3, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "longitude");
        iVar.b(5, "com.google.android.gms.cast.metadata.SECTION_DURATION", "sectionDuration");
        iVar.b(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "sectionStartTimeInMedia");
        iVar.b(5, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "sectionStartAbsoluteTime");
        iVar.b(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "sectionStartTimeInContainer");
        iVar.b(2, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID", "queueItemId");
        iVar.b(1, "com.google.android.gms.cast.metadata.BOOK_TITLE", "bookTitle");
        iVar.b(2, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "chapterNumber");
        iVar.b(1, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "chapterTitle");
        f36020e = iVar;
    }

    public C3122k() {
        this(0);
    }

    public static void b0(int i10, String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        Integer num = (Integer) ((HashMap) f36020e.f10730c).get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == i10 || iIntValue == 0) {
            return;
        }
        String str2 = f36019d[i10];
        throw new IllegalArgumentException(C1283d.e(new StringBuilder(str.length() + 21 + String.valueOf(str2).length()), "Value for ", str, " must be a ", str2));
    }

    public static boolean g0(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !g0((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final void a0(String str, String str2) {
        b0(1, str);
        this.f36022b.putString(str, str2);
    }

    public final JSONObject d0() {
        ArrayList arrayList;
        Iterator it;
        Bundle bundle;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("metadataType", this.f36023c);
                while (true) {
                    boolean zHasNext = it.hasNext();
                    bundle = this.f36022b;
                    if (!zHasNext) {
                        break;
                    }
                    String str = (String) it.next();
                    if (str != null && bundle.containsKey(str)) {
                        i iVar = f36020e;
                        String str2 = (String) ((HashMap) iVar.f10728a).get(str);
                        if (str2 != null) {
                            Integer num = (Integer) ((HashMap) iVar.f10730c).get(str);
                            int iIntValue = num != null ? num.intValue() : 0;
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    jSONObject.put(str2, bundle.getInt(str));
                                } else if (iIntValue == 3) {
                                    jSONObject.put(str2, bundle.getDouble(str));
                                } else if (iIntValue != 4) {
                                    if (iIntValue == 5) {
                                        long j10 = bundle.getLong(str);
                                        Pattern pattern = C4992a.f58768a;
                                        jSONObject.put(str2, j10 / 1000.0d);
                                    }
                                }
                            }
                            jSONObject.put(str2, bundle.getString(str));
                        }
                    }
                }
            } catch (JSONException unused) {
            }
            it = arrayList.iterator();
            for (String str3 : bundle.keySet()) {
                if (!str3.startsWith("com.google.")) {
                    Object obj = bundle.get(str3);
                    if (obj instanceof String) {
                        jSONObject.put(str3, obj);
                    } else if (obj instanceof Integer) {
                        jSONObject.put(str3, obj);
                    } else if (obj instanceof Double) {
                        jSONObject.put(str3, obj);
                    }
                }
            }
        } catch (JSONException unused2) {
        }
        JSONArray jSONArrayB = p165he.a.b(this.f36021a);
        if (jSONArrayB.length() != 0) {
            try {
                jSONObject.put("images", jSONArrayB);
            } catch (JSONException unused3) {
            }
        }
        arrayList = new ArrayList();
        int i10 = this.f36023c;
        if (i10 == 0) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 1) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 2) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i10 == 3) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 4) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i10 == 5) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3122k)) {
            return false;
        }
        C3122k c3122k = (C3122k) obj;
        return g0(this.f36022b, c3122k.f36022b) && this.f36021a.equals(c3122k.f36021a);
    }

    public final void f0(JSONObject jSONObject) {
        Bundle bundle = this.f36022b;
        bundle.clear();
        ArrayList arrayList = this.f36021a;
        arrayList.clear();
        this.f36023c = 0;
        try {
            this.f36023c = jSONObject.getInt("metadataType");
        } catch (JSONException unused) {
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray != null) {
            p165he.a.a(arrayList, jSONArrayOptJSONArray);
        }
        ArrayList arrayList2 = new ArrayList();
        int i10 = this.f36023c;
        if (i10 == 0) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 1) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 2) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i10 == 3) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i10 == 4) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i10 == 5) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        HashSet hashSet = new HashSet(arrayList2);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && !"metadataType".equals(next)) {
                    i iVar = f36020e;
                    String str = (String) ((HashMap) iVar.f10729b).get(next);
                    if (str == null) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof String) {
                            bundle.putString(next, (String) obj);
                        } else if (obj instanceof Integer) {
                            bundle.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Double) {
                            bundle.putDouble(next, ((Double) obj).doubleValue());
                        }
                    } else if (hashSet.contains(str)) {
                        try {
                            Object obj2 = jSONObject.get(next);
                            if (obj2 != null) {
                                Integer num = (Integer) ((HashMap) iVar.f10730c).get(str);
                                int iIntValue = num != null ? num.intValue() : 0;
                                if (iIntValue != 1) {
                                    if (iIntValue != 2) {
                                        if (iIntValue == 3) {
                                            double dOptDouble = jSONObject.optDouble(next);
                                            if (!Double.isNaN(dOptDouble)) {
                                                bundle.putDouble(str, dOptDouble);
                                            }
                                        } else if (iIntValue != 4) {
                                            if (iIntValue == 5) {
                                                long jOptLong = jSONObject.optLong(next);
                                                Pattern pattern = C4992a.f58768a;
                                                bundle.putLong(str, jOptLong * 1000);
                                            }
                                        } else if (obj2 instanceof String) {
                                            String str2 = (String) obj2;
                                            if (p165he.a.c(str2) != null) {
                                                bundle.putString(str, str2);
                                            }
                                        }
                                    } else if (obj2 instanceof Integer) {
                                        bundle.putInt(str, ((Integer) obj2).intValue());
                                    }
                                } else if (obj2 instanceof String) {
                                    bundle.putString(str, (String) obj2);
                                }
                            }
                        } catch (JSONException unused2) {
                        }
                    }
                }
            }
        } catch (JSONException unused3) {
        }
    }

    public final int hashCode() {
        int iHashCode = 17;
        Bundle bundle = this.f36022b;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.f36021a.hashCode() + (iHashCode * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.v(parcel, 2, this.f36021a);
        C4609h0.k(parcel, 3, this.f36022b);
        int i11 = this.f36023c;
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(i11);
        C4609h0.y(parcel, iX);
    }

    public C3122k(int i10) {
        this(new ArrayList(), new Bundle(), i10);
    }

    public C3122k(ArrayList arrayList, Bundle bundle, int i10) {
        this.f36021a = arrayList;
        this.f36022b = bundle;
        this.f36023c = i10;
    }
}
