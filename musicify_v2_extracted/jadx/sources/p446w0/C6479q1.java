package p446w0;

import E1.B;
import E1.Y;
import E1.Z;
import Gj.A;
import kotlin.jvm.internal.l;
import p425ui.f;
import p425ui.j;
import p466x0.T;
import p507z1.C7015c;

/* JADX INFO: renamed from: w0.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6479q1 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f79640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f79641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f79644e;

    /* JADX INFO: renamed from: w0.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements B {
        public a() {
        }

        @Override // E1.B
        public final int a(int i10) {
            C6479q1 c6479q1 = C6479q1.this;
            if (i10 <= c6479q1.f79641b - 1) {
                return i10;
            }
            if (i10 <= c6479q1.f79642c - 1) {
                return i10 - 1;
            }
            int i11 = c6479q1.f79643d;
            return i10 <= i11 + 1 ? i10 - 2 : i11;
        }

        @Override // E1.B
        public final int b(int i10) {
            C6479q1 c6479q1 = C6479q1.this;
            if (i10 < c6479q1.f79641b) {
                return i10;
            }
            if (i10 < c6479q1.f79642c) {
                return i10 + 1;
            }
            int i11 = c6479q1.f79643d;
            return i10 <= i11 ? i10 + 2 : i11 + 2;
        }
    }

    public C6479q1(T t9) {
        this.f79640a = t9;
        String str = t9.f82560a;
        char c10 = t9.f82561b;
        this.f79641b = A.N(str, c10, 0, 6);
        this.f79642c = A.R(str, c10, 0, 6);
        this.f79643d = t9.f82562c.length();
        this.f79644e = new a();
    }

    @Override // E1.Z
    public final Y a(C7015c c7015c) {
        int length = c7015c.f86347b.length();
        int i10 = 0;
        String strSubstring = c7015c.f86347b;
        int i11 = this.f79643d;
        if (length > i11) {
            f range = j.n(0, i11);
            l.g(strSubstring, "<this>");
            l.g(range, "range");
            strSubstring = strSubstring.substring(range.f76976a, range.f76977b + 1);
            l.f(strSubstring, "substring(...)");
        }
        String string = "";
        int i12 = 0;
        while (i10 < strSubstring.length()) {
            int i13 = i12 + 1;
            string = string + strSubstring.charAt(i10);
            if (i13 == this.f79641b || i12 + 2 == this.f79642c) {
                StringBuilder sbC = G3.f.c(string);
                sbC.append(this.f79640a.f82561b);
                string = sbC.toString();
            }
            i10++;
            i12 = i13;
        }
        return new Y(new C7015c(string), this.f79644e);
    }
}
