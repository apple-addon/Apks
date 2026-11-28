package p667h6;

import ai.C8535l;
import ai.EnumC8536m;
import android.graphics.Bitmap;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p721jk.C19575D;
import p721jk.C19599t;
import p775n6.C20758g;
import p939wk.C24727B;
import p939wk.C24728C;

/* JADX INFO: renamed from: h6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18877c {

    /* JADX INFO: renamed from: a */
    public final Object f60619a;

    /* JADX INFO: renamed from: b */
    public final Object f60620b;

    /* JADX INFO: renamed from: c */
    public final long f60621c;

    /* JADX INFO: renamed from: d */
    public final long f60622d;

    /* JADX INFO: renamed from: e */
    public final boolean f60623e;

    /* JADX INFO: renamed from: f */
    public final C19599t f60624f;

    public C18877c(C24728C c24728c) throws EOFException {
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        this.f60619a = C8535l.m11030a(enumC8536m, new C18875a(this));
        this.f60620b = C8535l.m11030a(enumC8536m, new C18876b(this));
        this.f60621c = Long.parseLong(c24728c.m30743o(Long.MAX_VALUE));
        this.f60622d = Long.parseLong(c24728c.m30743o(Long.MAX_VALUE));
        this.f60623e = Integer.parseInt(c24728c.m30743o(Long.MAX_VALUE)) > 0;
        int i10 = Integer.parseInt(c24728c.m30743o(Long.MAX_VALUE));
        C19599t.a aVar = new C19599t.a();
        for (int i11 = 0; i11 < i10; i11++) {
            String strM30743o = c24728c.m30743o(Long.MAX_VALUE);
            Bitmap.Config[] configArr = C20758g.f67397a;
            int iM2857N = C1708A.m2857N(strM30743o, ':', 0, 6);
            if (iM2857N == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(strM30743o).toString());
            }
            String strSubstring = strM30743o.substring(0, iM2857N);
            C19981l.m26524f(strSubstring, "substring(...)");
            String string = C1708A.m2880k0(strSubstring).toString();
            String strSubstring2 = strM30743o.substring(iM2857N + 1);
            C19981l.m26524f(strSubstring2, "substring(...)");
            aVar.m26031d(string, strSubstring2);
        }
        this.f60624f = aVar.m26032e();
    }

    /* JADX INFO: renamed from: a */
    public final void m25107a(C24727B c24727b) throws IOException {
        c24727b.mo30723Z(this.f60621c);
        c24727b.mo30727k0(10);
        c24727b.mo30723Z(this.f60622d);
        c24727b.mo30727k0(10);
        c24727b.mo30723Z(this.f60623e ? 1L : 0L);
        c24727b.mo30727k0(10);
        C19599t c19599t = this.f60624f;
        c24727b.mo30723Z(c19599t.size());
        c24727b.mo30727k0(10);
        int size = c19599t.size();
        for (int i10 = 0; i10 < size; i10++) {
            c24727b.mo30720P(c19599t.m26023e(i10));
            c24727b.mo30720P(": ");
            c24727b.mo30720P(c19599t.m26026q(i10));
            c24727b.mo30727k0(10);
        }
    }

    public C18877c(C19575D c19575d) {
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        this.f60619a = C8535l.m11030a(enumC8536m, new C18875a(this));
        this.f60620b = C8535l.m11030a(enumC8536m, new C18876b(this));
        this.f60621c = c19575d.f62892l;
        this.f60622d = c19575d.f62893x;
        this.f60623e = c19575d.f62886e != null;
        this.f60624f = c19575d.f62887f;
    }
}
