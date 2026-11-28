package p158h6;

import Gj.A;
import android.graphics.Bitmap;
import java.io.EOFException;
import java.io.IOException;
import jk.D;
import jk.t;
import p020ai.l;
import p020ai.m;
import p276n6.g;
import wk.B;
import wk.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f59059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f59060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f59062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f59064f;

    public c(C c10) throws EOFException {
        m mVar = m.NONE;
        this.f59059a = l.a(mVar, new a(this));
        this.f59060b = l.a(mVar, new b(this));
        this.f59061c = Long.parseLong(c10.o(Long.MAX_VALUE));
        this.f59062d = Long.parseLong(c10.o(Long.MAX_VALUE));
        this.f59063e = Integer.parseInt(c10.o(Long.MAX_VALUE)) > 0;
        int i10 = Integer.parseInt(c10.o(Long.MAX_VALUE));
        t.a aVar = new t.a();
        for (int i11 = 0; i11 < i10; i11++) {
            String strO = c10.o(Long.MAX_VALUE);
            Bitmap.Config[] configArr = g.f65741a;
            int iN = A.N(strO, ':', 0, 6);
            if (iN == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(strO).toString());
            }
            String strSubstring = strO.substring(0, iN);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            String string = A.k0(strSubstring).toString();
            String strSubstring2 = strO.substring(iN + 1);
            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
            aVar.d(string, strSubstring2);
        }
        this.f59064f = aVar.e();
    }

    public final void a(B b10) throws IOException {
        b10.Z(this.f59061c);
        b10.k0(10);
        b10.Z(this.f59062d);
        b10.k0(10);
        b10.Z(this.f59063e ? 1L : 0L);
        b10.k0(10);
        t tVar = this.f59064f;
        b10.Z(tVar.size());
        b10.k0(10);
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            b10.P(tVar.e(i10));
            b10.P(": ");
            b10.P(tVar.q(i10));
            b10.k0(10);
        }
    }

    public c(D d10) {
        m mVar = m.NONE;
        this.f59059a = l.a(mVar, new a(this));
        this.f59060b = l.a(mVar, new b(this));
        this.f59061c = d10.l;
        this.f59062d = d10.f61303x;
        this.f59063e = d10.f61297e != null;
        this.f59064f = d10.f61298f;
    }
}
