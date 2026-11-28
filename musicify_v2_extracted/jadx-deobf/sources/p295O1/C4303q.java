package p295O1;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.SeekBarPreference;
import com.apple.android.music.R;
import com.apple.android.music.settings.view.ProfilePreference;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17026N4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17019M4;
import dk.InterfaceC18177e;
import hk.AbstractC18993a;
import hk.C19015u;
import hk.C19017w;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;
import p371Re.InterfaceC5193Q;
import p718jh.C19564b;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4303q implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14594a;

    public /* synthetic */ C4303q(int i10) {
        this.f14594a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C19017w m6503b(String output, Number number) {
        C19981l.m26525g(output, "output");
        return new C19017w("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m6516o(-1, output)));
    }

    /* JADX INFO: renamed from: c */
    public static final C19017w m6504c(InterfaceC18177e keyDescriptor) {
        C19981l.m26525g(keyDescriptor, "keyDescriptor");
        return new C19017w("Value of type '" + keyDescriptor.mo24201h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: d */
    public static final C19015u m6505d(int i10, String message) {
        C19981l.m26525g(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new C19015u(message);
    }

    /* JADX INFO: renamed from: e */
    public static final C19015u m6506e(String message, CharSequence input, int i10) {
        C19981l.m26525g(message, "message");
        C19981l.m26525g(input, "input");
        return m6505d(i10, message + "\nJSON input: " + ((Object) m6516o(i10, input)));
    }

    /* JADX INFO: renamed from: f */
    public static int m6507f(C19564b c19564b, boolean z10) {
        int i10 = c19564b.f62836b;
        int i11 = c19564b.f62837c;
        int i12 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            byte b10 = -1;
            int i15 = 0;
            for (int i16 = 0; i16 < i10; i16++) {
                byte[][] bArr = c19564b.f62835a;
                byte b11 = z10 ? bArr[i14][i16] : bArr[i16][i14];
                if (b11 == b10) {
                    i15++;
                } else {
                    if (i15 >= 5) {
                        i13 += i15 - 2;
                    }
                    i15 = 1;
                    b10 = b11;
                }
            }
            if (i15 >= 5) {
                i13 = (i15 - 2) + i13;
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: g */
    public static final void m6508g(long j10) {
        C4304r[] c4304rArr = C4302p.f14591b;
        if ((j10 & 1095216660480L) == 0) {
            C4295i.m6479a("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: h */
    public static final float m6509h(float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f10)) & 8589934591L) / ((long) 3))) + 709952852);
        float f11 = fIntBitsToFloat - ((fIntBitsToFloat - (f10 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f11 - ((f11 - (f10 / (f11 * f11))) * 0.33333334f);
    }

    /* JADX INFO: renamed from: i */
    public static void m6510i(Preference preference) {
        if (!(preference instanceof PreferenceCategory) && !(preference instanceof PreferenceScreen)) {
            if ((preference instanceof SeekBarPreference) || (preference instanceof ProfilePreference) || preference == null) {
                return;
            }
            preference.f33434g0 = R.layout.preference;
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
        int size = preferenceGroup.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            m6510i(preferenceGroup.m13253I(i10));
        }
        if (!(preference instanceof PreferenceScreen) || TextUtils.isEmpty(preference.f33435h)) {
            return;
        }
        preference.f33434g0 = R.layout.preference;
    }

    /* JADX INFO: renamed from: j */
    public static final long m6511j(double d10) {
        return m6517p(4294967296L, (float) d10);
    }

    /* JADX INFO: renamed from: k */
    public static final long m6512k(int i10) {
        return m6517p(4294967296L, i10);
    }

    /* JADX INFO: renamed from: l */
    public static final void m6513l(AbstractC18993a abstractC18993a, String str) {
        abstractC18993a.m25220q(abstractC18993a.f60892a - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public static final float m6514m(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    /* JADX INFO: renamed from: n */
    public static final int m6515n(float f10, int i10, int i11) {
        return i10 + ((int) Math.round(((double) (i11 - i10)) * ((double) f10)));
    }

    /* JADX INFO: renamed from: o */
    public static final CharSequence m6516o(int i10, CharSequence charSequence) {
        C19981l.m26525g(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                String str = i11 <= 0 ? "" : ".....";
                String str2 = i12 >= charSequence.length() ? "" : ".....";
                StringBuilder sbM2562c = C1491f.m2562c(str);
                if (i11 < 0) {
                    i11 = 0;
                }
                int length = charSequence.length();
                if (i12 > length) {
                    i12 = length;
                }
                sbM2562c.append(charSequence.subSequence(i11, i12).toString());
                sbM2562c.append(str2);
                return sbM2562c.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: p */
    public static final long m6517p(long j10, float f10) {
        long jFloatToRawIntBits = j10 | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        C4304r[] c4304rArr = C4302p.f14591b;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: q */
    public static final String m6518q(int i10, int i11, Object[] objArr, InterfaceC25604n interfaceC25604n) {
        return ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: r */
    public static final String m6519r(int i10, Object[] objArr, InterfaceC25604n interfaceC25604n) {
        return ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getString(i10, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: s */
    public static final String m6520s(InterfaceC25604n interfaceC25604n, int i10) {
        return ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getString(i10);
    }

    /* JADX INFO: renamed from: t */
    public static final void m6521t(AbstractC18993a abstractC18993a, Number number) {
        AbstractC18993a.m25205r(abstractC18993a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static final String m6522u(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m6516o(-1, str2));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f14594a) {
            case 3:
                return Integer.valueOf((int) ((InterfaceC17019M4) C17026N4.f55005b.get()).mo20991a());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20906T());
        }
    }
}
