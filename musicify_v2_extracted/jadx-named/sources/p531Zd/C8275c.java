package p531Zd;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Zd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8275c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        Uri uri = null;
        String strM27991g5 = null;
        String strM27991g6 = null;
        ArrayList arrayListM27994j = null;
        String strM27991g7 = null;
        String strM27991g8 = null;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    uri = (Uri) C21207b.m27990f(parcel, i10, Uri.CREATOR);
                    break;
                case 7:
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case '\t':
                    strM27991g6 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    arrayListM27994j = C21207b.m27994j(parcel, i10, Scope.CREATOR);
                    break;
                case 11:
                    strM27991g7 = C21207b.m27991g(parcel, i10);
                    break;
                case '\f':
                    strM27991g8 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new GoogleSignInAccount(strM27991g, strM27991g2, strM27991g3, strM27991g4, uri, strM27991g5, jM28003s, strM27991g6, arrayListM27994j, strM27991g7, strM27991g8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
