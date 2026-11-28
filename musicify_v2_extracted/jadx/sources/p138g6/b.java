package p138g6;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable {

        @Deprecated
        public static final Parcelable.Creator<a> CREATOR = new C0693a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f58631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f58632b;

        /* JADX INFO: renamed from: g6.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0693a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                l.d(string);
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    String string2 = parcel.readString();
                    l.d(string2);
                    String string3 = parcel.readString();
                    l.d(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new a(string, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(String str, Map<String, String> map) {
            this.f58631a = str;
            this.f58632b = map;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f58631a, aVar.f58631a) && l.c(this.f58632b, aVar.f58632b);
        }

        public final int hashCode() {
            return this.f58632b.hashCode() + (this.f58631a.hashCode() * 31);
        }

        public final String toString() {
            return "Key(key=" + this.f58631a + ", extras=" + this.f58632b + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f58631a);
            Map<String, String> map = this.f58632b;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                parcel.writeString(key);
                parcel.writeString(value);
            }
        }
    }

    /* JADX INFO: renamed from: g6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0694b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f58633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, Object> f58634b;

        public C0694b(Bitmap bitmap, Map<String, ? extends Object> map) {
            this.f58633a = bitmap;
            this.f58634b = map;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0694b)) {
                return false;
            }
            C0694b c0694b = (C0694b) obj;
            return l.c(this.f58633a, c0694b.f58633a) && l.c(this.f58634b, c0694b.f58634b);
        }

        public final int hashCode() {
            return this.f58634b.hashCode() + (this.f58633a.hashCode() * 31);
        }

        public final String toString() {
            return "Value(bitmap=" + this.f58633a + ", extras=" + this.f58634b + ')';
        }
    }

    void a(int i10);

    C0694b b(a aVar);

    void c(a aVar, C0694b c0694b);
}
