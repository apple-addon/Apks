package J4;

import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8364a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8367d;

    public /* synthetic */ Z1(C1377b2 c1377b2, C1452q2.e eVar, String str) {
        this.f8366c = c1377b2;
        this.f8367d = eVar;
        this.f8365b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8364a) {
            case 0:
                ((C1377b2) this.f8366c).I((C1452q2.e) this.f8367d, this.f8365b);
                return;
            default:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.f8366c;
                String str = this.f8365b;
                try {
                    RemoteUtils.f(iOnDoneCallback, str, ((RemoteUtils.a) this.f8367d).a());
                    return;
                } catch (A.f e10) {
                    RemoteUtils.e(iOnDoneCallback, e10, str);
                    return;
                } catch (RuntimeException e11) {
                    RemoteUtils.e(iOnDoneCallback, e11, str);
                    throw new RuntimeException(e11);
                }
        }
    }

    public /* synthetic */ Z1(IOnDoneCallback iOnDoneCallback, String str, RemoteUtils.a aVar) {
        this.f8366c = iOnDoneCallback;
        this.f8365b = str;
        this.f8367d = aVar;
    }
}
