package O1;

import Re.Q;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.SeekBarPreference;
import com.apple.android.music.R;
import com.apple.android.music.settings.view.ProfilePreference;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.M4;
import com.google.android.gms.internal.measurement.N4;
import hk.AbstractC5019a;
import hk.C5038u;
import hk.C5040w;
import java.util.Arrays;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14411a;

    public /* synthetic */ q(int i10) {
        this.f14411a = i10;
    }

    public static final C5040w b(String output, Number number) {
        kotlin.jvm.internal.l.g(output, "output");
        return new C5040w("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) o(-1, output)));
    }

    public static final C5040w c(p088dk.e keyDescriptor) {
        kotlin.jvm.internal.l.g(keyDescriptor, "keyDescriptor");
        return new C5040w("Value of type '" + keyDescriptor.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final C5038u d(int i10, String message) {
        kotlin.jvm.internal.l.g(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new C5038u(message);
    }

    public static final C5038u e(String message, CharSequence input, int i10) {
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(input, "input");
        return d(i10, message + "\nJSON input: " + ((Object) o(i10, input)));
    }

    public static int f(p209jh.b bVar, boolean z10) {
        int i10 = bVar.f61247b;
        int i11 = bVar.f61248c;
        int i12 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            byte b10 = -1;
            int i15 = 0;
            for (int i16 = 0; i16 < i10; i16++) {
                byte[][] bArr = bVar.f61246a;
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

    public static final void g(long j10) {
        r[] rVarArr = p.f14408b;
        if ((j10 & 1095216660480L) == 0) {
            i.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final float h(float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f10)) & 8589934591L) / ((long) 3))) + 709952852);
        float f11 = fIntBitsToFloat - ((fIntBitsToFloat - (f10 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f11 - ((f11 - (f10 / (f11 * f11))) * 0.33333334f);
    }

    public static void i(Preference preference) {
        if (!(preference instanceof PreferenceCategory) && !(preference instanceof PreferenceScreen)) {
            if ((preference instanceof SeekBarPreference) || (preference instanceof ProfilePreference) || preference == null) {
                return;
            }
            preference.f32934g0 = R.layout.preference;
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
        int size = preferenceGroup.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            i(preferenceGroup.I(i10));
        }
        if (!(preference instanceof PreferenceScreen) || TextUtils.isEmpty(preference.f32935h)) {
            return;
        }
        preference.f32934g0 = R.layout.preference;
    }

    public static final long j(double d10) {
        return p(4294967296L, (float) d10);
    }

    public static final long k(int i10) {
        return p(4294967296L, i10);
    }

    public static final void l(AbstractC5019a abstractC5019a, String str) {
        abstractC5019a.q(abstractC5019a.f59330a - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final float m(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final int n(float f10, int i10, int i11) {
        return i10 + ((int) Math.round(((double) (i11 - i10)) * ((double) f10)));
    }

    public static final CharSequence o(int i10, CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                String str = i11 <= 0 ? "" : ".....";
                String str2 = i12 >= charSequence.length() ? "" : ".....";
                StringBuilder sbC = G3.f.c(str);
                if (i11 < 0) {
                    i11 = 0;
                }
                int length = charSequence.length();
                if (i12 > length) {
                    i12 = length;
                }
                sbC.append(charSequence.subSequence(i11, i12).toString());
                sbC.append(str2);
                return sbC.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final long p(long j10, float f10) {
        long jFloatToRawIntBits = j10 | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        r[] rVarArr = p.f14408b;
        return jFloatToRawIntBits;
    }

    public static final String q(int i10, int i11, Object[] objArr, InterfaceC6988n interfaceC6988n) {
        return ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String r(int i10, Object[] objArr, InterfaceC6988n interfaceC6988n) {
        return ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getString(i10, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String s(InterfaceC6988n interfaceC6988n, int i10) {
        return ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getString(i10);
    }

    public static final void t(AbstractC5019a abstractC5019a, Number number) {
        AbstractC5019a.r(abstractC5019a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static final String u(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) o(-1, str2));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f14411a) {
            case 3:
                return Integer.valueOf((int) ((M4) N4.f53562b.get()).a());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).T());
        }
    }
}
