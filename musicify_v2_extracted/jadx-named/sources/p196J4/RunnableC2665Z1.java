package p196J4;

import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import p000A.C0005f;

/* JADX INFO: renamed from: J4.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2665Z1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8457a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f8458b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8459c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8460d;

    public /* synthetic */ RunnableC2665Z1(C2677b2 c2677b2, C2767q2.e eVar, String str) {
        this.f8459c = c2677b2;
        this.f8460d = eVar;
        this.f8458b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8457a) {
            case 0:
                ((C2677b2) this.f8459c).m4319I((C2767q2.e) this.f8460d, this.f8458b);
                return;
            default:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.f8459c;
                String str = this.f8458b;
                try {
                    RemoteUtils.m11431f(iOnDoneCallback, str, ((RemoteUtils.InterfaceC8797a) this.f8460d).mo3986a());
                    return;
                } catch (C0005f e10) {
                    RemoteUtils.m11430e(iOnDoneCallback, e10, str);
                    return;
                } catch (RuntimeException e11) {
                    RemoteUtils.m11430e(iOnDoneCallback, e11, str);
                    throw new RuntimeException(e11);
                }
        }
    }

    public /* synthetic */ RunnableC2665Z1(IOnDoneCallback iOnDoneCallback, String str, RemoteUtils.InterfaceC8797a interfaceC8797a) {
        this.f8459c = iOnDoneCallback;
        this.f8458b = str;
        this.f8460d = interfaceC8797a;
    }
}
