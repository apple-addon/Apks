package A;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0000a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f41a;

    /* JADX INFO: renamed from: A.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0000a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(C0000a.class.getClassLoader());
            Objects.requireNonNull(bundle);
            return new a(bundle);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(Object obj) throws f {
        ArrayMap arrayMap = d.f42a;
        String strI = d.i(obj.getClass());
        Log.isLoggable("CarApp.Bun", 3);
        this.f41a = d.o(obj, strI, new d.c(null, "", new ArrayDeque()));
    }

    public final Object a() throws f {
        ArrayMap arrayMap = d.f42a;
        boolean zIsLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.f41a;
        if (zIsLoggable) {
        }
        return d.f(bundle, new d.c(null, "", new ArrayDeque()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f41a);
    }

    public a(Bundle bundle) {
        this.f41a = bundle;
    }
}
