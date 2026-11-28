package C2;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n implements p308oi.l<PendingIntent, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f1610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1611b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1610a = hiddenActivity;
        this.f1611b = i10;
    }

    @Override // p308oi.l
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f1610a;
        PendingIntent pendingIntent2 = pendingIntent;
        try {
            hiddenActivity.f30547b = true;
            hiddenActivity.startIntentSenderForResult(pendingIntent2.getIntentSender(), this.f1611b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30546a;
            kotlin.jvm.internal.l.d(resultReceiver);
            hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f62964a;
    }
}
