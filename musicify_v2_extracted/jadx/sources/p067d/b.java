package p067d;

import K4.C1624d;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1624d.a f56502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p067d.a f56503c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: d.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class BinderC0657b extends p067d.a.AbstractBinderC0655a {
        public BinderC0657b() {
            attachInterface(this, p067d.a.f56498e);
        }

        @Override // p067d.a
        public final void M1(int i10, Bundle bundle) {
            b bVar = b.this;
            C1624d.a aVar = bVar.f56502b;
            if (aVar != null) {
                aVar.post(bVar.new c(i10, bundle));
            } else {
                bVar.a(i10, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f56506b;

        public c(int i10, Bundle bundle) {
            this.f56505a = i10;
            this.f56506b = bundle;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.a(this.f56505a, this.f56506b);
        }
    }

    public b(C1624d.a aVar) {
        this.f56501a = true;
        this.f56502b = aVar;
    }

    public final void b(int i10, Bundle bundle) {
        if (this.f56501a) {
            C1624d.a aVar = this.f56502b;
            if (aVar != null) {
                aVar.post(new c(i10, bundle));
                return;
            } else {
                a(i10, bundle);
                return;
            }
        }
        p067d.a aVar2 = this.f56503c;
        if (aVar2 != null) {
            try {
                aVar2.M1(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f56503c == null) {
                    this.f56503c = new BinderC0657b();
                }
                parcel.writeStrongBinder(this.f56503c.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public b(Parcel parcel) {
        this.f56501a = false;
        p067d.a aVar = null;
        this.f56502b = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i10 = p067d.a.AbstractBinderC0655a.f56499f;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(p067d.a.f56498e);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof p067d.a)) {
                aVar = (p067d.a) iInterfaceQueryLocalInterface;
            } else {
                p067d.a.AbstractBinderC0655a.C0656a c0656a = new p067d.a.AbstractBinderC0655a.C0656a();
                c0656a.f56500f = strongBinder;
                aVar = c0656a;
            }
        }
        this.f56503c = aVar;
    }

    public void a(int i10, Bundle bundle) {
    }
}
