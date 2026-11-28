package C2;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends n implements p308oi.l<PendingIntent, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f1608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1609b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1608a = hiddenActivity;
        this.f1609b = i10;
    }

    @Override // p308oi.l
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f1608a;
        PendingIntent result = pendingIntent;
        kotlin.jvm.internal.l.g(result, "result");
        try {
            hiddenActivity.f30547b = true;
            hiddenActivity.startIntentSenderForResult(result.getIntentSender(), this.f1609b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30546a;
            kotlin.jvm.internal.l.d(resultReceiver);
            hiddenActivity.a(resultReceiver, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e10.getMessage());
        }
        return Unit.f62964a;
    }
}
