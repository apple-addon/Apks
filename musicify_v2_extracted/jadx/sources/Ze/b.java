package Ze;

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
import p365rf.x;
import p480xf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f28345b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f28346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f28347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f28348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f28350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f28351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28354k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0321a();

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public Locale f28355H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f28356L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public CharSequence f28357M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f28358Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f28359T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public Integer f28360U;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public Integer f28362W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public Integer f28363X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public Integer f28364Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public Integer f28365Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28366a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public Integer f28367a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f28368b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public Integer f28369b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f28370c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public Integer f28371c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f28372d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public Integer f28373d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f28374e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public Integer f28375e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Integer f28376f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public Boolean f28377f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f28378g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f28379h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f28381k;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f28380j = 255;
        public int l = -2;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f28382x = -2;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f28383y = -2;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public Boolean f28361V = Boolean.TRUE;

        /* JADX INFO: renamed from: Ze.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0321a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                a aVar = new a();
                aVar.f28380j = 255;
                aVar.l = -2;
                aVar.f28382x = -2;
                aVar.f28383y = -2;
                aVar.f28361V = Boolean.TRUE;
                aVar.f28366a = parcel.readInt();
                aVar.f28368b = (Integer) parcel.readSerializable();
                aVar.f28370c = (Integer) parcel.readSerializable();
                aVar.f28372d = (Integer) parcel.readSerializable();
                aVar.f28374e = (Integer) parcel.readSerializable();
                aVar.f28376f = (Integer) parcel.readSerializable();
                aVar.f28378g = (Integer) parcel.readSerializable();
                aVar.f28379h = (Integer) parcel.readSerializable();
                aVar.f28380j = parcel.readInt();
                aVar.f28381k = parcel.readString();
                aVar.l = parcel.readInt();
                aVar.f28382x = parcel.readInt();
                aVar.f28383y = parcel.readInt();
                aVar.f28356L = parcel.readString();
                aVar.f28357M = parcel.readString();
                aVar.f28358Q = parcel.readInt();
                aVar.f28360U = (Integer) parcel.readSerializable();
                aVar.f28362W = (Integer) parcel.readSerializable();
                aVar.f28363X = (Integer) parcel.readSerializable();
                aVar.f28364Y = (Integer) parcel.readSerializable();
                aVar.f28365Z = (Integer) parcel.readSerializable();
                aVar.f28367a0 = (Integer) parcel.readSerializable();
                aVar.f28369b0 = (Integer) parcel.readSerializable();
                aVar.f28375e0 = (Integer) parcel.readSerializable();
                aVar.f28371c0 = (Integer) parcel.readSerializable();
                aVar.f28373d0 = (Integer) parcel.readSerializable();
                aVar.f28361V = (Boolean) parcel.readSerializable();
                aVar.f28355H = (Locale) parcel.readSerializable();
                aVar.f28377f0 = (Boolean) parcel.readSerializable();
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
            parcel.writeInt(this.f28366a);
            parcel.writeSerializable(this.f28368b);
            parcel.writeSerializable(this.f28370c);
            parcel.writeSerializable(this.f28372d);
            parcel.writeSerializable(this.f28374e);
            parcel.writeSerializable(this.f28376f);
            parcel.writeSerializable(this.f28378g);
            parcel.writeSerializable(this.f28379h);
            parcel.writeInt(this.f28380j);
            parcel.writeString(this.f28381k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.f28382x);
            parcel.writeInt(this.f28383y);
            String str = this.f28356L;
            parcel.writeString(str != null ? str.toString() : null);
            CharSequence charSequence = this.f28357M;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            parcel.writeInt(this.f28358Q);
            parcel.writeSerializable(this.f28360U);
            parcel.writeSerializable(this.f28362W);
            parcel.writeSerializable(this.f28363X);
            parcel.writeSerializable(this.f28364Y);
            parcel.writeSerializable(this.f28365Z);
            parcel.writeSerializable(this.f28367a0);
            parcel.writeSerializable(this.f28369b0);
            parcel.writeSerializable(this.f28375e0);
            parcel.writeSerializable(this.f28371c0);
            parcel.writeSerializable(this.f28373d0);
            parcel.writeSerializable(this.f28361V);
            parcel.writeSerializable(this.f28355H);
            parcel.writeSerializable(this.f28377f0);
        }
    }

    public b(Context context, a aVar) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        a aVar2 = aVar == null ? new a() : aVar;
        int i10 = aVar2.f28366a;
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
        TypedArray typedArrayD = x.d(context, attributeSet, We.a.f25034c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f28346c = typedArrayD.getDimensionPixelSize(4, -1);
        this.f28352i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f28353j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f28347d = typedArrayD.getDimensionPixelSize(14, -1);
        this.f28348e = typedArrayD.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f28350g = typedArrayD.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f28349f = typedArrayD.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f28351h = typedArrayD.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f28354k = typedArrayD.getInt(24, 1);
        a aVar3 = this.f28345b;
        int i11 = aVar2.f28380j;
        aVar3.f28380j = i11 == -2 ? 255 : i11;
        int i12 = aVar2.l;
        if (i12 != -2) {
            aVar3.l = i12;
        } else if (typedArrayD.hasValue(23)) {
            this.f28345b.l = typedArrayD.getInt(23, 0);
        } else {
            this.f28345b.l = -1;
        }
        String str = aVar2.f28381k;
        if (str != null) {
            this.f28345b.f28381k = str;
        } else if (typedArrayD.hasValue(7)) {
            this.f28345b.f28381k = typedArrayD.getString(7);
        }
        a aVar4 = this.f28345b;
        aVar4.f28356L = aVar2.f28356L;
        CharSequence charSequence = aVar2.f28357M;
        aVar4.f28357M = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        a aVar5 = this.f28345b;
        int i13 = aVar2.f28358Q;
        aVar5.f28358Q = i13 == 0 ? R.plurals.mtrl_badge_content_description : i13;
        int i14 = aVar2.f28359T;
        aVar5.f28359T = i14 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i14;
        Boolean bool = aVar2.f28361V;
        aVar5.f28361V = Boolean.valueOf(bool == null || bool.booleanValue());
        a aVar6 = this.f28345b;
        int i15 = aVar2.f28382x;
        aVar6.f28382x = i15 == -2 ? typedArrayD.getInt(21, -2) : i15;
        a aVar7 = this.f28345b;
        int i16 = aVar2.f28383y;
        aVar7.f28383y = i16 == -2 ? typedArrayD.getInt(22, -2) : i16;
        a aVar8 = this.f28345b;
        Integer num = aVar2.f28374e;
        aVar8.f28374e = Integer.valueOf(num == null ? typedArrayD.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        a aVar9 = this.f28345b;
        Integer num2 = aVar2.f28376f;
        aVar9.f28376f = Integer.valueOf(num2 == null ? typedArrayD.getResourceId(6, 0) : num2.intValue());
        a aVar10 = this.f28345b;
        Integer num3 = aVar2.f28378g;
        aVar10.f28378g = Integer.valueOf(num3 == null ? typedArrayD.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        a aVar11 = this.f28345b;
        Integer num4 = aVar2.f28379h;
        aVar11.f28379h = Integer.valueOf(num4 == null ? typedArrayD.getResourceId(16, 0) : num4.intValue());
        a aVar12 = this.f28345b;
        Integer num5 = aVar2.f28368b;
        aVar12.f28368b = Integer.valueOf(num5 == null ? c.a(context, typedArrayD, 1).getDefaultColor() : num5.intValue());
        a aVar13 = this.f28345b;
        Integer num6 = aVar2.f28372d;
        aVar13.f28372d = Integer.valueOf(num6 == null ? typedArrayD.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = aVar2.f28370c;
        if (num7 != null) {
            this.f28345b.f28370c = num7;
        } else if (typedArrayD.hasValue(9)) {
            this.f28345b.f28370c = Integer.valueOf(c.a(context, typedArrayD, 9).getDefaultColor());
        } else {
            int iIntValue = this.f28345b.f28372d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, We.a.f25028X);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, 3);
            c.a(context, typedArrayObtainStyledAttributes, 4);
            c.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i17 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i17, 0);
            typedArrayObtainStyledAttributes.getString(i17);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            c.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, We.a.f25011G);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f28345b.f28370c = Integer.valueOf(colorStateListA.getDefaultColor());
        }
        a aVar14 = this.f28345b;
        Integer num8 = aVar2.f28360U;
        aVar14.f28360U = Integer.valueOf(num8 == null ? typedArrayD.getInt(2, 8388661) : num8.intValue());
        a aVar15 = this.f28345b;
        Integer num9 = aVar2.f28362W;
        aVar15.f28362W = Integer.valueOf(num9 == null ? typedArrayD.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        a aVar16 = this.f28345b;
        Integer num10 = aVar2.f28363X;
        aVar16.f28363X = Integer.valueOf(num10 == null ? typedArrayD.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        a aVar17 = this.f28345b;
        Integer num11 = aVar2.f28364Y;
        aVar17.f28364Y = Integer.valueOf(num11 == null ? typedArrayD.getDimensionPixelOffset(18, 0) : num11.intValue());
        a aVar18 = this.f28345b;
        Integer num12 = aVar2.f28365Z;
        aVar18.f28365Z = Integer.valueOf(num12 == null ? typedArrayD.getDimensionPixelOffset(25, 0) : num12.intValue());
        a aVar19 = this.f28345b;
        Integer num13 = aVar2.f28367a0;
        aVar19.f28367a0 = Integer.valueOf(num13 == null ? typedArrayD.getDimensionPixelOffset(19, aVar19.f28364Y.intValue()) : num13.intValue());
        a aVar20 = this.f28345b;
        Integer num14 = aVar2.f28369b0;
        aVar20.f28369b0 = Integer.valueOf(num14 == null ? typedArrayD.getDimensionPixelOffset(26, aVar20.f28365Z.intValue()) : num14.intValue());
        a aVar21 = this.f28345b;
        Integer num15 = aVar2.f28375e0;
        aVar21.f28375e0 = Integer.valueOf(num15 == null ? typedArrayD.getDimensionPixelOffset(20, 0) : num15.intValue());
        a aVar22 = this.f28345b;
        Integer num16 = aVar2.f28371c0;
        aVar22.f28371c0 = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        a aVar23 = this.f28345b;
        Integer num17 = aVar2.f28373d0;
        aVar23.f28373d0 = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        a aVar24 = this.f28345b;
        Boolean bool2 = aVar2.f28377f0;
        aVar24.f28377f0 = Boolean.valueOf(bool2 == null ? typedArrayD.getBoolean(0, false) : bool2.booleanValue());
        typedArrayD.recycle();
        Locale locale = aVar2.f28355H;
        if (locale == null) {
            this.f28345b.f28355H = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f28345b.f28355H = locale;
        }
        this.f28344a = aVar2;
    }
}
