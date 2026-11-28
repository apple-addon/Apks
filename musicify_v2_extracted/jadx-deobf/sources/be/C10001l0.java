package be;

import android.net.Network;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import ge.C18734d;
import java.util.ArrayList;
import me.C20653a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10001l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        ArrayList arrayListM27994j = null;
        String strM27991g6 = null;
        String strM27991g7 = null;
        String strM27991g8 = null;
        byte[] bArrM27986b = null;
        String strM27991g9 = null;
        C18734d c18734d = null;
        Integer numM28002r = null;
        Boolean boolM27997m = null;
        Network network = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        boolean zM27996l = false;
        int iM28001q4 = -1;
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
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case '\b':
                    arrayListM27994j = C21207b.m27994j(parcel, i10, C20653a.CREATOR);
                    break;
                case '\t':
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case '\n':
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 11:
                    strM27991g6 = C21207b.m27991g(parcel, i10);
                    break;
                case '\f':
                    strM27991g7 = C21207b.m27991g(parcel, i10);
                    break;
                case '\r':
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case 14:
                    strM27991g8 = C21207b.m27991g(parcel, i10);
                    break;
                case 15:
                    bArrM27986b = C21207b.m27986b(parcel, i10);
                    break;
                case 16:
                    strM27991g9 = C21207b.m27991g(parcel, i10);
                    break;
                case 17:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 18:
                    c18734d = (C18734d) C21207b.m27990f(parcel, i10, C18734d.CREATOR);
                    break;
                case 19:
                    numM28002r = C21207b.m28002r(parcel, i10);
                    break;
                case 20:
                    boolM27997m = C21207b.m27997m(parcel, i10);
                    break;
                case 21:
                    network = (Network) C21207b.m27990f(parcel, i10, Network.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new CastDevice(strM27991g, strM27991g2, strM27991g3, strM27991g4, strM27991g5, iM28001q, arrayListM27994j, iM28001q2, iM28001q4, strM27991g6, strM27991g7, iM28001q3, strM27991g8, bArrM27986b, strM27991g9, zM27996l, c18734d, numM28002r, boolM27997m, network);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CastDevice[i10];
    }
}
