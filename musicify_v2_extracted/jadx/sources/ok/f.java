package ok;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.D;
import jk.v;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.e f67434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f67435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nk.c f67437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f67438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f67439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f67440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f67441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f67442i;

    public f(nk.e call, ArrayList arrayList, int i10, nk.c cVar, A request, int i11, int i12, int i13) {
        l.g(call, "call");
        l.g(request, "request");
        this.f67434a = call;
        this.f67435b = arrayList;
        this.f67436c = i10;
        this.f67437d = cVar;
        this.f67438e = request;
        this.f67439f = i11;
        this.f67440g = i12;
        this.f67441h = i13;
    }

    public static f e(f fVar, int i10, nk.c cVar, A a10, int i11, int i12, int i13, int i14) {
        if ((i14 & 1) != 0) {
            i10 = fVar.f67436c;
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            cVar = fVar.f67437d;
        }
        nk.c cVar2 = cVar;
        if ((i14 & 4) != 0) {
            a10 = fVar.f67438e;
        }
        A request = a10;
        if ((i14 & 8) != 0) {
            i11 = fVar.f67439f;
        }
        int i16 = i11;
        if ((i14 & 16) != 0) {
            i12 = fVar.f67440g;
        }
        int i17 = i12;
        int i18 = (i14 & 32) != 0 ? fVar.f67441h : i13;
        fVar.getClass();
        l.g(request, "request");
        return new f(fVar.f67434a, fVar.f67435b, i15, cVar2, request, i16, i17, i18);
    }

    @Override // jk.v.a
    public final f a(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        l.g(unit, "unit");
        if (this.f67437d == null) {
            return e(this, 0, null, null, 0, kk.b.b("readTimeout", i10, unit), 0, 47);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // jk.v.a
    public final D b(A request) throws IOException {
        l.g(request, "request");
        ArrayList arrayList = this.f67435b;
        int size = arrayList.size();
        int i10 = this.f67436c;
        if (i10 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f67442i++;
        nk.c cVar = this.f67437d;
        if (cVar != null) {
            if (!cVar.f66159c.b(request.f61278a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must retain the same host and port").toString());
            }
            if (this.f67442i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i11 = i10 + 1;
        f fVarE = e(this, i11, null, request, 0, 0, 0, 58);
        v vVar = (v) arrayList.get(i10);
        D dA = vVar.a(fVarE);
        if (dA == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (cVar != null && i11 < arrayList.size() && fVarE.f67442i != 1) {
            throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
        }
        if (dA.f61299g != null) {
            return dA;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }

    @Override // jk.v.a
    public final f c(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        l.g(unit, "unit");
        if (this.f67437d == null) {
            return e(this, 0, null, null, 0, 0, kk.b.b("writeTimeout", i10, unit), 31);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // jk.v.a
    public final f d(int i10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        l.g(unit, "unit");
        if (this.f67437d == null) {
            return e(this, 0, null, null, kk.b.b("connectTimeout", i10, unit), 0, 0, 55);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }
}
