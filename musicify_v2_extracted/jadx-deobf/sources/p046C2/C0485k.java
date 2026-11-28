package p046C2;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: C2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0485k extends AbstractC19983n implements InterfaceC21233l<PendingIntent, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HiddenActivity f1601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1602b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0485k(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1601a = hiddenActivity;
        this.f1602b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f1601a;
        PendingIntent result = pendingIntent;
        C19981l.m26525g(result, "result");
        try {
            hiddenActivity.f31000b = true;
            hiddenActivity.startIntentSenderForResult(result.getIntentSender(), this.f1602b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30999a;
            C19981l.m26522d(resultReceiver);
            hiddenActivity.m11668a(resultReceiver, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e10.getMessage());
        }
        return Unit.f64582a;
    }
}
