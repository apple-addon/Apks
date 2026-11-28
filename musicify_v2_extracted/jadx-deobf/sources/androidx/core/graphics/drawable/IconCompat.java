package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f30943k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f30944a;

    /* JADX INFO: renamed from: b */
    public Object f30945b;

    /* JADX INFO: renamed from: c */
    public byte[] f30946c;

    /* JADX INFO: renamed from: d */
    public Parcelable f30947d;

    /* JADX INFO: renamed from: e */
    public int f30948e;

    /* JADX INFO: renamed from: f */
    public int f30949f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f30950g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f30951h;

    /* JADX INFO: renamed from: i */
    public String f30952i;

    /* JADX INFO: renamed from: j */
    public String f30953j;

    public IconCompat() {
        this.f30944a = -1;
        this.f30946c = null;
        this.f30947d = null;
        this.f30948e = 0;
        this.f30949f = 0;
        this.f30950g = null;
        this.f30951h = f30943k;
        this.f30952i = null;
    }

    /* JADX INFO: renamed from: a */
    public static IconCompat m11638a(Bundle bundle) {
        int i10 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f30948e = bundle.getInt("int1");
        iconCompat.f30949f = bundle.getInt("int2");
        iconCompat.f30953j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f30950g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f30951h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                iconCompat.f30945b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f30945b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f30945b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m11639b(Context context, int i10) {
        context.getClass();
        return m11640c(context.getResources(), context.getPackageName(), i10);
    }

    /* JADX INFO: renamed from: c */
    public static IconCompat m11640c(Resources resources, String str, int i10) {
        str.getClass();
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f30948e = i10;
        if (resources != null) {
            try {
                iconCompat.f30945b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f30945b = str;
        }
        iconCompat.f30953j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: d */
    public final int m11641d() {
        int i10 = this.f30944a;
        if (i10 == -1) {
            return ((Icon) this.f30945b).getResId();
        }
        if (i10 == 2) {
            return this.f30948e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: e */
    public final String m11642e() {
        int i10 = this.f30944a;
        if (i10 == -1) {
            return ((Icon) this.f30945b).getResPackage();
        }
        if (i10 == 2) {
            String str = this.f30953j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f30945b).split(":", -1)[0] : this.f30953j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: f */
    public final int m11643f() {
        int i10 = this.f30944a;
        return i10 == -1 ? ((Icon) this.f30945b).getType() : i10;
    }

    /* JADX INFO: renamed from: g */
    public final Uri m11644g() {
        int i10 = this.f30944a;
        if (i10 == -1) {
            return ((Icon) this.f30945b).getUri();
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f30945b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m11645h() {
        Bundle bundle = new Bundle();
        switch (this.f30944a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f30945b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f30945b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f30945b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f30945b);
                break;
        }
        bundle.putInt("type", this.f30944a);
        bundle.putInt("int1", this.f30948e);
        bundle.putInt("int2", this.f30949f);
        bundle.putString("string1", this.f30953j);
        ColorStateList colorStateList = this.f30950g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f30951h;
        if (mode != f30943k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public final Icon m11646i() {
        Icon iconCreateWithBitmap;
        switch (this.f30944a) {
            case -1:
                return (Icon) this.f30945b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f30945b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(m11642e(), this.f30948e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f30945b, this.f30948e, this.f30949f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f30945b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f30945b);
                break;
            case 6:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmapContentUri(m11644g());
                break;
        }
        ColorStateList colorStateList = this.f30950g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f30951h;
        if (mode != f30943k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f30944a == -1) {
            return String.valueOf(this.f30945b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f30944a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f30944a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f30945b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f30945b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f30953j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m11641d())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f30948e);
                if (this.f30949f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f30949f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f30945b);
                break;
        }
        if (this.f30950g != null) {
            sb2.append(" tint=");
            sb2.append(this.f30950g);
        }
        if (this.f30951h != f30943k) {
            sb2.append(" mode=");
            sb2.append(this.f30951h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f30946c = null;
        this.f30947d = null;
        this.f30948e = 0;
        this.f30949f = 0;
        this.f30950g = null;
        this.f30951h = f30943k;
        this.f30952i = null;
        this.f30944a = i10;
    }
}
