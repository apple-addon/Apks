package p278N4;

import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: N4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3826g {

    /* JADX INFO: renamed from: a */
    public final Bundle f12945a;

    public C3826g(Bundle bundle) {
        this.f12945a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final HashSet m5853a() {
        Bundle bundle = this.f12945a;
        return !bundle.containsKey("allowedPackages") ? new HashSet() : new HashSet(bundle.getStringArrayList("allowedPackages"));
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m5854b() {
        Bundle bundle = this.f12945a;
        return !bundle.containsKey("controlFilters") ? new ArrayList() : new ArrayList(bundle.getParcelableArrayList("controlFilters"));
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m5855c() {
        Bundle bundle = this.f12945a;
        return !bundle.containsKey("groupMemberIds") ? new ArrayList() : new ArrayList(bundle.getStringArrayList("groupMemberIds"));
    }

    /* JADX INFO: renamed from: d */
    public final String m5856d() {
        return this.f12945a.getString("id");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5857e() {
        return (TextUtils.isEmpty(m5856d()) || TextUtils.isEmpty(this.f12945a.getString("name")) || m5854b().contains(null)) ? false : true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MediaRouteDescriptor{ id=");
        sb2.append(m5856d());
        sb2.append(", groupMemberIds=");
        sb2.append(m5855c());
        sb2.append(", name=");
        Bundle bundle = this.f12945a;
        sb2.append(bundle.getString("name"));
        sb2.append(", description=");
        sb2.append(bundle.getString(EmojiClass.COLUMN_EMOJI_STATUS));
        sb2.append(", iconUri=");
        String string = bundle.getString("iconUri");
        sb2.append(string == null ? null : Uri.parse(string));
        sb2.append(", isEnabled=");
        sb2.append(bundle.getBoolean("enabled", true));
        sb2.append(", isSystemRoute=");
        sb2.append(bundle.getBoolean("isSystemRoute", false));
        sb2.append(", connectionState=");
        sb2.append(bundle.getInt("connectionState", 0));
        sb2.append(", controlFilters=");
        sb2.append(Arrays.toString(m5854b().toArray()));
        sb2.append(", playbackType=");
        sb2.append(bundle.getInt("playbackType", 1));
        sb2.append(", playbackStream=");
        sb2.append(bundle.getInt("playbackStream", -1));
        sb2.append(", deviceType=");
        sb2.append(bundle.getInt("deviceType"));
        sb2.append(", volume=");
        sb2.append(bundle.getInt("volume"));
        sb2.append(", volumeMax=");
        sb2.append(bundle.getInt("volumeMax"));
        sb2.append(", volumeHandling=");
        sb2.append(bundle.getInt("volumeHandling", 0));
        sb2.append(", presentationDisplayId=");
        sb2.append(bundle.getInt("presentationDisplayId", -1));
        sb2.append(", extras=");
        sb2.append(bundle.getBundle("extras"));
        sb2.append(", isValid=");
        sb2.append(m5857e());
        sb2.append(", minClientVersion=");
        sb2.append(bundle.getInt("minClientVersion", 1));
        sb2.append(", maxClientVersion=");
        sb2.append(bundle.getInt("maxClientVersion", Log.LOG_LEVEL_OFF));
        sb2.append(", isVisibilityPublic=");
        sb2.append(bundle.getBoolean("isVisibilityPublic", true));
        sb2.append(", allowedPackages=");
        sb2.append(Arrays.toString(m5853a().toArray()));
        sb2.append(" }");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: N4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Bundle f12946a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f12947b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f12948c;

        /* JADX INFO: renamed from: d */
        public final HashSet f12949d;

        public a(String str, String str2) {
            this.f12947b = new ArrayList();
            this.f12948c = new ArrayList();
            this.f12949d = new HashSet();
            Bundle bundle = new Bundle();
            this.f12946a = bundle;
            if (str == null) {
                throw new NullPointerException("id must not be null");
            }
            bundle.putString("id", str);
            if (str2 == null) {
                throw new NullPointerException("name must not be null");
            }
            bundle.putString("name", str2);
        }

        /* JADX INFO: renamed from: a */
        public final void m5858a(ArrayList arrayList) {
            if (arrayList == null) {
                throw new IllegalArgumentException("filters must not be null");
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IntentFilter intentFilter = (IntentFilter) it.next();
                if (intentFilter != null) {
                    ArrayList arrayList2 = this.f12948c;
                    if (!arrayList2.contains(intentFilter)) {
                        arrayList2.add(intentFilter);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5859b(ArrayList arrayList) {
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("groupMemberId must not be empty");
                }
                ArrayList arrayList2 = this.f12947b;
                if (!arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final C3826g m5860c() {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f12948c);
            Bundle bundle = this.f12946a;
            bundle.putParcelableArrayList("controlFilters", arrayList);
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(this.f12947b));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(this.f12949d));
            return new C3826g(bundle);
        }

        public a(C3826g c3826g) {
            this.f12947b = new ArrayList();
            this.f12948c = new ArrayList();
            this.f12949d = new HashSet();
            if (c3826g != null) {
                this.f12946a = new Bundle(c3826g.f12945a);
                this.f12947b = c3826g.m5855c();
                this.f12948c = c3826g.m5854b();
                this.f12949d = c3826g.m5853a();
                return;
            }
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }
}
