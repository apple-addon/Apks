package R;

import D1.n;
import D1.o;
import K1.i;
import K1.l;
import O1.p;
import V0.C2558y;
import V0.e0;
import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import p042bi.x;
import p312p1.C5665j0;
import p507z1.C7015c;
import p507z1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C5665j0 a(C7015c c7015c) {
        List list = x.f36258a;
        ArrayList arrayList = c7015c.f86348c;
        boolean zIsEmpty = (arrayList == null ? list : arrayList).isEmpty();
        CharSequence charSequence = c7015c.f86347b;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            c cVar = new c();
            cVar.f16282a = Parcel.obtain();
            if (arrayList != null) {
                list = arrayList;
            }
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                C7015c.d dVar = (C7015c.d) list.get(i10);
                L l = (L) dVar.f86357a;
                cVar.f16282a.recycle();
                cVar.f16282a = Parcel.obtain();
                long jA = l.f86281a.a();
                long j10 = C2558y.f23311i;
                if (!C2558y.c(jA, j10)) {
                    cVar.a((byte) 1);
                    cVar.f16282a.writeLong(l.f86281a.a());
                }
                long j11 = p.f14409c;
                int i11 = i10;
                long j12 = l.f86282b;
                byte b10 = 2;
                if (!p.a(j12, j11)) {
                    cVar.a((byte) 2);
                    cVar.c(j12);
                }
                D1.p pVar = l.f86283c;
                if (pVar != null) {
                    cVar.a((byte) 3);
                    cVar.f16282a.writeInt(pVar.f2521a);
                }
                n nVar = l.f86284d;
                if (nVar != null) {
                    cVar.a((byte) 4);
                    int i12 = nVar.f2513a;
                    cVar.a((i12 != 0 && i12 == 1) ? (byte) 1 : (byte) 0);
                }
                o oVar = l.f86285e;
                if (oVar != null) {
                    cVar.a((byte) 5);
                    int i13 = oVar.f2514a;
                    if (i13 == 0) {
                        b10 = 0;
                    } else if (i13 == 65535) {
                        b10 = 1;
                    } else if (i13 != 1) {
                        if (i13 == 2) {
                            b10 = 3;
                        } else {
                            b10 = 0;
                        }
                    }
                    cVar.a(b10);
                }
                String str = l.f86287g;
                if (str != null) {
                    cVar.a((byte) 6);
                    cVar.f16282a.writeString(str);
                }
                long j13 = l.f86288h;
                if (!p.a(j13, j11)) {
                    cVar.a((byte) 7);
                    cVar.c(j13);
                }
                K1.a aVar = l.f86289i;
                if (aVar != null) {
                    cVar.a((byte) 8);
                    cVar.b(aVar.f9856a);
                }
                l lVar = l.f86290j;
                if (lVar != null) {
                    cVar.a((byte) 9);
                    cVar.b(lVar.f9882a);
                    cVar.b(lVar.f9883b);
                }
                long j14 = l.l;
                if (!C2558y.c(j14, j10)) {
                    cVar.a((byte) 10);
                    cVar.f16282a.writeLong(j14);
                }
                i iVar = l.f86292m;
                if (iVar != null) {
                    cVar.a((byte) 11);
                    cVar.f16282a.writeInt(iVar.f9878a);
                }
                e0 e0Var = l.f86293n;
                if (e0Var != null) {
                    cVar.a((byte) 12);
                    cVar.f16282a.writeLong(e0Var.f23246a);
                    long j15 = e0Var.f23247b;
                    cVar.b(Float.intBitsToFloat((int) (j15 >> 32)));
                    cVar.b(Float.intBitsToFloat((int) (j15 & 4294967295L)));
                    cVar.b(e0Var.f23248c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(cVar.f16282a.marshall(), 0)), dVar.f86358b, dVar.f86359c, 33);
                i10 = i11 + 1;
            }
            charSequence = spannableString;
        }
        return new C5665j0(ClipData.newPlainText("plain text", charSequence));
    }
}
