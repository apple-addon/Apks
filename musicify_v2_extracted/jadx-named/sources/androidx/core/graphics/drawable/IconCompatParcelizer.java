package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import p946x5.AbstractC24911b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC24911b abstractC24911b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f30944a = abstractC24911b.m31090j(iconCompat.f30944a, 1);
        byte[] bArrMo31086f = iconCompat.f30946c;
        if (abstractC24911b.mo31088h(2)) {
            bArrMo31086f = abstractC24911b.mo31086f();
        }
        iconCompat.f30946c = bArrMo31086f;
        Parcelable parcelableMo31091k = iconCompat.f30947d;
        if (abstractC24911b.mo31088h(3)) {
            parcelableMo31091k = abstractC24911b.mo31091k();
        }
        iconCompat.f30947d = parcelableMo31091k;
        iconCompat.f30948e = abstractC24911b.m31090j(iconCompat.f30948e, 4);
        iconCompat.f30949f = abstractC24911b.m31090j(iconCompat.f30949f, 5);
        Parcelable parcelableMo31091k2 = iconCompat.f30950g;
        if (abstractC24911b.mo31088h(6)) {
            parcelableMo31091k2 = abstractC24911b.mo31091k();
        }
        iconCompat.f30950g = (ColorStateList) parcelableMo31091k2;
        String strMo31092l = iconCompat.f30952i;
        if (abstractC24911b.mo31088h(7)) {
            strMo31092l = abstractC24911b.mo31092l();
        }
        iconCompat.f30952i = strMo31092l;
        String strMo31092l2 = iconCompat.f30953j;
        if (abstractC24911b.mo31088h(8)) {
            strMo31092l2 = abstractC24911b.mo31092l();
        }
        iconCompat.f30953j = strMo31092l2;
        iconCompat.f30951h = PorterDuff.Mode.valueOf(iconCompat.f30952i);
        switch (iconCompat.f30944a) {
            case -1:
                Parcelable parcelable = iconCompat.f30947d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f30945b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f30947d;
                if (parcelable2 != null) {
                    iconCompat.f30945b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr = iconCompat.f30946c;
                iconCompat.f30945b = bArr;
                iconCompat.f30944a = 3;
                iconCompat.f30948e = 0;
                iconCompat.f30949f = bArr.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f30946c, Charset.forName(C16311C.UTF16_NAME));
                iconCompat.f30945b = str;
                if (iconCompat.f30944a == 2 && iconCompat.f30953j == null) {
                    iconCompat.f30953j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f30945b = iconCompat.f30946c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        iconCompat.f30952i = iconCompat.f30951h.name();
        switch (iconCompat.f30944a) {
            case -1:
                iconCompat.f30947d = (Parcelable) iconCompat.f30945b;
                break;
            case 1:
            case 5:
                iconCompat.f30947d = (Parcelable) iconCompat.f30945b;
                break;
            case 2:
                iconCompat.f30946c = ((String) iconCompat.f30945b).getBytes(Charset.forName(C16311C.UTF16_NAME));
                break;
            case 3:
                iconCompat.f30946c = (byte[]) iconCompat.f30945b;
                break;
            case 4:
            case 6:
                iconCompat.f30946c = iconCompat.f30945b.toString().getBytes(Charset.forName(C16311C.UTF16_NAME));
                break;
        }
        int i10 = iconCompat.f30944a;
        if (-1 != i10) {
            abstractC24911b.m31099s(i10, 1);
        }
        byte[] bArr = iconCompat.f30946c;
        if (bArr != null) {
            abstractC24911b.mo31094n(2);
            abstractC24911b.mo31096p(bArr);
        }
        Parcelable parcelable = iconCompat.f30947d;
        if (parcelable != null) {
            abstractC24911b.mo31094n(3);
            abstractC24911b.mo31100t(parcelable);
        }
        int i11 = iconCompat.f30948e;
        if (i11 != 0) {
            abstractC24911b.m31099s(i11, 4);
        }
        int i12 = iconCompat.f30949f;
        if (i12 != 0) {
            abstractC24911b.m31099s(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f30950g;
        if (colorStateList != null) {
            abstractC24911b.mo31094n(6);
            abstractC24911b.mo31100t(colorStateList);
        }
        String str = iconCompat.f30952i;
        if (str != null) {
            abstractC24911b.mo31094n(7);
            abstractC24911b.mo31101u(str);
        }
        String str2 = iconCompat.f30953j;
        if (str2 != null) {
            abstractC24911b.mo31094n(8);
            abstractC24911b.mo31101u(str2);
        }
    }
}
