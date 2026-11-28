package p304oe;

import C3.c0;
import F9.k;
import J3.B;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            B.e(sb2, str, " Parcel: pos=", iDataPosition, " size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    public static Bundle a(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iT);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iT);
        return bArrCreateByteArray;
    }

    public static int[] c(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iT);
        return iArrCreateIntArray;
    }

    public static ArrayList<Integer> d(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iT);
        return arrayList;
    }

    public static long[] e(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iT);
        return jArrCreateLongArray;
    }

    public static <T extends Parcelable> T f(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iT);
        return tCreateFromParcel;
    }

    public static String g(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iT);
        return string;
    }

    public static ArrayList<String> h(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iT);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] i(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iT);
        return tArr;
    }

    public static <T> ArrayList<T> j(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iT);
        return arrayListCreateTypedArrayList;
    }

    public static void k(Parcel parcel, int i10) {
        if (parcel.dataPosition() != i10) {
            throw new a(c0.a(i10, "Overread allowed size end=", new StringBuilder(String.valueOf(i10).length() + 26)), parcel);
        }
    }

    public static boolean l(Parcel parcel, int i10) {
        w(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean m(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        if (iT == 0) {
            return null;
        }
        x(parcel, iT, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static double n(Parcel parcel, int i10) {
        w(parcel, i10, 8);
        return parcel.readDouble();
    }

    public static float o(Parcel parcel, int i10) {
        w(parcel, i10, 4);
        return parcel.readFloat();
    }

    public static IBinder p(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iT);
        return strongBinder;
    }

    public static int q(Parcel parcel, int i10) {
        w(parcel, i10, 4);
        return parcel.readInt();
    }

    public static Integer r(Parcel parcel, int i10) {
        int iT = t(parcel, i10);
        if (iT == 0) {
            return null;
        }
        x(parcel, iT, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long s(Parcel parcel, int i10) {
        w(parcel, i10, 8);
        return parcel.readLong();
    }

    public static int t(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void u(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + t(parcel, i10));
    }

    public static int v(Parcel parcel) {
        int i10 = parcel.readInt();
        int iT = t(parcel, i10);
        char c10 = (char) i10;
        int iDataPosition = parcel.dataPosition();
        if (c10 != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i10))), parcel);
        }
        int i11 = iT + iDataPosition;
        if (i11 >= iDataPosition && i11 <= parcel.dataSize()) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i11).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i11);
        throw new a(sb2.toString(), parcel);
    }

    public static void w(Parcel parcel, int i10, int i11) {
        int iT = t(parcel, i10);
        if (iT == i11) {
            return;
        }
        String hexString = Integer.toHexString(iT);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iT).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iT);
        throw new a(k.c(sb2, " (0x", hexString, ")"), parcel);
    }

    public static void x(Parcel parcel, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        String hexString = Integer.toHexString(i10);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i10).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(i10);
        throw new a(k.c(sb2, " (0x", hexString, ")"), parcel);
    }
}
