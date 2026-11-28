package p356R;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p295O1.C4302p;
import p438V0.C6989e0;
import p438V0.C7017y;
import p808p1.C21456j0;
import p985z1.C25654L;
import p985z1.C25672c;

/* JADX INFO: renamed from: R.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4904a {
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final C21456j0 m7133a(C25672c c25672c) {
        List list = C10085x.f36819a;
        ArrayList arrayList = c25672c.f88266c;
        boolean zIsEmpty = (arrayList == null ? list : arrayList).isEmpty();
        CharSequence charSequence = c25672c.f88265b;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            C4906c c4906c = new C4906c();
            c4906c.f16482a = Parcel.obtain();
            if (arrayList != null) {
                list = arrayList;
            }
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                C25672c.d dVar = (C25672c.d) list.get(i10);
                C25654L c25654l = (C25654L) dVar.f88275a;
                c4906c.f16482a.recycle();
                c4906c.f16482a = Parcel.obtain();
                long jMo4889a = c25654l.f88198a.mo4889a();
                long j10 = C7017y.f23612i;
                if (!C7017y.m9470c(jMo4889a, j10)) {
                    c4906c.m7136a((byte) 1);
                    c4906c.f16482a.writeLong(c25654l.f88198a.mo4889a());
                }
                long j11 = C4302p.f14592c;
                int i11 = i10;
                long j12 = c25654l.f88199b;
                byte b10 = 2;
                if (!C4302p.m6498a(j12, j11)) {
                    c4906c.m7136a((byte) 2);
                    c4906c.m7138c(j12);
                }
                C0761p c0761p = c25654l.f88200c;
                if (c0761p != null) {
                    c4906c.m7136a((byte) 3);
                    c4906c.f16482a.writeInt(c0761p.f2520a);
                }
                C0759n c0759n = c25654l.f88201d;
                if (c0759n != null) {
                    c4906c.m7136a((byte) 4);
                    int i12 = c0759n.f2512a;
                    c4906c.m7136a((i12 != 0 && i12 == 1) ? (byte) 1 : (byte) 0);
                }
                C0760o c0760o = c25654l.f88202e;
                if (c0760o != null) {
                    c4906c.m7136a((byte) 5);
                    int i13 = c0760o.f2513a;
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
                    c4906c.m7136a(b10);
                }
                String str = c25654l.f88204g;
                if (str != null) {
                    c4906c.m7136a((byte) 6);
                    c4906c.f16482a.writeString(str);
                }
                long j13 = c25654l.f88205h;
                if (!C4302p.m6498a(j13, j11)) {
                    c4906c.m7136a((byte) 7);
                    c4906c.m7138c(j13);
                }
                C3069a c3069a = c25654l.f88206i;
                if (c3069a != null) {
                    c4906c.m7136a((byte) 8);
                    c4906c.m7137b(c3069a.f9968a);
                }
                C3080l c3080l = c25654l.f88207j;
                if (c3080l != null) {
                    c4906c.m7136a((byte) 9);
                    c4906c.m7137b(c3080l.f9994a);
                    c4906c.m7137b(c3080l.f9995b);
                }
                long j14 = c25654l.f88209l;
                if (!C7017y.m9470c(j14, j10)) {
                    c4906c.m7136a((byte) 10);
                    c4906c.f16482a.writeLong(j14);
                }
                C3077i c3077i = c25654l.f88210m;
                if (c3077i != null) {
                    c4906c.m7136a((byte) 11);
                    c4906c.f16482a.writeInt(c3077i.f9990a);
                }
                C6989e0 c6989e0 = c25654l.f88211n;
                if (c6989e0 != null) {
                    c4906c.m7136a((byte) 12);
                    c4906c.f16482a.writeLong(c6989e0.f23547a);
                    long j15 = c6989e0.f23548b;
                    c4906c.m7137b(Float.intBitsToFloat((int) (j15 >> 32)));
                    c4906c.m7137b(Float.intBitsToFloat((int) (j15 & 4294967295L)));
                    c4906c.m7137b(c6989e0.f23549c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(c4906c.f16482a.marshall(), 0)), dVar.f88276b, dVar.f88277c, 33);
                i10 = i11 + 1;
            }
            charSequence = spannableString;
        }
        return new C21456j0(ClipData.newPlainText("plain text", charSequence));
    }
}
