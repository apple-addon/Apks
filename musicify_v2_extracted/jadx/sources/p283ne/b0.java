package p283ne;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.measurement.C4609h0;
import p206je.C5157d;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements Parcelable.Creator {
    public static void a(C5531f c5531f, Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(c5531f.f65996a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(c5531f.f65997b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(c5531f.f65998c);
        C4609h0.s(parcel, 4, c5531f.f65999d);
        C4609h0.m(parcel, 5, c5531f.f66000e);
        C4609h0.u(parcel, 6, c5531f.f66001f, i10);
        C4609h0.k(parcel, 7, c5531f.f66002g);
        C4609h0.r(parcel, 8, c5531f.f66003h, i10);
        C4609h0.u(parcel, 10, c5531f.f66004j, i10);
        C4609h0.u(parcel, 11, c5531f.f66005k, i10);
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(c5531f.l ? 1 : 0);
        C4609h0.w(parcel, 13, 4);
        parcel.writeInt(c5531f.f66006x);
        boolean z10 = c5531f.f66007y;
        C4609h0.w(parcel, 14, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C4609h0.s(parcel, 15, c5531f.f65995H);
        C4609h0.y(parcel, iX);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        Scope[] scopeArr = C5531f.f65993L;
        Bundle bundle = new Bundle();
        C5157d[] c5157dArr = C5531f.f65994M;
        C5157d[] c5157dArr2 = c5157dArr;
        String strG = null;
        IBinder iBinderP = null;
        Account account = null;
        String strG2 = null;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        boolean zL = false;
        int iQ4 = 0;
        boolean zL2 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iQ = b.q(parcel, i10);
                    break;
                case 2:
                    iQ2 = b.q(parcel, i10);
                    break;
                case 3:
                    iQ3 = b.q(parcel, i10);
                    break;
                case 4:
                    strG = b.g(parcel, i10);
                    break;
                case 5:
                    iBinderP = b.p(parcel, i10);
                    break;
                case 6:
                    scopeArr = (Scope[]) b.i(parcel, i10, Scope.CREATOR);
                    break;
                case 7:
                    bundle = b.a(parcel, i10);
                    break;
                case '\b':
                    account = (Account) b.f(parcel, i10, Account.CREATOR);
                    break;
                case '\t':
                default:
                    b.u(parcel, i10);
                    break;
                case '\n':
                    c5157dArr = (C5157d[]) b.i(parcel, i10, C5157d.CREATOR);
                    break;
                case 11:
                    c5157dArr2 = (C5157d[]) b.i(parcel, i10, C5157d.CREATOR);
                    break;
                case '\f':
                    zL = b.l(parcel, i10);
                    break;
                case '\r':
                    iQ4 = b.q(parcel, i10);
                    break;
                case 14:
                    zL2 = b.l(parcel, i10);
                    break;
                case 15:
                    strG2 = b.g(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C5531f(iQ, iQ2, iQ3, strG, iBinderP, scopeArr, bundle, account, c5157dArr, c5157dArr2, zL, iQ4, zL2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C5531f[i10];
    }
}
