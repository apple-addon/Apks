package be;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174I3.C2212d;
import p222K9.C3252i;
import p675he.C18957a;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9998k extends AbstractC21206a {

    /* JADX INFO: renamed from: e */
    public static final C3252i f36579e;

    /* JADX INFO: renamed from: a */
    public final ArrayList f36580a;

    /* JADX INFO: renamed from: b */
    public final Bundle f36581b;

    /* JADX INFO: renamed from: c */
    public int f36582c;

    /* JADX INFO: renamed from: d */
    public static final String[] f36578d = {"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
    public static final Parcelable.Creator<C9998k> CREATOR = new C9975X();

    static {
        C3252i c3252i = new C3252i();
        c3252i.f10850a = new HashMap();
        c3252i.f10851b = new HashMap();
        c3252i.f10852c = new HashMap();
        c3252i.m5104b(4, "com.google.android.gms.cast.metadata.CREATION_DATE", "creationDateTime");
        c3252i.m5104b(4, "com.google.android.gms.cast.metadata.RELEASE_DATE", "releaseDate");
        c3252i.m5104b(4, "com.google.android.gms.cast.metadata.BROADCAST_DATE", "originalAirdate");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.TITLE", "title");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.SUBTITLE", "subtitle");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.ARTIST", "artist");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "albumArtist");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.ALBUM_TITLE", "albumName");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.COMPOSER", "composer");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.DISC_NUMBER", "discNumber");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER", "trackNumber");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.SEASON_NUMBER", "season");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "episode");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.SERIES_TITLE", "seriesTitle");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.STUDIO", "studio");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.WIDTH", "width");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.HEIGHT", "height");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.LOCATION_NAME", "location");
        c3252i.m5104b(3, "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "latitude");
        c3252i.m5104b(3, "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "longitude");
        c3252i.m5104b(5, "com.google.android.gms.cast.metadata.SECTION_DURATION", "sectionDuration");
        c3252i.m5104b(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "sectionStartTimeInMedia");
        c3252i.m5104b(5, "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "sectionStartAbsoluteTime");
        c3252i.m5104b(5, "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "sectionStartTimeInContainer");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID", "queueItemId");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.BOOK_TITLE", "bookTitle");
        c3252i.m5104b(2, "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "chapterNumber");
        c3252i.m5104b(1, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "chapterTitle");
        f36579e = c3252i;
    }

    public C9998k() {
        this(0);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m14235b0(int i10, String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        Integer num = (Integer) ((HashMap) f36579e.f10852c).get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == i10 || iIntValue == 0) {
            return;
        }
        String str2 = f36578d[i10];
        throw new IllegalArgumentException(C2212d.m3578e(new StringBuilder(str.length() + 21 + String.valueOf(str2).length()), "Value for ", str, " must be a ", str2));
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m14236g0(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !m14236g0((Bundle) obj, (Bundle) obj2)) {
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

    /* JADX INFO: renamed from: a0 */
    public final void m14237a0(String str, String str2) {
        m14235b0(1, str);
        this.f36581b.putString(str, str2);
    }

    /* JADX INFO: renamed from: d0 */
    public final JSONObject m14238d0() {
        ArrayList arrayList;
        Iterator it;
        Bundle bundle;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("metadataType", this.f36582c);
                while (true) {
                    boolean zHasNext = it.hasNext();
                    bundle = this.f36581b;
                    if (!zHasNext) {
                        break;
                    }
                    String str = (String) it.next();
                    if (str != null && bundle.containsKey(str)) {
                        C3252i c3252i = f36579e;
                        String str2 = (String) ((HashMap) c3252i.f10850a).get(str);
                        if (str2 != null) {
                            Integer num = (Integer) ((HashMap) c3252i.f10852c).get(str);
                            int iIntValue = num != null ? num.intValue() : 0;
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    jSONObject.put(str2, bundle.getInt(str));
                                } else if (iIntValue == 3) {
                                    jSONObject.put(str2, bundle.getDouble(str));
                                } else if (iIntValue != 4) {
                                    if (iIntValue == 5) {
                                        long j10 = bundle.getLong(str);
                                        Pattern pattern = C18731a.f60326a;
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
        JSONArray jSONArrayM25148b = C18957a.m25148b(this.f36580a);
        if (jSONArrayM25148b.length() != 0) {
            try {
                jSONObject.put("images", jSONArrayM25148b);
            } catch (JSONException unused3) {
            }
        }
        arrayList = new ArrayList();
        int i10 = this.f36582c;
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
        if (!(obj instanceof C9998k)) {
            return false;
        }
        C9998k c9998k = (C9998k) obj;
        return m14236g0(this.f36581b, c9998k.f36581b) && this.f36580a.equals(c9998k.f36580a);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m14239f0(JSONObject jSONObject) {
        Bundle bundle = this.f36581b;
        bundle.clear();
        ArrayList arrayList = this.f36580a;
        arrayList.clear();
        this.f36582c = 0;
        try {
            this.f36582c = jSONObject.getInt("metadataType");
        } catch (JSONException unused) {
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray != null) {
            C18957a.m25147a(arrayList, jSONArrayOptJSONArray);
        }
        ArrayList arrayList2 = new ArrayList();
        int i10 = this.f36582c;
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
                    C3252i c3252i = f36579e;
                    String str = (String) ((HashMap) c3252i.f10851b).get(next);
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
                                Integer num = (Integer) ((HashMap) c3252i.f10852c).get(str);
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
                                                Pattern pattern = C18731a.f60326a;
                                                bundle.putLong(str, jOptLong * 1000);
                                            }
                                        } else if (obj2 instanceof String) {
                                            String str2 = (String) obj2;
                                            if (C18957a.m25149c(str2) != null) {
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
        Bundle bundle = this.f36581b;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.f36580a.hashCode() + (iHashCode * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21494v(parcel, 2, this.f36580a);
        C17167h0.m21483k(parcel, 3, this.f36581b);
        int i11 = this.f36582c;
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(i11);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C9998k(int i10) {
        this(new ArrayList(), new Bundle(), i10);
    }

    public C9998k(ArrayList arrayList, Bundle bundle, int i10) {
        this.f36580a = arrayList;
        this.f36581b = bundle;
        this.f36582c = i10;
    }
}
