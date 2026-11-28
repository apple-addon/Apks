package p531Zd;

import ae.C8491a;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Zd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8277e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList arrayListM27994j = null;
        ArrayList arrayListM27994j2 = null;
        Account account = null;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        int iM28001q = 0;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    arrayListM27994j2 = C21207b.m27994j(parcel, i10, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) C21207b.m27990f(parcel, i10, Account.CREATOR);
                    break;
                case 4:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 6:
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                case 7:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    arrayListM27994j = C21207b.m27994j(parcel, i10, C8491a.CREATOR);
                    break;
                case '\n':
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new GoogleSignInOptions(iM28001q, arrayListM27994j2, account, zM27996l, zM27996l2, zM27996l3, strM27991g, strM27991g2, GoogleSignInOptions.m20330b0(arrayListM27994j), strM27991g3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
