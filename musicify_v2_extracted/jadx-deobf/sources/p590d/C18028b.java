package p590d;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p217K4.C3211d;

/* JADX INFO: renamed from: d.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class C18028b implements Parcelable {
    public static final Parcelable.Creator<C18028b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final boolean f57998a;

    /* JADX INFO: renamed from: b */
    public final C3211d.a f57999b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18027a f58000c;

    /* JADX INFO: renamed from: d.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C18028b> {
        @Override // android.os.Parcelable.Creator
        public final C18028b createFromParcel(Parcel parcel) {
            return new C18028b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C18028b[] newArray(int i10) {
            return new C18028b[i10];
        }
    }

    /* JADX INFO: renamed from: d.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends InterfaceC18027a.a {
        public b() {
            attachInterface(this, InterfaceC18027a.f57995e);
        }

        @Override // p590d.InterfaceC18027a
        /* JADX INFO: renamed from: M1 */
        public final void mo24015M1(int i10, Bundle bundle) {
            C18028b c18028b = C18028b.this;
            C3211d.a aVar = c18028b.f57999b;
            if (aVar != null) {
                aVar.post(c18028b.new c(i10, bundle));
            } else {
                c18028b.mo5065a(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: d.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f58002a;

        /* JADX INFO: renamed from: b */
        public final Bundle f58003b;

        public c(int i10, Bundle bundle) {
            this.f58002a = i10;
            this.f58003b = bundle;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C18028b.this.mo5065a(this.f58002a, this.f58003b);
        }
    }

    public C18028b(C3211d.a aVar) {
        this.f57998a = true;
        this.f57999b = aVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m24016b(int i10, Bundle bundle) {
        if (this.f57998a) {
            C3211d.a aVar = this.f57999b;
            if (aVar != null) {
                aVar.post(new c(i10, bundle));
                return;
            } else {
                mo5065a(i10, bundle);
                return;
            }
        }
        InterfaceC18027a interfaceC18027a = this.f58000c;
        if (interfaceC18027a != null) {
            try {
                interfaceC18027a.mo24015M1(i10, bundle);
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
                if (this.f58000c == null) {
                    this.f58000c = new b();
                }
                parcel.writeStrongBinder(this.f58000c.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C18028b(Parcel parcel) {
        this.f57998a = false;
        InterfaceC18027a interfaceC18027a = null;
        this.f57999b = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i10 = InterfaceC18027a.a.f57996f;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC18027a.f57995e);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC18027a)) {
                interfaceC18027a = (InterfaceC18027a) iInterfaceQueryLocalInterface;
            } else {
                InterfaceC18027a.a.C26210a c26210a = new InterfaceC18027a.a.C26210a();
                c26210a.f57997f = strongBinder;
                interfaceC18027a = c26210a;
            }
        }
        this.f58000c = interfaceC18027a;
    }

    /* JADX INFO: renamed from: a */
    public void mo5065a(int i10, Bundle bundle) {
    }
}
