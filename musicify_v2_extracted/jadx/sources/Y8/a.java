package Y8;

import J3.B;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Integer f26805a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("title")
    private final String f26806b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("status-message")
    private final String f26807c = null;

    public final Integer a() {
        return this.f26805a;
    }

    public final String b() {
        return this.f26807c;
    }

    public final String c() {
        return this.f26806b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f26805a, aVar.f26805a) && l.c(this.f26806b, aVar.f26806b) && l.c(this.f26807c, aVar.f26807c);
    }

    public final int hashCode() {
        Integer num = this.f26805a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f26806b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26807c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.f26805a;
        String str = this.f26806b;
        String str2 = this.f26807c;
        StringBuilder sb2 = new StringBuilder("ICloudErrorDetails(status=");
        sb2.append(num);
        sb2.append(", title=");
        sb2.append(str);
        sb2.append(", statusMessage=");
        return B.a(sb2, str2, ")");
    }
}
