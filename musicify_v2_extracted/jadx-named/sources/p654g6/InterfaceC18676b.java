package p654g6;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: g6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC18676b {

    /* JADX INFO: renamed from: g6.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable {

        @Deprecated
        public static final Parcelable.Creator<a> CREATOR = new C26221a();

        /* JADX INFO: renamed from: a */
        public final String f60186a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f60187b;

        /* JADX INFO: renamed from: g6.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26221a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                C19981l.m26522d(string);
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    String string2 = parcel.readString();
                    C19981l.m26522d(string2);
                    String string3 = parcel.readString();
                    C19981l.m26522d(string3);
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
            this.f60186a = str;
            this.f60187b = map;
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
            return C19981l.m26521c(this.f60186a, aVar.f60186a) && C19981l.m26521c(this.f60187b, aVar.f60187b);
        }

        public final int hashCode() {
            return this.f60187b.hashCode() + (this.f60186a.hashCode() * 31);
        }

        public final String toString() {
            return "Key(key=" + this.f60186a + ", extras=" + this.f60187b + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f60186a);
            Map<String, String> map = this.f60187b;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                parcel.writeString(key);
                parcel.writeString(value);
            }
        }
    }

    /* JADX INFO: renamed from: g6.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Bitmap f60188a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Object> f60189b;

        public b(Bitmap bitmap, Map<String, ? extends Object> map) {
            this.f60188a = bitmap;
            this.f60189b = map;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f60188a, bVar.f60188a) && C19981l.m26521c(this.f60189b, bVar.f60189b);
        }

        public final int hashCode() {
            return this.f60189b.hashCode() + (this.f60188a.hashCode() * 31);
        }

        public final String toString() {
            return "Value(bitmap=" + this.f60188a + ", extras=" + this.f60189b + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo24803a(int i10);

    /* JADX INFO: renamed from: b */
    b mo24804b(a aVar);

    /* JADX INFO: renamed from: c */
    void mo24805c(a aVar, b bVar);
}
