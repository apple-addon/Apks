package p102ec;

import Xh.d;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import com.apple.android.music.metrics.f;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends PhoneStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f57215a;

    public a(b bVar) {
        this.f57215a = bVar;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellInfoChanged(List<CellInfo> list) {
        super.onCellInfoChanged(list);
        b bVar = b.INSTANCE;
        list.size();
        for (CellInfo cellInfo : list) {
            b bVar2 = b.INSTANCE;
            cellInfo.toString();
        }
        this.f57215a.cellInfoSubject.c(list);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    @Override // android.telephony.PhoneStateListener
    public final void onDataConnectionStateChanged(int i10, int i11) {
        String str;
        byte b10;
        f.d dVar;
        super.onDataConnectionStateChanged(i10, i11);
        b bVar = b.INSTANCE;
        d dVar2 = this.f57215a.radioAccessTechSubject;
        if (i11 != 20) {
            switch (i11) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    str = "2G";
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    str = "3G";
                    break;
                case 13:
                    str = "4G";
                    break;
                default:
                    str = "";
                    break;
            }
        } else {
            str = "5G";
        }
        if (i11 == 18) {
            dVar = f.d.IWLAN;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 1621) {
                    if (iHashCode != 1652) {
                        if (iHashCode != 1683) {
                            if (iHashCode == 1714 && str.equals("5G")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                        } else if (str.equals("4G")) {
                            b10 = 2;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals("3G")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("2G")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("")) {
                b10 = 4;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                dVar = f.d.RAT_2G;
            } else if (b10 == 1) {
                dVar = f.d.RAT_3G;
            } else if (b10 != 2) {
                dVar = b10 != 3 ? f.d.UNKNOWN : f.d.NR;
            } else {
                dVar = f.d.LTE;
            }
        }
        dVar2.c(dVar);
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        super.onSignalStrengthsChanged(signalStrength);
        b bVar = b.INSTANCE;
        this.f57215a.signalStrengthSubject.c(signalStrength);
    }
}
