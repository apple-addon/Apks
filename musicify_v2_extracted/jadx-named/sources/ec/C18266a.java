package ec;

import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import com.apple.android.music.metrics.C13335f;
import java.util.List;
import p494Xh.AbstractC7848d;

/* JADX INFO: renamed from: ec.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18266a extends PhoneStateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC18267b f58732a;

    public C18266a(EnumC18267b enumC18267b) {
        this.f58732a = enumC18267b;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellInfoChanged(List<CellInfo> list) {
        super.onCellInfoChanged(list);
        EnumC18267b enumC18267b = EnumC18267b.INSTANCE;
        list.size();
        for (CellInfo cellInfo : list) {
            EnumC18267b enumC18267b2 = EnumC18267b.INSTANCE;
            cellInfo.toString();
        }
        this.f58732a.cellInfoSubject.mo1744c(list);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    @Override // android.telephony.PhoneStateListener
    public final void onDataConnectionStateChanged(int i10, int i11) {
        String str;
        byte b10;
        C13335f.d dVar;
        super.onDataConnectionStateChanged(i10, i11);
        EnumC18267b enumC18267b = EnumC18267b.INSTANCE;
        AbstractC7848d abstractC7848d = this.f58732a.radioAccessTechSubject;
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
            dVar = C13335f.d.IWLAN;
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
                dVar = C13335f.d.RAT_2G;
            } else if (b10 == 1) {
                dVar = C13335f.d.RAT_3G;
            } else if (b10 != 2) {
                dVar = b10 != 3 ? C13335f.d.UNKNOWN : C13335f.d.NR;
            } else {
                dVar = C13335f.d.LTE;
            }
        }
        abstractC7848d.mo1744c(dVar);
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        super.onSignalStrengthsChanged(signalStrength);
        EnumC18267b enumC18267b = EnumC18267b.INSTANCE;
        this.f58732a.signalStrengthSubject.mo1744c(signalStrength);
    }
}
