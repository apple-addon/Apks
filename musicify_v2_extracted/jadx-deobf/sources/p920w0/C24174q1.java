package p920w0;

import kotlin.jvm.internal.C19981l;
import p089E1.C0964Y;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0965Z;
import p133G3.C1491f;
import p149Gj.C1708A;
import p902ui.C23535f;
import p902ui.C23539j;
import p941x0.C24792T;
import p985z1.C25672c;

/* JADX INFO: renamed from: w0.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24174q1 implements InterfaceC0965Z {

    /* JADX INFO: renamed from: a */
    public final C24792T f81452a;

    /* JADX INFO: renamed from: b */
    public final int f81453b;

    /* JADX INFO: renamed from: c */
    public final int f81454c;

    /* JADX INFO: renamed from: d */
    public final int f81455d;

    /* JADX INFO: renamed from: e */
    public final a f81456e;

    /* JADX INFO: renamed from: w0.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0942B {
        public a() {
        }

        @Override // p089E1.InterfaceC0942B
        /* JADX INFO: renamed from: a */
        public final int mo1644a(int i10) {
            C24174q1 c24174q1 = C24174q1.this;
            if (i10 <= c24174q1.f81453b - 1) {
                return i10;
            }
            if (i10 <= c24174q1.f81454c - 1) {
                return i10 - 1;
            }
            int i11 = c24174q1.f81455d;
            return i10 <= i11 + 1 ? i10 - 2 : i11;
        }

        @Override // p089E1.InterfaceC0942B
        /* JADX INFO: renamed from: b */
        public final int mo1645b(int i10) {
            C24174q1 c24174q1 = C24174q1.this;
            if (i10 < c24174q1.f81453b) {
                return i10;
            }
            if (i10 < c24174q1.f81454c) {
                return i10 + 1;
            }
            int i11 = c24174q1.f81455d;
            return i10 <= i11 ? i10 + 2 : i11 + 2;
        }
    }

    public C24174q1(C24792T c24792t) {
        this.f81452a = c24792t;
        String str = c24792t.f84405a;
        char c10 = c24792t.f84406b;
        this.f81453b = C1708A.m2857N(str, c10, 0, 6);
        this.f81454c = C1708A.m2861R(str, c10, 0, 6);
        this.f81455d = c24792t.f84407c.length();
        this.f81456e = new a();
    }

    @Override // p089E1.InterfaceC0965Z
    /* JADX INFO: renamed from: a */
    public final C0964Y mo12a(C25672c c25672c) {
        int length = c25672c.f88265b.length();
        int i10 = 0;
        String strSubstring = c25672c.f88265b;
        int i11 = this.f81455d;
        if (length > i11) {
            C23535f range = C23539j.m29866n(0, i11);
            C19981l.m26525g(strSubstring, "<this>");
            C19981l.m26525g(range, "range");
            strSubstring = strSubstring.substring(range.f78732a, range.f78733b + 1);
            C19981l.m26524f(strSubstring, "substring(...)");
        }
        String string = "";
        int i12 = 0;
        while (i10 < strSubstring.length()) {
            int i13 = i12 + 1;
            string = string + strSubstring.charAt(i10);
            if (i13 == this.f81453b || i12 + 2 == this.f81454c) {
                StringBuilder sbM2562c = C1491f.m2562c(string);
                sbM2562c.append(this.f81452a.f84406b);
                string = sbM2562c.toString();
            }
            i10++;
            i12 = i13;
        }
        return new C0964Y(new C25672c(string), this.f81456e);
    }
}
