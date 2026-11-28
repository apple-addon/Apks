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

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f30491k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f30494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f30495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f30498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f30499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f30500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f30501j;

    public IconCompat() {
        this.f30492a = -1;
        this.f30494c = null;
        this.f30495d = null;
        this.f30496e = 0;
        this.f30497f = 0;
        this.f30498g = null;
        this.f30499h = f30491k;
        this.f30500i = null;
    }

    public static IconCompat a(Bundle bundle) {
        int i10 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f30496e = bundle.getInt("int1");
        iconCompat.f30497f = bundle.getInt("int2");
        iconCompat.f30501j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f30498g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f30499h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                iconCompat.f30493b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f30493b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f30493b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat b(Context context, int i10) {
        context.getClass();
        return c(context.getResources(), context.getPackageName(), i10);
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        str.getClass();
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f30496e = i10;
        if (resources != null) {
            try {
                iconCompat.f30493b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f30493b = str;
        }
        iconCompat.f30501j = str;
        return iconCompat;
    }

    public final int d() {
        int i10 = this.f30492a;
        if (i10 == -1) {
            return ((Icon) this.f30493b).getResId();
        }
        if (i10 == 2) {
            return this.f30496e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final String e() {
        int i10 = this.f30492a;
        if (i10 == -1) {
            return ((Icon) this.f30493b).getResPackage();
        }
        if (i10 == 2) {
            String str = this.f30501j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f30493b).split(":", -1)[0] : this.f30501j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public final int f() {
        int i10 = this.f30492a;
        return i10 == -1 ? ((Icon) this.f30493b).getType() : i10;
    }

    public final Uri g() {
        int i10 = this.f30492a;
        if (i10 == -1) {
            return ((Icon) this.f30493b).getUri();
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f30493b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final Bundle h() {
        Bundle bundle = new Bundle();
        switch (this.f30492a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f30493b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f30493b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f30493b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f30493b);
                break;
        }
        bundle.putInt("type", this.f30492a);
        bundle.putInt("int1", this.f30496e);
        bundle.putInt("int2", this.f30497f);
        bundle.putString("string1", this.f30501j);
        ColorStateList colorStateList = this.f30498g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f30499h;
        if (mode != f30491k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    public final Icon i() {
        Icon iconCreateWithBitmap;
        switch (this.f30492a) {
            case -1:
                return (Icon) this.f30493b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f30493b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(e(), this.f30496e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f30493b, this.f30496e, this.f30497f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f30493b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f30493b);
                break;
            case 6:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmapContentUri(g());
                break;
        }
        ColorStateList colorStateList = this.f30498g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f30499h;
        if (mode != f30491k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f30492a == -1) {
            return String.valueOf(this.f30493b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f30492a) {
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
        switch (this.f30492a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f30493b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f30493b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f30501j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(d())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f30496e);
                if (this.f30497f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f30497f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f30493b);
                break;
        }
        if (this.f30498g != null) {
            sb2.append(" tint=");
            sb2.append(this.f30498g);
        }
        if (this.f30499h != f30491k) {
            sb2.append(" mode=");
            sb2.append(this.f30499h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f30494c = null;
        this.f30495d = null;
        this.f30496e = 0;
        this.f30497f = 0;
        this.f30498g = null;
        this.f30499h = f30491k;
        this.f30500i = null;
        this.f30492a = i10;
    }
}
