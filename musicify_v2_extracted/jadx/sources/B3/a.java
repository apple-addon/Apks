package B3;

import C3.d0;
import F3.m;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f815A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f816B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final String f817C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String f818D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f819E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final String f820F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final String f821G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final String f822H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final String f823I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final String f824J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final String f825K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final String f826L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f827s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f828t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f829u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f830v;
    public static final String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f831x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f832y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f833z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f844k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f850r;

    /* JADX INFO: renamed from: B3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0012a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f851a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bitmap f852b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Layout.Alignment f853c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Layout.Alignment f854d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f855e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f856f = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f857g = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f858h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f859i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f860j = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f861k = -3.4028235E38f;
        public float l = -3.4028235E38f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f862m = -3.4028235E38f;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f863n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f864o = -16777216;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f865p = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f866q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f867r;

        public final a a() {
            return new a(this.f851a, this.f853c, this.f854d, this.f852b, this.f855e, this.f856f, this.f857g, this.f858h, this.f859i, this.f860j, this.f861k, this.l, this.f862m, this.f863n, this.f864o, this.f865p, this.f866q, this.f867r);
        }

        public final void b(CharSequence charSequence) {
            this.f851a = charSequence;
            this.f852b = null;
        }
    }

    static {
        C0012a c0012a = new C0012a();
        c0012a.f851a = "";
        c0012a.f852b = null;
        c0012a.a();
        int i10 = d0.f1720a;
        f827s = Integer.toString(0, 36);
        f828t = Integer.toString(17, 36);
        f829u = Integer.toString(1, 36);
        f830v = Integer.toString(2, 36);
        w = Integer.toString(3, 36);
        f831x = Integer.toString(18, 36);
        f832y = Integer.toString(4, 36);
        f833z = Integer.toString(5, 36);
        f815A = Integer.toString(6, 36);
        f816B = Integer.toString(7, 36);
        f817C = Integer.toString(8, 36);
        f818D = Integer.toString(9, 36);
        f819E = Integer.toString(10, 36);
        f820F = Integer.toString(11, 36);
        f821G = Integer.toString(12, 36);
        f822H = Integer.toString(13, 36);
        f823I = Integer.toString(14, 36);
        f824J = Integer.toString(15, 36);
        f825K = Integer.toString(16, 36);
        f826L = Integer.toString(19, 36);
    }

    public a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            m.n(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f834a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f834a = charSequence.toString();
        } else {
            this.f834a = null;
        }
        this.f835b = alignment;
        this.f836c = alignment2;
        this.f837d = bitmap;
        this.f838e = f10;
        this.f839f = i10;
        this.f840g = i11;
        this.f841h = f11;
        this.f842i = i12;
        this.f843j = f13;
        this.f844k = f14;
        this.l = z10;
        this.f845m = i14;
        this.f846n = i13;
        this.f847o = f12;
        this.f848p = i15;
        this.f849q = f15;
        this.f850r = i16;
    }

    public static a b(Bundle bundle) {
        C0012a c0012a = new C0012a();
        CharSequence charSequence = bundle.getCharSequence(f827s);
        if (charSequence != null) {
            c0012a.b(charSequence);
            ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(f828t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                for (Bundle bundle2 : parcelableArrayList) {
                    int i10 = bundle2.getInt(d.f874a);
                    int i11 = bundle2.getInt(d.f875b);
                    int i12 = bundle2.getInt(d.f876c);
                    int i13 = bundle2.getInt(d.f877d, -1);
                    Bundle bundle3 = bundle2.getBundle(d.f878e);
                    if (i13 == 1) {
                        bundle3.getClass();
                        String string = bundle3.getString(g.f879c);
                        string.getClass();
                        spannableStringValueOf.setSpan(new g(string, bundle3.getInt(g.f880d)), i10, i11, i12);
                    } else if (i13 == 2) {
                        bundle3.getClass();
                        spannableStringValueOf.setSpan(new i(bundle3.getInt(i.f883d), bundle3.getInt(i.f884e), bundle3.getInt(i.f885f)), i10, i11, i12);
                    } else if (i13 == 3) {
                        spannableStringValueOf.setSpan(new e(), i10, i11, i12);
                    } else if (i13 == 4) {
                        bundle3.getClass();
                        String string2 = bundle3.getString(j.f889b);
                        string2.getClass();
                        spannableStringValueOf.setSpan(new j(string2), i10, i11, i12);
                    }
                }
                c0012a.b(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f829u);
        if (alignment != null) {
            c0012a.f853c = alignment;
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f830v);
        if (alignment2 != null) {
            c0012a.f854d = alignment2;
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(w);
        if (bitmap != null) {
            c0012a.f852b = bitmap;
            c0012a.f851a = null;
        } else {
            byte[] byteArray = bundle.getByteArray(f831x);
            if (byteArray != null) {
                c0012a.f852b = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                c0012a.f851a = null;
            }
        }
        String str = f832y;
        if (bundle.containsKey(str)) {
            String str2 = f833z;
            if (bundle.containsKey(str2)) {
                float f10 = bundle.getFloat(str);
                int i14 = bundle.getInt(str2);
                c0012a.f855e = f10;
                c0012a.f856f = i14;
            }
        }
        String str3 = f815A;
        if (bundle.containsKey(str3)) {
            c0012a.f857g = bundle.getInt(str3);
        }
        String str4 = f816B;
        if (bundle.containsKey(str4)) {
            c0012a.f858h = bundle.getFloat(str4);
        }
        String str5 = f817C;
        if (bundle.containsKey(str5)) {
            c0012a.f859i = bundle.getInt(str5);
        }
        String str6 = f819E;
        if (bundle.containsKey(str6)) {
            String str7 = f818D;
            if (bundle.containsKey(str7)) {
                float f11 = bundle.getFloat(str6);
                int i15 = bundle.getInt(str7);
                c0012a.f861k = f11;
                c0012a.f860j = i15;
            }
        }
        String str8 = f820F;
        if (bundle.containsKey(str8)) {
            c0012a.l = bundle.getFloat(str8);
        }
        String str9 = f821G;
        if (bundle.containsKey(str9)) {
            c0012a.f862m = bundle.getFloat(str9);
        }
        String str10 = f822H;
        if (bundle.containsKey(str10)) {
            c0012a.f864o = bundle.getInt(str10);
            c0012a.f863n = true;
        }
        if (!bundle.getBoolean(f823I, false)) {
            c0012a.f863n = false;
        }
        String str11 = f824J;
        if (bundle.containsKey(str11)) {
            c0012a.f865p = bundle.getInt(str11);
        }
        String str12 = f825K;
        if (bundle.containsKey(str12)) {
            c0012a.f866q = bundle.getFloat(str12);
        }
        String str13 = f826L;
        if (bundle.containsKey(str13)) {
            c0012a.f867r = bundle.getInt(str13);
        }
        return c0012a.a();
    }

    public final C0012a a() {
        C0012a c0012a = new C0012a();
        c0012a.f851a = this.f834a;
        c0012a.f852b = this.f837d;
        c0012a.f853c = this.f835b;
        c0012a.f854d = this.f836c;
        c0012a.f855e = this.f838e;
        c0012a.f856f = this.f839f;
        c0012a.f857g = this.f840g;
        c0012a.f858h = this.f841h;
        c0012a.f859i = this.f842i;
        c0012a.f860j = this.f846n;
        c0012a.f861k = this.f847o;
        c0012a.l = this.f843j;
        c0012a.f862m = this.f844k;
        c0012a.f863n = this.l;
        c0012a.f864o = this.f845m;
        c0012a.f865p = this.f848p;
        c0012a.f866q = this.f849q;
        c0012a.f867r = this.f850r;
        return c0012a;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f834a;
        if (charSequence != null) {
            bundle.putCharSequence(f827s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = d.f874a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
                    gVar.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(g.f879c, gVar.f881a);
                    bundle2.putInt(g.f880d, gVar.f882b);
                    arrayList.add(d.a(spanned, gVar, 1, bundle2));
                }
                for (i iVar : (i[]) spanned.getSpans(0, spanned.length(), i.class)) {
                    iVar.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(i.f883d, iVar.f886a);
                    bundle3.putInt(i.f884e, iVar.f887b);
                    bundle3.putInt(i.f885f, iVar.f888c);
                    arrayList.add(d.a(spanned, iVar, 2, bundle3));
                }
                for (e eVar : (e[]) spanned.getSpans(0, spanned.length(), e.class)) {
                    arrayList.add(d.a(spanned, eVar, 3, null));
                }
                for (j jVar : (j[]) spanned.getSpans(0, spanned.length(), j.class)) {
                    jVar.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(j.f889b, jVar.f890a);
                    arrayList.add(d.a(spanned, jVar, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(f828t, arrayList);
                }
            }
        }
        bundle.putSerializable(f829u, this.f835b);
        bundle.putSerializable(f830v, this.f836c);
        bundle.putFloat(f832y, this.f838e);
        bundle.putInt(f833z, this.f839f);
        bundle.putInt(f815A, this.f840g);
        bundle.putFloat(f816B, this.f841h);
        bundle.putInt(f817C, this.f842i);
        bundle.putInt(f818D, this.f846n);
        bundle.putFloat(f819E, this.f847o);
        bundle.putFloat(f820F, this.f843j);
        bundle.putFloat(f821G, this.f844k);
        bundle.putBoolean(f823I, this.l);
        bundle.putInt(f822H, this.f845m);
        bundle.putInt(f824J, this.f848p);
        bundle.putFloat(f825K, this.f849q);
        bundle.putInt(f826L, this.f850r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!TextUtils.equals(this.f834a, aVar.f834a) || this.f835b != aVar.f835b || this.f836c != aVar.f836c) {
            return false;
        }
        Bitmap bitmap = aVar.f837d;
        Bitmap bitmap2 = this.f837d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.f838e == aVar.f838e && this.f839f == aVar.f839f && this.f840g == aVar.f840g && this.f841h == aVar.f841h && this.f842i == aVar.f842i && this.f843j == aVar.f843j && this.f844k == aVar.f844k && this.l == aVar.l && this.f845m == aVar.f845m && this.f846n == aVar.f846n && this.f847o == aVar.f847o && this.f848p == aVar.f848p && this.f849q == aVar.f849q && this.f850r == aVar.f850r;
    }

    public final int hashCode() {
        CharSequence charSequence = this.f834a;
        return Objects.hash(charSequence != null ? charSequence.toString() : null, this.f835b, this.f836c, this.f837d, Float.valueOf(this.f838e), Integer.valueOf(this.f839f), Integer.valueOf(this.f840g), Float.valueOf(this.f841h), Integer.valueOf(this.f842i), Float.valueOf(this.f843j), Float.valueOf(this.f844k), Boolean.valueOf(this.l), Integer.valueOf(this.f845m), Integer.valueOf(this.f846n), Float.valueOf(this.f847o), Integer.valueOf(this.f848p), Float.valueOf(this.f849q), Integer.valueOf(this.f850r));
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        StringBuilder sb2 = new StringBuilder("Cue(");
        sb2.append((Object) this.f834a);
        sb2.append(", textAlignment: ");
        sb2.append(this.f835b);
        sb2.append(", multiRowAlignment: ");
        sb2.append(this.f836c);
        sb2.append(", line: ");
        float f10 = this.f838e;
        sb2.append(f10);
        sb2.append(", lineType: ");
        String str4 = "unset";
        if (this.f839f == 0) {
            str = "fraction";
        } else {
            str = f10 == 1.0f ? "number" : "unset";
        }
        sb2.append(str);
        sb2.append(", lineAnchor: ");
        String str5 = TtmlNode.END;
        int i10 = this.f840g;
        if (i10 == 0) {
            str2 = TtmlNode.START;
        } else if (i10 == 1) {
            str2 = "middle";
        } else {
            str2 = i10 == 2 ? TtmlNode.END : "unset";
        }
        sb2.append(str2);
        sb2.append(", position: ");
        sb2.append(this.f841h);
        sb2.append(", positionAnchor: ");
        int i11 = this.f842i;
        if (i11 == 0) {
            str5 = TtmlNode.START;
        } else if (i11 == 1) {
            str5 = "middle";
        } else if (i11 != 2) {
            str5 = "unset";
        }
        sb2.append(str5);
        sb2.append(", size: ");
        sb2.append(this.f843j);
        sb2.append(", textSizeType: ");
        int i12 = this.f846n;
        if (i12 == 0) {
            str4 = "fractional";
        } else if (i12 == 1) {
            str4 = "f-ignore-padding";
        } else if (i12 == 2) {
            str4 = "absolute";
        }
        sb2.append(str4);
        sb2.append(", textSize: ");
        sb2.append(this.f847o);
        sb2.append(", verticalType: ");
        if (f10 == 2.0f) {
            str3 = "V-LR";
        } else {
            str3 = f10 == 1.0f ? "V-RL" : "UNSET";
        }
        sb2.append(str3);
        sb2.append(", shearDegrees: ");
        sb2.append(this.f849q);
        sb2.append(", )");
        return sb2.toString();
    }
}
