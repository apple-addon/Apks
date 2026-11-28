package Hd;

import J4.C1480w1;
import J4.L;
import android.content.Context;
import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile n f6301e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.a f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f6303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Md.e f6304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nd.l f6305d;

    @Inject
    public y(Qd.a aVar, Qd.a aVar2, Md.e eVar, Nd.l lVar, final Nd.o oVar) {
        this.f6302a = aVar;
        this.f6303b = aVar2;
        this.f6304c = eVar;
        this.f6305d = lVar;
        oVar.getClass();
        oVar.f13425a.execute(new Runnable() { // from class: Nd.n
            @Override // java.lang.Runnable
            public final void run() {
                o oVar2 = oVar;
                oVar2.getClass();
                oVar2.f13428d.b(new L(oVar2));
            }
        });
    }

    public static y a() {
        n nVar = f6301e;
        if (nVar != null) {
            return nVar.f6285f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f6301e == null) {
            synchronized (y.class) {
                try {
                    if (f6301e == null) {
                        m mVar = new m();
                        context.getClass();
                        mVar.f6279a = context;
                        f6301e = mVar.a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final v c(Fd.a aVar) {
        byte[] bytes;
        Set setUnmodifiableSet = aVar != null ? Collections.unmodifiableSet(Fd.a.f4374d) : Collections.singleton(new Ed.c("proto"));
        l.a aVarA = u.a();
        aVar.getClass();
        aVarA.f6276a = "cct";
        String str = aVar.f4377a;
        String str2 = aVar.f4378b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = C1480w1.d("1$", str, "\\", str2).getBytes(Charset.forName(C.UTF8_NAME));
        }
        aVarA.f6277b = bytes;
        return new v(setUnmodifiableSet, aVarA.a(), this);
    }
}
