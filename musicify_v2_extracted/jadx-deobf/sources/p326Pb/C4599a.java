package p326Pb;

import com.apple.android.music.storeapi.model.Bag;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import lb.C20308c;
import p067D1.C0767v;
import p149Gj.C1725p;
import p170I.C2078T;
import p292Nj.C4054H;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p306Oc.C4446c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: Pb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4599a {

    /* JADX INFO: renamed from: a */
    public C20307b.a f15549a;

    /* JADX INFO: renamed from: b */
    public InterfaceC24286a<Bag> f15550b;

    /* JADX INFO: renamed from: c */
    public InterfaceC24286a<Throwable> f15551c;

    /* JADX INFO: renamed from: a */
    public final void m6898a(Throwable throwable) {
        InterfaceC24286a<Throwable> interfaceC24286a = this.f15551c;
        if (interfaceC24286a != null) {
            interfaceC24286a.accept(throwable);
            return;
        }
        C4446c.m6770h().m26776a();
        C19981l.m26525g(throwable, "throwable");
        try {
            FirebaseCrashlytics.getInstance().recordException(throwable);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6899b() {
        try {
            C20307b c20307bM1394e = C0767v.m1394e();
            C20307b.a cacheOptions = this.f15549a;
            C19981l.m26525g(cacheOptions, "cacheOptions");
            C7858c c7858c = C4087Y.f13770a;
            C4068O c4068oM6219a = C4101g.m6219a(C4054H.m6142a(ExecutorC7857b.f26834b), C1725p.m2943c(), null, new C20308c(c20307bM1394e, cacheOptions, null), 2);
            c4068oM6219a.mo6136z();
            c4068oM6219a.isActive();
            c4068oM6219a.mo6133e0();
            c4068oM6219a.mo6129G(new C2078T(this, 1, c4068oM6219a));
        } catch (Exception e10) {
            m6898a(e10);
        }
    }
}
