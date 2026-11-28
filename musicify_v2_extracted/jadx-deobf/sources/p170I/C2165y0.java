package p170I;

import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.lifecycle.AbstractC9138H;
import androidx.paging.AbstractC9315e0;
import bi.C10085x;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.listennow.ListenNowRoomViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.utils.C15597y;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p424U5.C6658s;
import p424U5.C6660u;
import p661h.AbstractC18834c;
import p661h.C18841j;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p951xa.C25077b;

/* JADX INFO: renamed from: I.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2165y0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7007a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7008b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7009c;

    public /* synthetic */ C2165y0(Object obj, int i10, Object obj2) {
        this.f7007a = i10;
        this.f7008b = obj;
        this.f7009c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f7007a) {
            case 0:
                C4101g.m6221c((InterfaceC4052G) this.f7008b, null, EnumC4056I.UNDISPATCHED, new C2046C0.e((C2046C0) this.f7009c, null), 1);
                return new C2046C0.f();
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6660u) this.f7008b).f22443b.insert(_connection, (C6658s) this.f7009c);
                return Unit.f64582a;
            case 2:
                return ListenNowRoomViewModel.load$lambda$6((ListenNowRoomViewModel) this.f7008b, (AbstractC9138H) this.f7009c, (MediaApiResponse) obj);
            case 3:
                PendingIntent result = (PendingIntent) obj;
                C19981l.m26525g(result, "result");
                AbstractC18834c abstractC18834c = (AbstractC18834c) this.f7008b;
                if (abstractC18834c != null) {
                    try {
                        IntentSender intentSender = result.getIntentSender();
                        C19981l.m26524f(intentSender, "pendingIntent.intentSender");
                        abstractC18834c.mo12333a(new C18841j(intentSender, null, 0, 0), null);
                    } catch (Exception unused) {
                        WebViewModel.C11241b.b bVar = ((C15597y) this.f7009c).f52848c;
                        if (bVar != null) {
                            bVar.m15628a(null);
                        }
                    }
                    break;
                }
                return Unit.f64582a;
            default:
                if (((Throwable) obj) != null) {
                    ((C25077b) this.f7008b).m31176j((AbstractC9315e0.c) this.f7009c, C10085x.f36819a);
                }
                return Unit.f64582a;
        }
    }
}
