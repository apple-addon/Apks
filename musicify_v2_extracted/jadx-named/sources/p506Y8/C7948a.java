package p506Y8;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: Y8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7948a {

    /* JADX INFO: renamed from: a */
    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Integer f27170a = null;

    /* JADX INFO: renamed from: b */
    @SerializedName("title")
    private final String f27171b = null;

    /* JADX INFO: renamed from: c */
    @SerializedName("status-message")
    private final String f27172c = null;

    /* JADX INFO: renamed from: a */
    public final Integer m10408a() {
        return this.f27170a;
    }

    /* JADX INFO: renamed from: b */
    public final String m10409b() {
        return this.f27172c;
    }

    /* JADX INFO: renamed from: c */
    public final String m10410c() {
        return this.f27171b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7948a)) {
            return false;
        }
        C7948a c7948a = (C7948a) obj;
        return C19981l.m26521c(this.f27170a, c7948a.f27170a) && C19981l.m26521c(this.f27171b, c7948a.f27171b) && C19981l.m26521c(this.f27172c, c7948a.f27172c);
    }

    public final int hashCode() {
        Integer num = this.f27170a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f27171b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27172c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.f27170a;
        String str = this.f27171b;
        String str2 = this.f27172c;
        StringBuilder sb2 = new StringBuilder("ICloudErrorDetails(status=");
        sb2.append(num);
        sb2.append(", title=");
        sb2.append(str);
        sb2.append(", statusMessage=");
        return C2446B.m3847a(sb2, str2, ")");
    }
}
