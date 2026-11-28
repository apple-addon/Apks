package C2;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements p308oi.l<Xd.b, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f1604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1605b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1604a = hiddenActivity;
        this.f1605b = i10;
    }

    @Override // p308oi.l
    public final Unit invoke(Xd.b bVar) {
        HiddenActivity hiddenActivity = this.f1604a;
        Xd.b bVar2 = bVar;
        try {
            hiddenActivity.f30547b = true;
            hiddenActivity.startIntentSenderForResult(bVar2.f26341a.getIntentSender(), this.f1605b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30546a;
            kotlin.jvm.internal.l.d(resultReceiver);
            hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f62964a;
    }
}
