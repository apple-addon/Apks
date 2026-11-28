package com.apple.android.music.library3.librarypin;

import Ei.InterfaceC1072e;
import Re.Q;
import S.C2093u;
import T4.D;
import Wi.v;
import android.text.Spanned;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.paging.o0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.Q5;
import com.google.android.gms.internal.measurement.R5;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p173i1.C5048e;
import p173i1.x;
import p215k2.t;
import p242la.C5335f0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.C7030s;
import p507z1.P;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44725a;

    public /* synthetic */ p(int i10) {
        this.f44725a = i10;
    }

    public static final void b(String text, X style, int i10, p308oi.l computeDisplayText, H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        String str;
        X x10;
        int i13;
        p308oi.l lVar;
        H0.h hVar2;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(style, "style");
        kotlin.jvm.internal.l.g(computeDisplayText, "computeDisplayText");
        C6994q c6994qI = interfaceC6988n.i(-1001612013);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(text) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(style) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.e(2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(computeDisplayText) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.C(hVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i12 & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
            str = text;
            x10 = style;
            i13 = i10;
            lVar = computeDisplayText;
            hVar2 = hVar;
            c6994q = c6994qI;
        } else {
            str = text;
            x10 = style;
            i13 = i10;
            lVar = computeDisplayText;
            hVar2 = hVar;
            c6994q = c6994qI;
            C2093u.a(null, null, H0.i.c(183373693, true, new Xb.o(str, x10, i13, lVar, hVar2), c6994qI), c6994q, 3072, 7);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final H0.h hVar3 = hVar2;
            final p308oi.l lVar2 = lVar;
            final int i14 = i13;
            final X x11 = x10;
            final String str2 = str;
            s0A0.f85921d = new p308oi.p() { // from class: Xb.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H0.h hVar4 = hVar3;
                    com.apple.android.music.library3.librarypin.p.b(str2, x11, i14, lVar2, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(v vVar, x xVar, long j10) {
        p193j1.d dVar;
        p193j1.b bVar = (p193j1.b) vVar.f25150c;
        bVar.getClass();
        boolean zE = Oc.c.e(xVar);
        p193j1.d dVar2 = bVar.f59983b;
        p193j1.d dVar3 = bVar.f59982a;
        if (zE) {
            p193j1.a[] aVarArr = dVar3.f59990d;
            C5335f0.v(aVarArr, null, 0, aVarArr.length);
            dVar3.f59991e = 0;
            p193j1.a[] aVarArr2 = dVar2.f59990d;
            C5335f0.v(aVarArr2, null, 0, aVarArr2.length);
            dVar2.f59991e = 0;
            bVar.f59984c = 0L;
        }
        boolean zG = Oc.c.g(xVar);
        long j11 = xVar.f59532b;
        if (zG) {
            dVar = dVar2;
        } else {
            List list = xVar.f59541k;
            if (list == null) {
                list = p042bi.x.f36258a;
            }
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                C5048e c5048e = (C5048e) list.get(i10);
                bVar.a(c5048e.f59479a, U0.c.f(c5048e.f59481c, j10));
                i10++;
                dVar2 = dVar2;
            }
            dVar = dVar2;
            bVar.a(j11, U0.c.f(xVar.l, j10));
        }
        if (Oc.c.g(xVar) && j11 - bVar.f59984c > 40) {
            p193j1.a[] aVarArr3 = dVar3.f59990d;
            C5335f0.v(aVarArr3, null, 0, aVarArr3.length);
            dVar3.f59991e = 0;
            p193j1.d dVar4 = dVar;
            p193j1.a[] aVarArr4 = dVar4.f59990d;
            C5335f0.v(aVarArr4, null, 0, aVarArr4.length);
            dVar4.f59991e = 0;
            bVar.f59984c = 0L;
        }
        bVar.f59984c = j11;
    }

    public static boolean d(t tVar, t tVar2) {
        if (tVar == null && tVar2 == null) {
            return true;
        }
        if (tVar == null || tVar2 == null) {
            return false;
        }
        String str = tVar.f61833d;
        String str2 = tVar2.f61833d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(tVar.f61830a), Objects.toString(tVar2.f61830a)) && Objects.equals(tVar.f61832c, tVar2.f61832c) && Boolean.valueOf(tVar.f61834e).equals(Boolean.valueOf(tVar2.f61834e)) && Boolean.valueOf(tVar.f61835f).equals(Boolean.valueOf(tVar2.f61835f));
        }
        return Objects.equals(str, str2);
    }

    public static void e(Reader reader, Writer writer) throws IOException {
        char[] cArr = new char[C.ROLE_FLAG_EASY_TO_READ];
        int i10 = reader.read(cArr);
        while (i10 >= 0) {
            writer.write(cArr, 0, i10);
            i10 = reader.read(cArr);
        }
    }

    public static final float f(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f10 += fArr[i10] * fArr2[i10];
        }
        return f10;
    }

    public static final ComponentCallbacksC2867o g(View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        ComponentCallbacksC2867o componentCallbacksC2867oF = G.F(view);
        if (componentCallbacksC2867oF != null) {
            return componentCallbacksC2867oF;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    public static int h(t tVar) {
        if (tVar == null) {
            return 0;
        }
        String str = tVar.f61833d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(tVar.f61830a, tVar.f61832c, Boolean.valueOf(tVar.f61834e), Boolean.valueOf(tVar.f61835f));
    }

    public static final K1.g i(p507z1.Q q2, int i10) {
        P p8 = q2.f86313a;
        if (p8.f86303a.f86347b.length() != 0) {
            C7030s c7030s = q2.f86314b;
            int iD = c7030s.d(i10);
            if ((i10 != 0 && iD == c7030s.d(i10 - 1)) || (i10 != p8.f86303a.f86347b.length() && iD == c7030s.d(i10 + 1))) {
                return q2.a(i10);
            }
        }
        return q2.i(i10);
    }

    public static final boolean j(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static final boolean k(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static float l(float f10, p425ui.a aVar, p258m7.i curve, boolean z10) {
        kotlin.jvm.internal.l.g(curve, "curve");
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("CurveMap.map() - Luminance value must be in range 0.0-1.0, got " + f10).toString());
        }
        if (z10) {
            f10 = f10 <= 0.5f ? f10 * 2.0f : 2.0f - (f10 * 2.0f);
        }
        float fA = curve.a(f10);
        float fFloatValue = Float.valueOf(aVar.f76975b).floatValue();
        float f11 = aVar.f76974a;
        return (fA * (fFloatValue - Float.valueOf(f11).floatValue())) + Float.valueOf(f11).floatValue();
    }

    public static final void m(float[] fArr, float[] fArr2, int i10, float[] fArr3) {
        if (i10 == 0) {
            p234l1.a.a("At least one point must be provided");
        }
        int i11 = 2 >= i10 ? i10 - 1 : 2;
        int i12 = i11 + 1;
        float[][] fArr4 = new float[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr4[i13] = new float[i10];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            fArr4[0][i14] = 1.0f;
            for (int i15 = 1; i15 < i12; i15++) {
                fArr4[i15][i14] = fArr4[i15 - 1][i14] * fArr[i14];
            }
        }
        float[][] fArr5 = new float[i12][];
        for (int i16 = 0; i16 < i12; i16++) {
            fArr5[i16] = new float[i10];
        }
        float[][] fArr6 = new float[i12][];
        for (int i17 = 0; i17 < i12; i17++) {
            fArr6[i17] = new float[i12];
        }
        int i18 = 0;
        while (i18 < i12) {
            float[] destination = fArr5[i18];
            float[] fArr7 = fArr4[i18];
            kotlin.jvm.internal.l.g(fArr7, "<this>");
            kotlin.jvm.internal.l.g(destination, "destination");
            System.arraycopy(fArr7, 0, destination, 0, i10);
            for (int i19 = 0; i19 < i18; i19++) {
                float[] fArr8 = fArr5[i19];
                float f10 = f(destination, fArr8);
                for (int i20 = 0; i20 < i10; i20++) {
                    destination[i20] = destination[i20] - (fArr8[i20] * f10);
                }
            }
            float fSqrt = (float) Math.sqrt(f(destination, destination));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f11 = 1.0f / fSqrt;
            for (int i21 = 0; i21 < i10; i21++) {
                destination[i21] = destination[i21] * f11;
            }
            float[] fArr9 = fArr6[i18];
            int i22 = 0;
            while (i22 < i12) {
                fArr9[i22] = i22 < i18 ? 0.0f : f(destination, fArr4[i22]);
                i22++;
            }
            i18++;
        }
        for (int i23 = i11; -1 < i23; i23--) {
            float f12 = f(fArr5[i23], fArr2);
            float[] fArr10 = fArr6[i23];
            int i24 = i23 + 1;
            if (i24 <= i11) {
                int i25 = i11;
                while (true) {
                    f12 -= fArr10[i25] * fArr3[i25];
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = f12 / fArr10[i23];
        }
    }

    public static final String n(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        e(reader, stringWriter);
        String string = stringWriter.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public static final boolean o(o0 o0Var, o0 o0Var2, D loadType) {
        kotlin.jvm.internal.l.g(o0Var, "<this>");
        kotlin.jvm.internal.l.g(loadType, "loadType");
        if (o0Var2 == null) {
            return true;
        }
        if ((o0Var2 instanceof o0.b) && (o0Var instanceof o0.a)) {
            return true;
        }
        if ((o0Var instanceof o0.b) && (o0Var2 instanceof o0.a)) {
            return false;
        }
        return (o0Var.f32833c == o0Var2.f32833c && o0Var.f32834d == o0Var2.f32834d && o0Var2.a(loadType) <= o0Var.a(loadType)) ? false : true;
    }

    public static final String p(InterfaceC1072e classDescriptor, String jvmDescriptor) {
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        kotlin.jvm.internal.l.g(jvmDescriptor, "jvmDescriptor");
        String str = Di.c.f2901a;
        p087dj.b bVarF = Di.c.f(p232kj.d.g(classDescriptor).f56897a);
        String internalName = bVarF != null ? p249lj.b.e(bVarF) : Bd.c.h(classDescriptor, Wi.C.f25069a);
        kotlin.jvm.internal.l.g(internalName, "internalName");
        return internalName + '.' + jvmDescriptor;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f44725a) {
            case 2:
                return Boolean.valueOf(((Q5) R5.f53591b.get()).a());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).i());
        }
    }
}
