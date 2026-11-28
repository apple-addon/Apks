package p359R2;

import android.graphics.Typeface;
import android.util.SparseArray;
import p380S2.C5724a;
import p380S2.C5725b;
import p649g1.C18623c;

/* JADX INFO: renamed from: R2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4952l {

    /* JADX INFO: renamed from: a */
    public final C5725b f16664a;

    /* JADX INFO: renamed from: b */
    public final char[] f16665b;

    /* JADX INFO: renamed from: c */
    public final a f16666c = new a(1024);

    /* JADX INFO: renamed from: d */
    public final Typeface f16667d;

    /* JADX INFO: renamed from: R2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final SparseArray<a> f16668a;

        /* JADX INFO: renamed from: b */
        public C4954n f16669b;

        public a() {
            this(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7189a(C4954n c4954n, int i10, int i11) {
            int iM7195a = c4954n.m7195a(i10);
            SparseArray<a> sparseArray = this.f16668a;
            a aVar = sparseArray == null ? null : sparseArray.get(iM7195a);
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(c4954n.m7195a(i10), aVar);
            }
            if (i11 > i10) {
                aVar.m7189a(c4954n, i10 + 1, i11);
            } else {
                aVar.f16669b = c4954n;
            }
        }

        public a(int i10) {
            this.f16668a = new SparseArray<>(i10);
        }
    }

    public C4952l(Typeface typeface, C5725b c5725b) {
        int i10;
        int i11;
        int i12;
        int i13;
        this.f16667d = typeface;
        this.f16664a = c5725b;
        int iM8292a = c5725b.m8292a(6);
        if (iM8292a != 0) {
            int i14 = iM8292a + c5725b.f19343a;
            i10 = c5725b.f19344b.getInt(c5725b.f19344b.getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        this.f16665b = new char[i10 * 2];
        int iM8292a2 = c5725b.m8292a(6);
        if (iM8292a2 != 0) {
            int i15 = iM8292a2 + c5725b.f19343a;
            i11 = c5725b.f19344b.getInt(c5725b.f19344b.getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            C4954n c4954n = new C4954n(this, i16);
            C5724a c5724aM7196b = c4954n.m7196b();
            int iM8292a3 = c5724aM7196b.m8292a(4);
            Character.toChars(iM8292a3 != 0 ? c5724aM7196b.f19344b.getInt(iM8292a3 + c5724aM7196b.f19343a) : 0, this.f16665b, i16 * 2);
            C5724a c5724aM7196b2 = c4954n.m7196b();
            int iM8292a4 = c5724aM7196b2.m8292a(16);
            if (iM8292a4 != 0) {
                int i17 = iM8292a4 + c5724aM7196b2.f19343a;
                i12 = c5724aM7196b2.f19344b.getInt(c5724aM7196b2.f19344b.getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            C18623c.m24749d("invalid metadata codepoint length", i12 > 0);
            C5724a c5724aM7196b3 = c4954n.m7196b();
            int iM8292a5 = c5724aM7196b3.m8292a(16);
            if (iM8292a5 != 0) {
                int i18 = iM8292a5 + c5724aM7196b3.f19343a;
                i13 = c5724aM7196b3.f19344b.getInt(c5724aM7196b3.f19344b.getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            this.f16666c.m7189a(c4954n, 0, i13 - 1);
        }
    }
}
