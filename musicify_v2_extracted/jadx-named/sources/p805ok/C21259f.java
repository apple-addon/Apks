package p805ok;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.InterfaceC19601v;
import p739kk.C19958b;
import p783nk.C20911c;
import p783nk.C20913e;

/* JADX INFO: renamed from: ok.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21259f implements InterfaceC19601v.a {

    /* JADX INFO: renamed from: a */
    public final C20913e f69112a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f69113b;

    /* JADX INFO: renamed from: c */
    public final int f69114c;

    /* JADX INFO: renamed from: d */
    public final C20911c f69115d;

    /* JADX INFO: renamed from: e */
    public final C19572A f69116e;

    /* JADX INFO: renamed from: f */
    public final int f69117f;

    /* JADX INFO: renamed from: g */
    public final int f69118g;

    /* JADX INFO: renamed from: h */
    public final int f69119h;

    /* JADX INFO: renamed from: i */
    public int f69120i;

    public C21259f(C20913e call, ArrayList arrayList, int i10, C20911c c20911c, C19572A request, int i11, int i12, int i13) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(request, "request");
        this.f69112a = call;
        this.f69113b = arrayList;
        this.f69114c = i10;
        this.f69115d = c20911c;
        this.f69116e = request;
        this.f69117f = i11;
        this.f69118g = i12;
        this.f69119h = i13;
    }

    /* JADX INFO: renamed from: e */
    public static C21259f m28036e(C21259f c21259f, int i10, C20911c c20911c, C19572A c19572a, int i11, int i12, int i13, int i14) {
        if ((i14 & 1) != 0) {
            i10 = c21259f.f69114c;
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            c20911c = c21259f.f69115d;
        }
        C20911c c20911c2 = c20911c;
        if ((i14 & 4) != 0) {
            c19572a = c21259f.f69116e;
        }
        C19572A request = c19572a;
        if ((i14 & 8) != 0) {
            i11 = c21259f.f69117f;
        }
        int i16 = i11;
        if ((i14 & 16) != 0) {
            i12 = c21259f.f69118g;
        }
        int i17 = i12;
        int i18 = (i14 & 32) != 0 ? c21259f.f69119h : i13;
        c21259f.getClass();
        C19981l.m26525g(request, "request");
        return new C21259f(c21259f.f69112a, c21259f.f69113b, i15, c20911c2, request, i16, i17, i18);
    }

    @Override // p721jk.InterfaceC19601v.a
    /* JADX INFO: renamed from: a */
    public final C21259f mo26057a(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(unit, "unit");
        if (this.f69115d == null) {
            return m28036e(this, 0, null, null, 0, C19958b.m26460b("readTimeout", i10, unit), 0, 47);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // p721jk.InterfaceC19601v.a
    /* JADX INFO: renamed from: b */
    public final C19575D mo26058b(C19572A request) throws IOException {
        C19981l.m26525g(request, "request");
        ArrayList arrayList = this.f69113b;
        int size = arrayList.size();
        int i10 = this.f69114c;
        if (i10 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f69120i++;
        C20911c c20911c = this.f69115d;
        if (c20911c != null) {
            if (!c20911c.f67820c.m27474b(request.f62867a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must retain the same host and port").toString());
            }
            if (this.f69120i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i11 = i10 + 1;
        C21259f c21259fM28036e = m28036e(this, i11, null, request, 0, 0, 0, 58);
        InterfaceC19601v interfaceC19601v = (InterfaceC19601v) arrayList.get(i10);
        C19575D c19575dMo26056a = interfaceC19601v.mo26056a(c21259fM28036e);
        if (c19575dMo26056a == null) {
            throw new NullPointerException("interceptor " + interfaceC19601v + " returned null");
        }
        if (c20911c != null && i11 < arrayList.size() && c21259fM28036e.f69120i != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC19601v + " must call proceed() exactly once").toString());
        }
        if (c19575dMo26056a.f62888g != null) {
            return c19575dMo26056a;
        }
        throw new IllegalStateException(("interceptor " + interfaceC19601v + " returned a response with no body").toString());
    }

    @Override // p721jk.InterfaceC19601v.a
    /* JADX INFO: renamed from: c */
    public final C21259f mo26059c(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(unit, "unit");
        if (this.f69115d == null) {
            return m28036e(this, 0, null, null, 0, 0, C19958b.m26460b("writeTimeout", i10, unit), 31);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // p721jk.InterfaceC19601v.a
    /* JADX INFO: renamed from: d */
    public final C21259f mo26060d(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(unit, "unit");
        if (this.f69115d == null) {
            return m28036e(this, 0, null, null, C19958b.m26460b("connectTimeout", i10, unit), 0, 0, 55);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }
}
