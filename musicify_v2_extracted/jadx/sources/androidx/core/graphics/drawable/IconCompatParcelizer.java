package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import p471x5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(b bVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f30492a = bVar.j(iconCompat.f30492a, 1);
        byte[] bArrF = iconCompat.f30494c;
        if (bVar.h(2)) {
            bArrF = bVar.f();
        }
        iconCompat.f30494c = bArrF;
        Parcelable parcelableK = iconCompat.f30495d;
        if (bVar.h(3)) {
            parcelableK = bVar.k();
        }
        iconCompat.f30495d = parcelableK;
        iconCompat.f30496e = bVar.j(iconCompat.f30496e, 4);
        iconCompat.f30497f = bVar.j(iconCompat.f30497f, 5);
        Parcelable parcelableK2 = iconCompat.f30498g;
        if (bVar.h(6)) {
            parcelableK2 = bVar.k();
        }
        iconCompat.f30498g = (ColorStateList) parcelableK2;
        String strL = iconCompat.f30500i;
        if (bVar.h(7)) {
            strL = bVar.l();
        }
        iconCompat.f30500i = strL;
        String strL2 = iconCompat.f30501j;
        if (bVar.h(8)) {
            strL2 = bVar.l();
        }
        iconCompat.f30501j = strL2;
        iconCompat.f30499h = PorterDuff.Mode.valueOf(iconCompat.f30500i);
        switch (iconCompat.f30492a) {
            case -1:
                Parcelable parcelable = iconCompat.f30495d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f30493b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f30495d;
                if (parcelable2 != null) {
                    iconCompat.f30493b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr = iconCompat.f30494c;
                iconCompat.f30493b = bArr;
                iconCompat.f30492a = 3;
                iconCompat.f30496e = 0;
                iconCompat.f30497f = bArr.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f30494c, Charset.forName(C.UTF16_NAME));
                iconCompat.f30493b = str;
                if (iconCompat.f30492a == 2 && iconCompat.f30501j == null) {
                    iconCompat.f30501j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f30493b = iconCompat.f30494c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f30500i = iconCompat.f30499h.name();
        switch (iconCompat.f30492a) {
            case -1:
                iconCompat.f30495d = (Parcelable) iconCompat.f30493b;
                break;
            case 1:
            case 5:
                iconCompat.f30495d = (Parcelable) iconCompat.f30493b;
                break;
            case 2:
                iconCompat.f30494c = ((String) iconCompat.f30493b).getBytes(Charset.forName(C.UTF16_NAME));
                break;
            case 3:
                iconCompat.f30494c = (byte[]) iconCompat.f30493b;
                break;
            case 4:
            case 6:
                iconCompat.f30494c = iconCompat.f30493b.toString().getBytes(Charset.forName(C.UTF16_NAME));
                break;
        }
        int i10 = iconCompat.f30492a;
        if (-1 != i10) {
            bVar.s(i10, 1);
        }
        byte[] bArr = iconCompat.f30494c;
        if (bArr != null) {
            bVar.n(2);
            bVar.p(bArr);
        }
        Parcelable parcelable = iconCompat.f30495d;
        if (parcelable != null) {
            bVar.n(3);
            bVar.t(parcelable);
        }
        int i11 = iconCompat.f30496e;
        if (i11 != 0) {
            bVar.s(i11, 4);
        }
        int i12 = iconCompat.f30497f;
        if (i12 != 0) {
            bVar.s(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f30498g;
        if (colorStateList != null) {
            bVar.n(6);
            bVar.t(colorStateList);
        }
        String str = iconCompat.f30500i;
        if (str != null) {
            bVar.n(7);
            bVar.u(str);
        }
        String str2 = iconCompat.f30501j;
        if (str2 != null) {
            bVar.n(8);
            bVar.u(str2);
        }
    }
}
