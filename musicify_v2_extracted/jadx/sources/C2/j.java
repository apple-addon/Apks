package C2;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends n implements p308oi.l<Xd.f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1607b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1606a = hiddenActivity;
        this.f1607b = i10;
    }

    @Override // p308oi.l
    public final Unit invoke(Xd.f fVar) {
        HiddenActivity hiddenActivity = this.f1606a;
        Xd.f fVar2 = fVar;
        try {
            hiddenActivity.f30547b = true;
            hiddenActivity.startIntentSenderForResult(fVar2.f26352a.getIntentSender(), this.f1607b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30546a;
            kotlin.jvm.internal.l.d(resultReceiver);
            hiddenActivity.a(resultReceiver, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e10.getMessage());
        }
        return Unit.f62964a;
    }
}
