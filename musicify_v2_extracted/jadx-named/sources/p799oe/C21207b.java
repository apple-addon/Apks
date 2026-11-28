package p799oe;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p047C3.C0517c0;
import p118F9.C1365k;
import p195J3.C2446B;

/* JADX INFO: renamed from: oe.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21207b {

    /* JADX INFO: renamed from: oe.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            C2446B.m3850e(sb2, str, " Parcel: pos=", iDataPosition, " size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m27985a(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m27986b(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m27987c(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList<Integer> m27988d(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM28004t);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static long[] m27989e(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return jArrCreateLongArray;
    }

    /* JADX INFO: renamed from: f */
    public static <T extends Parcelable> T m27990f(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM28004t);
        return tCreateFromParcel;
    }

    /* JADX INFO: renamed from: g */
    public static String m27991g(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return string;
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList<String> m27992h(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: i */
    public static <T> T[] m27993i(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM28004t);
        return tArr;
    }

    /* JADX INFO: renamed from: j */
    public static <T> ArrayList<T> m27994j(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM28004t);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: k */
    public static void m27995k(Parcel parcel, int i10) {
        if (parcel.dataPosition() != i10) {
            throw new a(C0517c0.m955a(i10, "Overread allowed size end=", new StringBuilder(String.valueOf(i10).length() + 26)), parcel);
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m27996l(Parcel parcel, int i10) {
        m28007w(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: m */
    public static Boolean m27997m(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        if (iM28004t == 0) {
            return null;
        }
        m28008x(parcel, iM28004t, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* JADX INFO: renamed from: n */
    public static double m27998n(Parcel parcel, int i10) {
        m28007w(parcel, i10, 8);
        return parcel.readDouble();
    }

    /* JADX INFO: renamed from: o */
    public static float m27999o(Parcel parcel, int i10) {
        m28007w(parcel, i10, 4);
        return parcel.readFloat();
    }

    /* JADX INFO: renamed from: p */
    public static IBinder m28000p(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM28004t == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM28004t);
        return strongBinder;
    }

    /* JADX INFO: renamed from: q */
    public static int m28001q(Parcel parcel, int i10) {
        m28007w(parcel, i10, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: r */
    public static Integer m28002r(Parcel parcel, int i10) {
        int iM28004t = m28004t(parcel, i10);
        if (iM28004t == 0) {
            return null;
        }
        m28008x(parcel, iM28004t, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* JADX INFO: renamed from: s */
    public static long m28003s(Parcel parcel, int i10) {
        m28007w(parcel, i10, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: t */
    public static int m28004t(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: u */
    public static void m28005u(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + m28004t(parcel, i10));
    }

    /* JADX INFO: renamed from: v */
    public static int m28006v(Parcel parcel) {
        int i10 = parcel.readInt();
        int iM28004t = m28004t(parcel, i10);
        char c10 = (char) i10;
        int iDataPosition = parcel.dataPosition();
        if (c10 != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i10))), parcel);
        }
        int i11 = iM28004t + iDataPosition;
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

    /* JADX INFO: renamed from: w */
    public static void m28007w(Parcel parcel, int i10, int i11) {
        int iM28004t = m28004t(parcel, i10);
        if (iM28004t == i11) {
            return;
        }
        String hexString = Integer.toHexString(iM28004t);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iM28004t).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iM28004t);
        throw new a(C1365k.m2299c(sb2, " (0x", hexString, ")"), parcel);
    }

    /* JADX INFO: renamed from: x */
    public static void m28008x(Parcel parcel, int i10, int i11) {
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
        throw new a(C1365k.m2299c(sb2, " (0x", hexString, ")"), parcel);
    }
}
