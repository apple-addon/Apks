package p000A;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: renamed from: A.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0000a implements Parcelable {
    public static final Parcelable.Creator<C0000a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final Bundle f0a;

    /* JADX INFO: renamed from: A.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C0000a> {
        @Override // android.os.Parcelable.Creator
        public final C0000a createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(a.class.getClassLoader());
            Objects.requireNonNull(bundle);
            return new C0000a(bundle);
        }

        @Override // android.os.Parcelable.Creator
        public final C0000a[] newArray(int i10) {
            return new C0000a[i10];
        }
    }

    public C0000a(Object obj) throws C0005f {
        ArrayMap arrayMap = C0003d.f1a;
        String strM22i = C0003d.m22i(obj.getClass());
        Log.isLoggable("CarApp.Bun", 3);
        this.f0a = C0003d.m28o(obj, strM22i, new C0003d.c(null, "", new ArrayDeque()));
    }

    /* JADX INFO: renamed from: a */
    public final Object m0a() throws C0005f {
        ArrayMap arrayMap = C0003d.f1a;
        boolean zIsLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.f0a;
        if (zIsLoggable) {
        }
        return C0003d.m19f(bundle, new C0003d.c(null, "", new ArrayDeque()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f0a);
    }

    public C0000a(Bundle bundle) {
        this.f0a = bundle;
    }
}
