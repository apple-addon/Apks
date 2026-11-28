package I;

import Nj.C1699g;
import U5.C2444s;
import U5.C2446u;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.listennow.ListenNowRoomViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.utils.C4184y;
import kotlin.Unit;

/* JADX INFO: renamed from: I.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1275y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6941c;

    public /* synthetic */ C1275y0(Object obj, int i10, Object obj2) {
        this.f6939a = i10;
        this.f6940b = obj;
        this.f6941c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6939a) {
            case 0:
                C1699g.c((Nj.G) this.f6940b, null, Nj.I.UNDISPATCHED, new C0.e((C0) this.f6941c, null), 1);
                return new C0.f();
            case 1:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((C2446u) this.f6940b).f22160b.insert(_connection, (C2444s) this.f6941c);
                return Unit.f62964a;
            case 2:
                return ListenNowRoomViewModel.load$lambda$6((ListenNowRoomViewModel) this.f6940b, (androidx.lifecycle.H) this.f6941c, (MediaApiResponse) obj);
            case 3:
                PendingIntent result = (PendingIntent) obj;
                kotlin.jvm.internal.l.g(result, "result");
                p152h.c cVar = (p152h.c) this.f6940b;
                if (cVar != null) {
                    try {
                        IntentSender intentSender = result.getIntentSender();
                        kotlin.jvm.internal.l.f(intentSender, "pendingIntent.intentSender");
                        cVar.a(new p152h.j(intentSender, null, 0, 0), null);
                    } catch (Exception unused) {
                        WebViewModel.b.C0474b c0474b = ((C4184y) this.f6941c).f51465c;
                        if (c0474b != null) {
                            c0474b.a(null);
                        }
                    }
                    break;
                }
                return Unit.f62964a;
            default:
                if (((Throwable) obj) != null) {
                    ((p475xa.b) this.f6940b).j((androidx.paging.e0.c) this.f6941c, p042bi.x.f36258a);
                }
                return Unit.f62964a;
        }
    }
}
