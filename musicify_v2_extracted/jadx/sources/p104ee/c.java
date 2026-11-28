package p104ee;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.I;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f57251f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher");
        Objects.requireNonNull(dVar);
        this.f57251f = dVar;
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        long j10 = parcel.readLong();
        long j11 = parcel.readLong();
        C4369c0.d(parcel);
        this.f57251f.publishProgress(Long.valueOf(j10), Long.valueOf(j11));
        parcel2.writeNoException();
        return true;
    }
}
