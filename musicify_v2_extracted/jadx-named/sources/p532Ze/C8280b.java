package p532Ze;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.apple.android.music.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p472We.C7477a;
import p855rf.C22984x;
import p956xf.C25116c;

/* JADX INFO: renamed from: Ze.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8280b {

    /* JADX INFO: renamed from: a */
    public final a f28749a;

    /* JADX INFO: renamed from: b */
    public final a f28750b = new a();

    /* JADX INFO: renamed from: c */
    public final float f28751c;

    /* JADX INFO: renamed from: d */
    public final float f28752d;

    /* JADX INFO: renamed from: e */
    public final float f28753e;

    /* JADX INFO: renamed from: f */
    public final float f28754f;

    /* JADX INFO: renamed from: g */
    public final float f28755g;

    /* JADX INFO: renamed from: h */
    public final float f28756h;

    /* JADX INFO: renamed from: i */
    public final int f28757i;

    /* JADX INFO: renamed from: j */
    public final int f28758j;

    /* JADX INFO: renamed from: k */
    public final int f28759k;

    /* JADX INFO: renamed from: Ze.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C26080a();

        /* JADX INFO: renamed from: H */
        public Locale f28760H;

        /* JADX INFO: renamed from: L */
        public String f28761L;

        /* JADX INFO: renamed from: M */
        public CharSequence f28762M;

        /* JADX INFO: renamed from: Q */
        public int f28763Q;

        /* JADX INFO: renamed from: T */
        public int f28764T;

        /* JADX INFO: renamed from: U */
        public Integer f28765U;

        /* JADX INFO: renamed from: W */
        public Integer f28767W;

        /* JADX INFO: renamed from: X */
        public Integer f28768X;

        /* JADX INFO: renamed from: Y */
        public Integer f28769Y;

        /* JADX INFO: renamed from: Z */
        public Integer f28770Z;

        /* JADX INFO: renamed from: a */
        public int f28771a;

        /* JADX INFO: renamed from: a0 */
        public Integer f28772a0;

        /* JADX INFO: renamed from: b */
        public Integer f28773b;

        /* JADX INFO: renamed from: b0 */
        public Integer f28774b0;

        /* JADX INFO: renamed from: c */
        public Integer f28775c;

        /* JADX INFO: renamed from: c0 */
        public Integer f28776c0;

        /* JADX INFO: renamed from: d */
        public Integer f28777d;

        /* JADX INFO: renamed from: d0 */
        public Integer f28778d0;

        /* JADX INFO: renamed from: e */
        public Integer f28779e;

        /* JADX INFO: renamed from: e0 */
        public Integer f28780e0;

        /* JADX INFO: renamed from: f */
        public Integer f28781f;

        /* JADX INFO: renamed from: f0 */
        public Boolean f28782f0;

        /* JADX INFO: renamed from: g */
        public Integer f28783g;

        /* JADX INFO: renamed from: h */
        public Integer f28784h;

        /* JADX INFO: renamed from: k */
        public String f28786k;

        /* JADX INFO: renamed from: j */
        public int f28785j = 255;

        /* JADX INFO: renamed from: l */
        public int f28787l = -2;

        /* JADX INFO: renamed from: x */
        public int f28788x = -2;

        /* JADX INFO: renamed from: y */
        public int f28789y = -2;

        /* JADX INFO: renamed from: V */
        public Boolean f28766V = Boolean.TRUE;

        /* JADX INFO: renamed from: Ze.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26080a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                a aVar = new a();
                aVar.f28785j = 255;
                aVar.f28787l = -2;
                aVar.f28788x = -2;
                aVar.f28789y = -2;
                aVar.f28766V = Boolean.TRUE;
                aVar.f28771a = parcel.readInt();
                aVar.f28773b = (Integer) parcel.readSerializable();
                aVar.f28775c = (Integer) parcel.readSerializable();
                aVar.f28777d = (Integer) parcel.readSerializable();
                aVar.f28779e = (Integer) parcel.readSerializable();
                aVar.f28781f = (Integer) parcel.readSerializable();
                aVar.f28783g = (Integer) parcel.readSerializable();
                aVar.f28784h = (Integer) parcel.readSerializable();
                aVar.f28785j = parcel.readInt();
                aVar.f28786k = parcel.readString();
                aVar.f28787l = parcel.readInt();
                aVar.f28788x = parcel.readInt();
                aVar.f28789y = parcel.readInt();
                aVar.f28761L = parcel.readString();
                aVar.f28762M = parcel.readString();
                aVar.f28763Q = parcel.readInt();
                aVar.f28765U = (Integer) parcel.readSerializable();
                aVar.f28767W = (Integer) parcel.readSerializable();
                aVar.f28768X = (Integer) parcel.readSerializable();
                aVar.f28769Y = (Integer) parcel.readSerializable();
                aVar.f28770Z = (Integer) parcel.readSerializable();
                aVar.f28772a0 = (Integer) parcel.readSerializable();
                aVar.f28774b0 = (Integer) parcel.readSerializable();
                aVar.f28780e0 = (Integer) parcel.readSerializable();
                aVar.f28776c0 = (Integer) parcel.readSerializable();
                aVar.f28778d0 = (Integer) parcel.readSerializable();
                aVar.f28766V = (Boolean) parcel.readSerializable();
                aVar.f28760H = (Locale) parcel.readSerializable();
                aVar.f28782f0 = (Boolean) parcel.readSerializable();
                return aVar;
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f28771a);
            parcel.writeSerializable(this.f28773b);
            parcel.writeSerializable(this.f28775c);
            parcel.writeSerializable(this.f28777d);
            parcel.writeSerializable(this.f28779e);
            parcel.writeSerializable(this.f28781f);
            parcel.writeSerializable(this.f28783g);
            parcel.writeSerializable(this.f28784h);
            parcel.writeInt(this.f28785j);
            parcel.writeString(this.f28786k);
            parcel.writeInt(this.f28787l);
            parcel.writeInt(this.f28788x);
            parcel.writeInt(this.f28789y);
            String str = this.f28761L;
            parcel.writeString(str != null ? str.toString() : null);
            CharSequence charSequence = this.f28762M;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            parcel.writeInt(this.f28763Q);
            parcel.writeSerializable(this.f28765U);
            parcel.writeSerializable(this.f28767W);
            parcel.writeSerializable(this.f28768X);
            parcel.writeSerializable(this.f28769Y);
            parcel.writeSerializable(this.f28770Z);
            parcel.writeSerializable(this.f28772a0);
            parcel.writeSerializable(this.f28774b0);
            parcel.writeSerializable(this.f28780e0);
            parcel.writeSerializable(this.f28776c0);
            parcel.writeSerializable(this.f28778d0);
            parcel.writeSerializable(this.f28766V);
            parcel.writeSerializable(this.f28760H);
            parcel.writeSerializable(this.f28782f0);
        }
    }

    public C8280b(Context context, a aVar) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        a aVar2 = aVar == null ? new a() : aVar;
        int i10 = aVar2.f28771a;
        if (i10 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i10);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i10));
                notFoundException.initCause(e10);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayM29318d = C22984x.m29318d(context, attributeSet, C7477a.f25369c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f28751c = typedArrayM29318d.getDimensionPixelSize(4, -1);
        this.f28757i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f28758j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f28752d = typedArrayM29318d.getDimensionPixelSize(14, -1);
        this.f28753e = typedArrayM29318d.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f28755g = typedArrayM29318d.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f28754f = typedArrayM29318d.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f28756h = typedArrayM29318d.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f28759k = typedArrayM29318d.getInt(24, 1);
        a aVar3 = this.f28750b;
        int i11 = aVar2.f28785j;
        aVar3.f28785j = i11 == -2 ? 255 : i11;
        int i12 = aVar2.f28787l;
        if (i12 != -2) {
            aVar3.f28787l = i12;
        } else if (typedArrayM29318d.hasValue(23)) {
            this.f28750b.f28787l = typedArrayM29318d.getInt(23, 0);
        } else {
            this.f28750b.f28787l = -1;
        }
        String str = aVar2.f28786k;
        if (str != null) {
            this.f28750b.f28786k = str;
        } else if (typedArrayM29318d.hasValue(7)) {
            this.f28750b.f28786k = typedArrayM29318d.getString(7);
        }
        a aVar4 = this.f28750b;
        aVar4.f28761L = aVar2.f28761L;
        CharSequence charSequence = aVar2.f28762M;
        aVar4.f28762M = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        a aVar5 = this.f28750b;
        int i13 = aVar2.f28763Q;
        aVar5.f28763Q = i13 == 0 ? R.plurals.mtrl_badge_content_description : i13;
        int i14 = aVar2.f28764T;
        aVar5.f28764T = i14 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i14;
        Boolean bool = aVar2.f28766V;
        aVar5.f28766V = Boolean.valueOf(bool == null || bool.booleanValue());
        a aVar6 = this.f28750b;
        int i15 = aVar2.f28788x;
        aVar6.f28788x = i15 == -2 ? typedArrayM29318d.getInt(21, -2) : i15;
        a aVar7 = this.f28750b;
        int i16 = aVar2.f28789y;
        aVar7.f28789y = i16 == -2 ? typedArrayM29318d.getInt(22, -2) : i16;
        a aVar8 = this.f28750b;
        Integer num = aVar2.f28779e;
        aVar8.f28779e = Integer.valueOf(num == null ? typedArrayM29318d.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        a aVar9 = this.f28750b;
        Integer num2 = aVar2.f28781f;
        aVar9.f28781f = Integer.valueOf(num2 == null ? typedArrayM29318d.getResourceId(6, 0) : num2.intValue());
        a aVar10 = this.f28750b;
        Integer num3 = aVar2.f28783g;
        aVar10.f28783g = Integer.valueOf(num3 == null ? typedArrayM29318d.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        a aVar11 = this.f28750b;
        Integer num4 = aVar2.f28784h;
        aVar11.f28784h = Integer.valueOf(num4 == null ? typedArrayM29318d.getResourceId(16, 0) : num4.intValue());
        a aVar12 = this.f28750b;
        Integer num5 = aVar2.f28773b;
        aVar12.f28773b = Integer.valueOf(num5 == null ? C25116c.m31232a(context, typedArrayM29318d, 1).getDefaultColor() : num5.intValue());
        a aVar13 = this.f28750b;
        Integer num6 = aVar2.f28777d;
        aVar13.f28777d = Integer.valueOf(num6 == null ? typedArrayM29318d.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = aVar2.f28775c;
        if (num7 != null) {
            this.f28750b.f28775c = num7;
        } else if (typedArrayM29318d.hasValue(9)) {
            this.f28750b.f28775c = Integer.valueOf(C25116c.m31232a(context, typedArrayM29318d, 9).getDefaultColor());
        } else {
            int iIntValue = this.f28750b.f28777d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, C7477a.f25363X);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListM31232a = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 3);
            C25116c.m31232a(context, typedArrayObtainStyledAttributes, 4);
            C25116c.m31232a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i17 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i17, 0);
            typedArrayObtainStyledAttributes.getString(i17);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            C25116c.m31232a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, C7477a.f25346G);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f28750b.f28775c = Integer.valueOf(colorStateListM31232a.getDefaultColor());
        }
        a aVar14 = this.f28750b;
        Integer num8 = aVar2.f28765U;
        aVar14.f28765U = Integer.valueOf(num8 == null ? typedArrayM29318d.getInt(2, 8388661) : num8.intValue());
        a aVar15 = this.f28750b;
        Integer num9 = aVar2.f28767W;
        aVar15.f28767W = Integer.valueOf(num9 == null ? typedArrayM29318d.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        a aVar16 = this.f28750b;
        Integer num10 = aVar2.f28768X;
        aVar16.f28768X = Integer.valueOf(num10 == null ? typedArrayM29318d.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        a aVar17 = this.f28750b;
        Integer num11 = aVar2.f28769Y;
        aVar17.f28769Y = Integer.valueOf(num11 == null ? typedArrayM29318d.getDimensionPixelOffset(18, 0) : num11.intValue());
        a aVar18 = this.f28750b;
        Integer num12 = aVar2.f28770Z;
        aVar18.f28770Z = Integer.valueOf(num12 == null ? typedArrayM29318d.getDimensionPixelOffset(25, 0) : num12.intValue());
        a aVar19 = this.f28750b;
        Integer num13 = aVar2.f28772a0;
        aVar19.f28772a0 = Integer.valueOf(num13 == null ? typedArrayM29318d.getDimensionPixelOffset(19, aVar19.f28769Y.intValue()) : num13.intValue());
        a aVar20 = this.f28750b;
        Integer num14 = aVar2.f28774b0;
        aVar20.f28774b0 = Integer.valueOf(num14 == null ? typedArrayM29318d.getDimensionPixelOffset(26, aVar20.f28770Z.intValue()) : num14.intValue());
        a aVar21 = this.f28750b;
        Integer num15 = aVar2.f28780e0;
        aVar21.f28780e0 = Integer.valueOf(num15 == null ? typedArrayM29318d.getDimensionPixelOffset(20, 0) : num15.intValue());
        a aVar22 = this.f28750b;
        Integer num16 = aVar2.f28776c0;
        aVar22.f28776c0 = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        a aVar23 = this.f28750b;
        Integer num17 = aVar2.f28778d0;
        aVar23.f28778d0 = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        a aVar24 = this.f28750b;
        Boolean bool2 = aVar2.f28782f0;
        aVar24.f28782f0 = Boolean.valueOf(bool2 == null ? typedArrayM29318d.getBoolean(0, false) : bool2.booleanValue());
        typedArrayM29318d.recycle();
        Locale locale = aVar2.f28760H;
        if (locale == null) {
            this.f28750b.f28760H = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f28750b.f28760H = locale;
        }
        this.f28749a = aVar2;
    }
}
