package p046C2;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: C2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0486l extends AbstractC19983n implements InterfaceC21233l<PendingIntent, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HiddenActivity f1603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1604b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486l(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1603a = hiddenActivity;
        this.f1604b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f1603a;
        PendingIntent pendingIntent2 = pendingIntent;
        try {
            hiddenActivity.f31000b = true;
            hiddenActivity.startIntentSenderForResult(pendingIntent2.getIntentSender(), this.f1604b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30999a;
            C19981l.m26522d(resultReceiver);
            hiddenActivity.m11668a(resultReceiver, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f64582a;
    }
}
