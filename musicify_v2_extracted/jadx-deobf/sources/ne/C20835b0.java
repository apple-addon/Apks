package ne;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.measurement.C17167h0;
import je.C19514d;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20835b0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m27412a(C20842f c20842f, Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(c20842f.f67653a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(c20842f.f67654b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(c20842f.f67655c);
        C17167h0.m21491s(parcel, 4, c20842f.f67656d);
        C17167h0.m21485m(parcel, 5, c20842f.f67657e);
        C17167h0.m21493u(parcel, 6, c20842f.f67658f, i10);
        C17167h0.m21483k(parcel, 7, c20842f.f67659g);
        C17167h0.m21490r(parcel, 8, c20842f.f67660h, i10);
        C17167h0.m21493u(parcel, 10, c20842f.f67661j, i10);
        C17167h0.m21493u(parcel, 11, c20842f.f67662k, i10);
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(c20842f.f67663l ? 1 : 0);
        C17167h0.m21495w(parcel, 13, 4);
        parcel.writeInt(c20842f.f67664x);
        boolean z10 = c20842f.f67665y;
        C17167h0.m21495w(parcel, 14, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C17167h0.m21491s(parcel, 15, c20842f.f67652H);
        C17167h0.m21497y(parcel, iM21496x);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Scope[] scopeArr = C20842f.f67650L;
        Bundle bundle = new Bundle();
        C19514d[] c19514dArr = C20842f.f67651M;
        C19514d[] c19514dArr2 = c19514dArr;
        String strM27991g = null;
        IBinder iBinderM28000p = null;
        Account account = null;
        String strM27991g2 = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        boolean zM27996l = false;
        int iM28001q4 = 0;
        boolean zM27996l2 = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 3:
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    iBinderM28000p = C21207b.m28000p(parcel, i10);
                    break;
                case 6:
                    scopeArr = (Scope[]) C21207b.m27993i(parcel, i10, Scope.CREATOR);
                    break;
                case 7:
                    bundle = C21207b.m27985a(parcel, i10);
                    break;
                case '\b':
                    account = (Account) C21207b.m27990f(parcel, i10, Account.CREATOR);
                    break;
                case '\t':
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
                case '\n':
                    c19514dArr = (C19514d[]) C21207b.m27993i(parcel, i10, C19514d.CREATOR);
                    break;
                case 11:
                    c19514dArr2 = (C19514d[]) C21207b.m27993i(parcel, i10, C19514d.CREATOR);
                    break;
                case '\f':
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case '\r':
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 14:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 15:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20842f(iM28001q, iM28001q2, iM28001q3, strM27991g, iBinderM28000p, scopeArr, bundle, account, c19514dArr, c19514dArr2, zM27996l, iM28001q4, zM27996l2, strM27991g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20842f[i10];
    }
}
