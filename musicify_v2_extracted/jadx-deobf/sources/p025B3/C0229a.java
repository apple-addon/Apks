package p025B3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: B3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0229a {

    /* JADX INFO: renamed from: A */
    public static final String f793A;

    /* JADX INFO: renamed from: B */
    public static final String f794B;

    /* JADX INFO: renamed from: C */
    public static final String f795C;

    /* JADX INFO: renamed from: D */
    public static final String f796D;

    /* JADX INFO: renamed from: E */
    public static final String f797E;

    /* JADX INFO: renamed from: F */
    public static final String f798F;

    /* JADX INFO: renamed from: G */
    public static final String f799G;

    /* JADX INFO: renamed from: H */
    public static final String f800H;

    /* JADX INFO: renamed from: I */
    public static final String f801I;

    /* JADX INFO: renamed from: J */
    public static final String f802J;

    /* JADX INFO: renamed from: K */
    public static final String f803K;

    /* JADX INFO: renamed from: L */
    public static final String f804L;

    /* JADX INFO: renamed from: s */
    public static final String f805s;

    /* JADX INFO: renamed from: t */
    public static final String f806t;

    /* JADX INFO: renamed from: u */
    public static final String f807u;

    /* JADX INFO: renamed from: v */
    public static final String f808v;

    /* JADX INFO: renamed from: w */
    public static final String f809w;

    /* JADX INFO: renamed from: x */
    public static final String f810x;

    /* JADX INFO: renamed from: y */
    public static final String f811y;

    /* JADX INFO: renamed from: z */
    public static final String f812z;

    /* JADX INFO: renamed from: a */
    public final CharSequence f813a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f814b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f815c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f816d;

    /* JADX INFO: renamed from: e */
    public final float f817e;

    /* JADX INFO: renamed from: f */
    public final int f818f;

    /* JADX INFO: renamed from: g */
    public final int f819g;

    /* JADX INFO: renamed from: h */
    public final float f820h;

    /* JADX INFO: renamed from: i */
    public final int f821i;

    /* JADX INFO: renamed from: j */
    public final float f822j;

    /* JADX INFO: renamed from: k */
    public final float f823k;

    /* JADX INFO: renamed from: l */
    public final boolean f824l;

    /* JADX INFO: renamed from: m */
    public final int f825m;

    /* JADX INFO: renamed from: n */
    public final int f826n;

    /* JADX INFO: renamed from: o */
    public final float f827o;

    /* JADX INFO: renamed from: p */
    public final int f828p;

    /* JADX INFO: renamed from: q */
    public final float f829q;

    /* JADX INFO: renamed from: r */
    public final int f830r;

    /* JADX INFO: renamed from: B3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public CharSequence f831a = null;

        /* JADX INFO: renamed from: b */
        public Bitmap f832b = null;

        /* JADX INFO: renamed from: c */
        public Layout.Alignment f833c = null;

        /* JADX INFO: renamed from: d */
        public Layout.Alignment f834d = null;

        /* JADX INFO: renamed from: e */
        public float f835e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f836f = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: g */
        public int f837g = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: h */
        public float f838h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f839i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public int f840j = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: k */
        public float f841k = -3.4028235E38f;

        /* JADX INFO: renamed from: l */
        public float f842l = -3.4028235E38f;

        /* JADX INFO: renamed from: m */
        public float f843m = -3.4028235E38f;

        /* JADX INFO: renamed from: n */
        public boolean f844n = false;

        /* JADX INFO: renamed from: o */
        public int f845o = -16777216;

        /* JADX INFO: renamed from: p */
        public int f846p = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: q */
        public float f847q;

        /* JADX INFO: renamed from: r */
        public int f848r;

        /* JADX INFO: renamed from: a */
        public final C0229a m477a() {
            return new C0229a(this.f831a, this.f833c, this.f834d, this.f832b, this.f835e, this.f836f, this.f837g, this.f838h, this.f839i, this.f840j, this.f841k, this.f842l, this.f843m, this.f844n, this.f845o, this.f846p, this.f847q, this.f848r);
        }

        /* JADX INFO: renamed from: b */
        public final void m478b(CharSequence charSequence) {
            this.f831a = charSequence;
            this.f832b = null;
        }
    }

    static {
        a aVar = new a();
        aVar.f831a = "";
        aVar.f832b = null;
        aVar.m477a();
        int i10 = C0519d0.f1713a;
        f805s = Integer.toString(0, 36);
        f806t = Integer.toString(17, 36);
        f807u = Integer.toString(1, 36);
        f808v = Integer.toString(2, 36);
        f809w = Integer.toString(3, 36);
        f810x = Integer.toString(18, 36);
        f811y = Integer.toString(4, 36);
        f812z = Integer.toString(5, 36);
        f793A = Integer.toString(6, 36);
        f794B = Integer.toString(7, 36);
        f795C = Integer.toString(8, 36);
        f796D = Integer.toString(9, 36);
        f797E = Integer.toString(10, 36);
        f798F = Integer.toString(11, 36);
        f799G = Integer.toString(12, 36);
        f800H = Integer.toString(13, 36);
        f801I = Integer.toString(14, 36);
        f802J = Integer.toString(15, 36);
        f803K = Integer.toString(16, 36);
        f804L = Integer.toString(19, 36);
    }

    public C0229a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            C1255m.m2200n(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f813a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f813a = charSequence.toString();
        } else {
            this.f813a = null;
        }
        this.f814b = alignment;
        this.f815c = alignment2;
        this.f816d = bitmap;
        this.f817e = f10;
        this.f818f = i10;
        this.f819g = i11;
        this.f820h = f11;
        this.f821i = i12;
        this.f822j = f13;
        this.f823k = f14;
        this.f824l = z10;
        this.f825m = i14;
        this.f826n = i13;
        this.f827o = f12;
        this.f828p = i15;
        this.f829q = f15;
        this.f830r = i16;
    }

    /* JADX INFO: renamed from: b */
    public static C0229a m474b(Bundle bundle) {
        a aVar = new a();
        CharSequence charSequence = bundle.getCharSequence(f805s);
        if (charSequence != null) {
            aVar.m478b(charSequence);
            ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(f806t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                for (Bundle bundle2 : parcelableArrayList) {
                    int i10 = bundle2.getInt(C0232d.f855a);
                    int i11 = bundle2.getInt(C0232d.f856b);
                    int i12 = bundle2.getInt(C0232d.f857c);
                    int i13 = bundle2.getInt(C0232d.f858d, -1);
                    Bundle bundle3 = bundle2.getBundle(C0232d.f859e);
                    if (i13 == 1) {
                        bundle3.getClass();
                        String string = bundle3.getString(C0235g.f860c);
                        string.getClass();
                        spannableStringValueOf.setSpan(new C0235g(string, bundle3.getInt(C0235g.f861d)), i10, i11, i12);
                    } else if (i13 == 2) {
                        bundle3.getClass();
                        spannableStringValueOf.setSpan(new C0237i(bundle3.getInt(C0237i.f864d), bundle3.getInt(C0237i.f865e), bundle3.getInt(C0237i.f866f)), i10, i11, i12);
                    } else if (i13 == 3) {
                        spannableStringValueOf.setSpan(new C0233e(), i10, i11, i12);
                    } else if (i13 == 4) {
                        bundle3.getClass();
                        String string2 = bundle3.getString(C0238j.f870b);
                        string2.getClass();
                        spannableStringValueOf.setSpan(new C0238j(string2), i10, i11, i12);
                    }
                }
                aVar.m478b(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f807u);
        if (alignment != null) {
            aVar.f833c = alignment;
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f808v);
        if (alignment2 != null) {
            aVar.f834d = alignment2;
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f809w);
        if (bitmap != null) {
            aVar.f832b = bitmap;
            aVar.f831a = null;
        } else {
            byte[] byteArray = bundle.getByteArray(f810x);
            if (byteArray != null) {
                aVar.f832b = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                aVar.f831a = null;
            }
        }
        String str = f811y;
        if (bundle.containsKey(str)) {
            String str2 = f812z;
            if (bundle.containsKey(str2)) {
                float f10 = bundle.getFloat(str);
                int i14 = bundle.getInt(str2);
                aVar.f835e = f10;
                aVar.f836f = i14;
            }
        }
        String str3 = f793A;
        if (bundle.containsKey(str3)) {
            aVar.f837g = bundle.getInt(str3);
        }
        String str4 = f794B;
        if (bundle.containsKey(str4)) {
            aVar.f838h = bundle.getFloat(str4);
        }
        String str5 = f795C;
        if (bundle.containsKey(str5)) {
            aVar.f839i = bundle.getInt(str5);
        }
        String str6 = f797E;
        if (bundle.containsKey(str6)) {
            String str7 = f796D;
            if (bundle.containsKey(str7)) {
                float f11 = bundle.getFloat(str6);
                int i15 = bundle.getInt(str7);
                aVar.f841k = f11;
                aVar.f840j = i15;
            }
        }
        String str8 = f798F;
        if (bundle.containsKey(str8)) {
            aVar.f842l = bundle.getFloat(str8);
        }
        String str9 = f799G;
        if (bundle.containsKey(str9)) {
            aVar.f843m = bundle.getFloat(str9);
        }
        String str10 = f800H;
        if (bundle.containsKey(str10)) {
            aVar.f845o = bundle.getInt(str10);
            aVar.f844n = true;
        }
        if (!bundle.getBoolean(f801I, false)) {
            aVar.f844n = false;
        }
        String str11 = f802J;
        if (bundle.containsKey(str11)) {
            aVar.f846p = bundle.getInt(str11);
        }
        String str12 = f803K;
        if (bundle.containsKey(str12)) {
            aVar.f847q = bundle.getFloat(str12);
        }
        String str13 = f804L;
        if (bundle.containsKey(str13)) {
            aVar.f848r = bundle.getInt(str13);
        }
        return aVar.m477a();
    }

    /* JADX INFO: renamed from: a */
    public final a m475a() {
        a aVar = new a();
        aVar.f831a = this.f813a;
        aVar.f832b = this.f816d;
        aVar.f833c = this.f814b;
        aVar.f834d = this.f815c;
        aVar.f835e = this.f817e;
        aVar.f836f = this.f818f;
        aVar.f837g = this.f819g;
        aVar.f838h = this.f820h;
        aVar.f839i = this.f821i;
        aVar.f840j = this.f826n;
        aVar.f841k = this.f827o;
        aVar.f842l = this.f822j;
        aVar.f843m = this.f823k;
        aVar.f844n = this.f824l;
        aVar.f845o = this.f825m;
        aVar.f846p = this.f828p;
        aVar.f847q = this.f829q;
        aVar.f848r = this.f830r;
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m476c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f813a;
        if (charSequence != null) {
            bundle.putCharSequence(f805s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = C0232d.f855a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (C0235g c0235g : (C0235g[]) spanned.getSpans(0, spanned.length(), C0235g.class)) {
                    c0235g.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(C0235g.f860c, c0235g.f862a);
                    bundle2.putInt(C0235g.f861d, c0235g.f863b);
                    arrayList.add(C0232d.m481a(spanned, c0235g, 1, bundle2));
                }
                for (C0237i c0237i : (C0237i[]) spanned.getSpans(0, spanned.length(), C0237i.class)) {
                    c0237i.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(C0237i.f864d, c0237i.f867a);
                    bundle3.putInt(C0237i.f865e, c0237i.f868b);
                    bundle3.putInt(C0237i.f866f, c0237i.f869c);
                    arrayList.add(C0232d.m481a(spanned, c0237i, 2, bundle3));
                }
                for (C0233e c0233e : (C0233e[]) spanned.getSpans(0, spanned.length(), C0233e.class)) {
                    arrayList.add(C0232d.m481a(spanned, c0233e, 3, null));
                }
                for (C0238j c0238j : (C0238j[]) spanned.getSpans(0, spanned.length(), C0238j.class)) {
                    c0238j.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(C0238j.f870b, c0238j.f871a);
                    arrayList.add(C0232d.m481a(spanned, c0238j, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(f806t, arrayList);
                }
            }
        }
        bundle.putSerializable(f807u, this.f814b);
        bundle.putSerializable(f808v, this.f815c);
        bundle.putFloat(f811y, this.f817e);
        bundle.putInt(f812z, this.f818f);
        bundle.putInt(f793A, this.f819g);
        bundle.putFloat(f794B, this.f820h);
        bundle.putInt(f795C, this.f821i);
        bundle.putInt(f796D, this.f826n);
        bundle.putFloat(f797E, this.f827o);
        bundle.putFloat(f798F, this.f822j);
        bundle.putFloat(f799G, this.f823k);
        bundle.putBoolean(f801I, this.f824l);
        bundle.putInt(f800H, this.f825m);
        bundle.putInt(f802J, this.f828p);
        bundle.putFloat(f803K, this.f829q);
        bundle.putInt(f804L, this.f830r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0229a.class != obj.getClass()) {
            return false;
        }
        C0229a c0229a = (C0229a) obj;
        if (!TextUtils.equals(this.f813a, c0229a.f813a) || this.f814b != c0229a.f814b || this.f815c != c0229a.f815c) {
            return false;
        }
        Bitmap bitmap = c0229a.f816d;
        Bitmap bitmap2 = this.f816d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.f817e == c0229a.f817e && this.f818f == c0229a.f818f && this.f819g == c0229a.f819g && this.f820h == c0229a.f820h && this.f821i == c0229a.f821i && this.f822j == c0229a.f822j && this.f823k == c0229a.f823k && this.f824l == c0229a.f824l && this.f825m == c0229a.f825m && this.f826n == c0229a.f826n && this.f827o == c0229a.f827o && this.f828p == c0229a.f828p && this.f829q == c0229a.f829q && this.f830r == c0229a.f830r;
    }

    public final int hashCode() {
        CharSequence charSequence = this.f813a;
        return Objects.hash(charSequence != null ? charSequence.toString() : null, this.f814b, this.f815c, this.f816d, Float.valueOf(this.f817e), Integer.valueOf(this.f818f), Integer.valueOf(this.f819g), Float.valueOf(this.f820h), Integer.valueOf(this.f821i), Float.valueOf(this.f822j), Float.valueOf(this.f823k), Boolean.valueOf(this.f824l), Integer.valueOf(this.f825m), Integer.valueOf(this.f826n), Float.valueOf(this.f827o), Integer.valueOf(this.f828p), Float.valueOf(this.f829q), Integer.valueOf(this.f830r));
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        StringBuilder sb2 = new StringBuilder("Cue(");
        sb2.append((Object) this.f813a);
        sb2.append(", textAlignment: ");
        sb2.append(this.f814b);
        sb2.append(", multiRowAlignment: ");
        sb2.append(this.f815c);
        sb2.append(", line: ");
        float f10 = this.f817e;
        sb2.append(f10);
        sb2.append(", lineType: ");
        String str4 = "unset";
        if (this.f818f == 0) {
            str = "fraction";
        } else {
            str = f10 == 1.0f ? "number" : "unset";
        }
        sb2.append(str);
        sb2.append(", lineAnchor: ");
        String str5 = TtmlNode.END;
        int i10 = this.f819g;
        if (i10 == 0) {
            str2 = TtmlNode.START;
        } else if (i10 == 1) {
            str2 = "middle";
        } else {
            str2 = i10 == 2 ? TtmlNode.END : "unset";
        }
        sb2.append(str2);
        sb2.append(", position: ");
        sb2.append(this.f820h);
        sb2.append(", positionAnchor: ");
        int i11 = this.f821i;
        if (i11 == 0) {
            str5 = TtmlNode.START;
        } else if (i11 == 1) {
            str5 = "middle";
        } else if (i11 != 2) {
            str5 = "unset";
        }
        sb2.append(str5);
        sb2.append(", size: ");
        sb2.append(this.f822j);
        sb2.append(", textSizeType: ");
        int i12 = this.f826n;
        if (i12 == 0) {
            str4 = "fractional";
        } else if (i12 == 1) {
            str4 = "f-ignore-padding";
        } else if (i12 == 2) {
            str4 = "absolute";
        }
        sb2.append(str4);
        sb2.append(", textSize: ");
        sb2.append(this.f827o);
        sb2.append(", verticalType: ");
        if (f10 == 2.0f) {
            str3 = "V-LR";
        } else {
            str3 = f10 == 1.0f ? "V-RL" : "UNSET";
        }
        sb2.append(str3);
        sb2.append(", shearDegrees: ");
        sb2.append(this.f829q);
        sb2.append(", )");
        return sb2.toString();
    }
}
