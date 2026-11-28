package p163Hd;

import android.content.Context;
import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import p101Ed.C1061c;
import p122Fd.C1414a;
import p196J4.C2594L;
import p196J4.C2802w1;
import p266Md.InterfaceC3704e;
import p286Nd.C3982l;
import p286Nd.C3985o;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Hd.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class C1962y {

    /* JADX INFO: renamed from: e */
    public static volatile C1951n f6355e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC4786a f6356a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4786a f6357b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3704e f6358c;

    /* JADX INFO: renamed from: d */
    public final C3982l f6359d;

    @Inject
    public C1962y(InterfaceC4786a interfaceC4786a, InterfaceC4786a interfaceC4786a2, InterfaceC3704e interfaceC3704e, C3982l c3982l, final C3985o c3985o) {
        this.f6356a = interfaceC4786a;
        this.f6357b = interfaceC4786a2;
        this.f6358c = interfaceC3704e;
        this.f6359d = c3982l;
        c3985o.getClass();
        c3985o.f13595a.execute(new Runnable() { // from class: Nd.n
            @Override // java.lang.Runnable
            public final void run() {
                C3985o c3985o2 = c3985o;
                c3985o2.getClass();
                c3985o2.f13598d.mo6819b(new C2594L(c3985o2));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C1962y m3269a() {
        C1951n c1951n = f6355e;
        if (c1951n != null) {
            return c1951n.f6339f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: b */
    public static void m3270b(Context context) {
        if (f6355e == null) {
            synchronized (C1962y.class) {
                try {
                    if (f6355e == null) {
                        C1950m c1950m = new C1950m();
                        context.getClass();
                        c1950m.f6333a = context;
                        f6355e = c1950m.m3259a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C1959v m3271c(C1414a c1414a) {
        byte[] bytes;
        Set setUnmodifiableSet = c1414a != null ? Collections.unmodifiableSet(C1414a.f4394d) : Collections.singleton(new C1061c("proto"));
        C1949l.a aVarM3265a = AbstractC1958u.m3265a();
        c1414a.getClass();
        aVarM3265a.f6330a = "cct";
        String str = c1414a.f4397a;
        String str2 = c1414a.f4398b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = C2802w1.m4655d("1$", str, "\\", str2).getBytes(Charset.forName(C16311C.UTF8_NAME));
        }
        aVarM3265a.f6331b = bytes;
        return new C1959v(setUnmodifiableSet, aVarM3265a.m3257a(), this);
    }
}
