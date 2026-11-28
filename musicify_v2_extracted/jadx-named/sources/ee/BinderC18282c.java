package ee;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import java.util.Objects;

/* JADX INFO: renamed from: ee.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC18282c extends BinderC16555I {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AsyncTaskC18283d f58768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC18282c(AsyncTaskC18283d asyncTaskC18283d) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher");
        Objects.requireNonNull(asyncTaskC18283d);
        this.f58768f = asyncTaskC18283d;
    }

    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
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
        C16717c0.m20497d(parcel);
        this.f58768f.publishProgress(Long.valueOf(j10), Long.valueOf(j11));
        parcel2.writeNoException();
        return true;
    }
}
